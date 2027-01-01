package integration.testutils;

import java.io.ByteArrayOutputStream;
import lombok.SneakyThrows;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

/**
 * Creates PDF content for upload tests.
 *
 * @CommentLastReviewed 2026-12-30
 */
public class PdfTestUtils {

  private PdfTestUtils() {
  }

  @SneakyThrows
  public static byte[] createSinglePagePdf() {
    try (var document = new PDDocument(); var output = new ByteArrayOutputStream()) {
      document.addPage(new PDPage());
      document.save(output);
      return output.toByteArray();
    }
  }
}
