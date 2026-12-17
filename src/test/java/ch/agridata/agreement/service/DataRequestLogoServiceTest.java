package ch.agridata.agreement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ch.agridata.common.exceptions.LogoProcessingCapacityExhaustedException;
import jakarta.validation.ValidationException;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import org.jboss.resteasy.reactive.multipart.FileUpload;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for {@link DataRequestLogoService}.
 *
 * @CommentLastReviewed 2026-12-15
 */
@ExtendWith(MockitoExtension.class)
class DataRequestLogoServiceTest {

  private static final Path LOGO_DIR = Path.of("src/test/resources/data-request-logos");
  private static final int MAX_DECODED_SIDE = 240;
  private static final int MAX_CONCURRENT_PROCESSING = 2;

  @Mock
  DataRequestLogoWriter dataRequestLogoWriter;

  @InjectMocks
  DataRequestLogoService service;

  @Test
  void givenMaxDimensionHighlyCompressed16BitPng_whenReadImage_thenDecodedRasterIsBounded() throws Exception {
    BufferedImage decoded = DataRequestLogoService.readImage(
        Files.readAllBytes(LOGO_DIR.resolve("test-logo-2048x2048-16bit-compressible.png")));

    assertThat(decoded.getWidth()).isLessThanOrEqualTo(MAX_DECODED_SIDE);
    assertThat(decoded.getHeight()).isLessThanOrEqualTo(MAX_DECODED_SIDE);
  }

  @ParameterizedTest
  @ValueSource(strings = {"png", "jpeg"})
  void givenMaxDimensionImage_whenReadImage_thenDecodedRasterIsBounded(String format) throws Exception {
    BufferedImage decoded = DataRequestLogoService.readImage(encode(2048, 2048, format));

    assertThat(decoded.getWidth()).isLessThanOrEqualTo(MAX_DECODED_SIDE);
    assertThat(decoded.getHeight()).isLessThanOrEqualTo(MAX_DECODED_SIDE);
  }

  @Test
  void givenSmallImage_whenReadImage_thenDecodedWithoutSubsampling() throws Exception {
    BufferedImage decoded = DataRequestLogoService.readImage(encode(100, 50, "png"));

    assertThat(decoded.getWidth()).isEqualTo(100);
    assertThat(decoded.getHeight()).isEqualTo(50);
  }

  @ParameterizedTest
  @CsvSource({"2049, 2048", "2048, 2049", "4096, 400"})
  void givenSideAboveLimit_whenReadImage_thenRejected(int width, int height) throws Exception {
    var image = encode(width, height, "png");

    assertThatThrownBy(() -> DataRequestLogoService.readImage(image))
        .isInstanceOf(ValidationException.class)
        .hasMessage("Input image dimensions too large");
  }

  @Test
  void givenLargeJpeg_whenReadImage_thenRejected() throws Exception {
    var image = Files.readAllBytes(LOGO_DIR.resolve("test-logo-3000x3000.jpg"));

    assertThatThrownBy(() -> DataRequestLogoService.readImage(image))
        .isInstanceOf(ValidationException.class)
        .hasMessage("Input image dimensions too large");
  }

  @Test
  void givenProgressiveJpegWithThousandsOfScans_whenReadImage_thenDecodePassesAreCapped() throws Exception {
    var image = Files.readAllBytes(LOGO_DIR.resolve("test-logo-2048x2048-many-scans.jpg"));

    // capped this takes well under a second, uncapped it runs for minutes
    BufferedImage decoded = assertTimeoutPreemptively(Duration.ofSeconds(5), () -> DataRequestLogoService.readImage(image));

    assertThat(decoded.getWidth()).isLessThanOrEqualTo(MAX_DECODED_SIDE);
  }

  @Test
  void givenUploadsFailingWhileHoldingSlot_whenLogoIsUploaded_thenSlotsWereReleased() {
    var requestId = UUID.randomUUID();

    for (int i = 0; i < MAX_CONCURRENT_PROCESSING + 1; i++) {
      var failingUpload = upload(LOGO_DIR.resolve("test-logo-faulty.jpg"));
      assertThatThrownBy(() -> service.updateDataRequestLogo(requestId, failingUpload))
          .isInstanceOf(ValidationException.class);
    }

    service.updateDataRequestLogo(requestId, upload(LOGO_DIR.resolve("test-logo-95kB.png")));

    verify(dataRequestLogoWriter).store(eq(requestId), any());
  }

  @Test
  void givenAllProcessingSlotsBusy_whenLogoIsUploaded_thenRejectedImmediately() throws Exception {
    var requestId = UUID.randomUUID();
    var logoPath = LOGO_DIR.resolve("test-logo-95kB.png");
    var slotsEntered = new CountDownLatch(MAX_CONCURRENT_PROCESSING);
    var slotsMayFinish = new CountDownLatch(1);

    try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
      var runningUploads = new ArrayList<Future<?>>();
      for (int i = 0; i < MAX_CONCURRENT_PROCESSING; i++) {
        var blockingUpload = blockingUpload(logoPath, slotsEntered, slotsMayFinish);
        runningUploads.add(executor.submit(() -> service.updateDataRequestLogo(requestId, blockingUpload)));
      }
      assertThat(slotsEntered.await(5, TimeUnit.SECONDS)).isTrue();

      var rejectedUpload = upload(logoPath);
      assertThatThrownBy(() -> service.updateDataRequestLogo(requestId, rejectedUpload))
          .isInstanceOf(LogoProcessingCapacityExhaustedException.class);

      slotsMayFinish.countDown();
      for (var runningUpload : runningUploads) {
        runningUpload.get(5, TimeUnit.SECONDS);
      }
    }

    // once the running uploads are done, their slots are free again
    service.updateDataRequestLogo(requestId, upload(logoPath));

    verify(dataRequestLogoWriter, times(MAX_CONCURRENT_PROCESSING + 2)).assertDraftOwnedByCurrentConsumer(requestId);
    verify(dataRequestLogoWriter, times(MAX_CONCURRENT_PROCESSING + 1)).store(eq(requestId), any());
  }

  private static FileUpload upload(Path path) {
    var upload = mock(FileUpload.class);
    when(upload.uploadedFile()).thenReturn(path);
    return upload;
  }

  private static byte[] encode(int width, int height, String format) throws IOException {
    var out = new ByteArrayOutputStream();
    ImageIO.write(new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB), format, out);
    return out.toByteArray();
  }

  // the first call is the null check outside the slot, the second call happens while holding a processing slot
  private static FileUpload blockingUpload(Path path, CountDownLatch entered, CountDownLatch mayFinish) {
    var upload = mock(FileUpload.class);
    when(upload.uploadedFile())
        .thenReturn(path)
        .thenAnswer(_ -> {
          entered.countDown();
          assertThat(mayFinish.await(5, TimeUnit.SECONDS)).isTrue();
          return path;
        });
    return upload;
  }
}
