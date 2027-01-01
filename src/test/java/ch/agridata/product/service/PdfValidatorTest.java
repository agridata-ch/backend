package ch.agridata.product.service;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import jakarta.validation.ValidationException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PdfValidatorTest {

  private static final String PDF_CONTENT_TYPE = "application/pdf";

  private final PdfValidator validator = new PdfValidator();

  @TempDir
  Path tempDir;

  private Path file;

  @BeforeEach
  void setUp() {
    file = tempDir.resolve("upload");
  }

  @ParameterizedTest
  @ValueSource(strings = {"application/pdf", "application/pdf; charset=binary"})
  void givenValidPdf_whenValidate_thenAccepts(String contentType) throws IOException {
    writePdf(1);

    assertThatCode(() -> validator.validate(contentType, file)).doesNotThrowAnyException();
  }

  @Test
  void givenWrongContentType_whenValidate_thenRejects() throws IOException {
    writePdf(1);

    assertThatThrownBy(() -> validator.validate("text/plain", file))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("Content-Type");
  }

  @Test
  void givenMissingMagicBytes_whenValidate_thenRejects() throws IOException {
    Files.writeString(file, "not-a-pdf");

    assertThatThrownBy(() -> validator.validate(PDF_CONTENT_TYPE, file))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("magic bytes");
  }

  @ParameterizedTest
  @ValueSource(strings = {
      "%PDF-",
      "%PDF-1.4\n<html><script>alert(1)</script></html>",
      "%PDF-1.4\n1 0 obj\n<< /Type /Catalog >>\nendobj\ntrailer\n<< /Root 1 0 R >>\n%%EOF"
  })
  void givenPdfPrefixWithInvalidContent_whenValidate_thenRejects(String content) throws IOException {
    Files.writeString(file, content, StandardCharsets.UTF_8);

    assertThatThrownBy(() -> validator.validate(PDF_CONTENT_TYPE, file))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("not parsable");
  }

  @Test
  void givenPdfWithoutPages_whenValidate_thenRejects() throws IOException {
    writePdf(0);

    assertThatThrownBy(() -> validator.validate(PDF_CONTENT_TYPE, file))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("not parsable");
  }

  private void writePdf(int pages) throws IOException {
    try (var document = new PDDocument()) {
      for (int i = 0; i < pages; i++) {
        document.addPage(new PDPage());
      }
      document.save(file.toFile());
    }
  }
}
