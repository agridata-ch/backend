package ch.agridata.notification.service;

import ch.agridata.aws.api.EmailApi;
import ch.agridata.common.dto.SupportedLanguage;
import ch.agridata.common.dto.TranslationDto;
import ch.agridata.common.exceptions.TechnicalException;
import ch.agridata.notification.dto.ResolvedNotificationTextsDto;
import ch.agridata.notification.persistence.NotificationChannelCodeEnum;
import ch.agridata.notification.persistence.NotificationDispatchEntity;
import ch.agridata.notification.persistence.NotificationDispatchRepository;
import ch.agridata.notification.persistence.NotificationDispatchStatusEnum;
import ch.agridata.notification.persistence.NotificationRecipientEntity;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Submits emails to be sent to a recipient using the configured {@link EmailApi} and
 * records the outcome as a {@link NotificationDispatchEntity}.
 *
 * @CommentLastReviewed 2026-05-18
 */
@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class NotificationSubmitEmailService {

  private final EmailApi emailApi;
  private final NotificationDispatchRepository dispatchRepository;

  private String emailHtmlTemplate;

  private static final String EMAIL_TEMPLATE_PATH = "notification/email-template.html";
  private static final String CONTENT_PLACEHOLDER = "{{content}}";
  private static final String LANG_PLACEHOLDER = "{{lang}}";

  public boolean dispatch(NotificationRecipientEntity recipient, ResolvedNotificationTextsDto resolvedNotificationTexts) {

    if (resolvedNotificationTexts.emailSubject() == null || resolvedNotificationTexts.emailText() == null) {
      log.warn("Resolved notification has no email content configured; skipping email for recipient {}.", recipient.getId());
      return true;
    }

    SupportedLanguage language = recipient.getLanguage();
    String subject = selectTranslation(resolvedNotificationTexts.emailSubject(), language);
    String body = buildLanguageBody(resolvedNotificationTexts, language);

    try {
      emailApi.submitEmail(recipient.getEmail(), subject, body);
      createSuccessfulEmailDispatchEntry(recipient);
      return true;

    } catch (Exception e) {
      log.error("Failed to send email to recipient {}: {}", recipient.getId(), e.getCause().getMessage());
      String error = e.getMessage() != null ? e.getMessage().substring(0, Math.min(e.getMessage().length(), 1000)) : "Unknown error";
      createEmailDispatchEntry(recipient, NotificationDispatchStatusEnum.FAILED, error);
      return false;
    }
  }

  private void createSuccessfulEmailDispatchEntry(NotificationRecipientEntity recipient) {
    createEmailDispatchEntry(recipient, NotificationDispatchStatusEnum.SUBMITTED, null);
  }

  private void createEmailDispatchEntry(NotificationRecipientEntity recipient, NotificationDispatchStatusEnum statusCode, String error) {
    var notificationDispatchEntity = NotificationDispatchEntity.builder()
        .recipient(recipient)
        .channelCode(NotificationChannelCodeEnum.EMAIL)
        .statusCode(statusCode)
        .error(error)
        .build();
    dispatchRepository.persist(notificationDispatchEntity);
  }

  private String buildLanguageBody(ResolvedNotificationTextsDto text, SupportedLanguage language) {
    String part = selectTranslation(text.emailText(), language);
    String lang = language != null ? language.name().toLowerCase() : "de";
    return emailHtmlTemplate.replace(CONTENT_PLACEHOLDER, part != null ? part : "").replace(LANG_PLACEHOLDER, lang);
  }

  /**
   * Picks the translation for the given language. Falls back to the German text when the
   * language-specific translation is null or blank.
   */
  private String selectTranslation(TranslationDto translation, SupportedLanguage language) {
    if (language == null) {
      return translation.de();
    }
    String text = switch (language) {
      case FR -> translation.fr();
      case IT -> translation.it();
      default -> translation.de();
    };
    return (text != null && !text.isBlank()) ? text : translation.de();
  }

  @PostConstruct
  void loadEmailTemplate() {
    try (InputStream in = openTemplateResource()) {
      if (in == null) {
        throw new TechnicalException("Email template not found on classpath: " + EMAIL_TEMPLATE_PATH);
      }
      emailHtmlTemplate = new String(in.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw new TechnicalException("Failed to load email template: " + EMAIL_TEMPLATE_PATH, e);
    }
  }

  protected InputStream openTemplateResource() {
    return getClass().getClassLoader().getResourceAsStream(EMAIL_TEMPLATE_PATH);
  }
}
