package com.himanshu.notification.channel;

import com.himanshu.notification.model.NotificationRequestDTO;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Map;

@Component
public class EmailNotificationChannelImpl implements NotificationChannel {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    public EmailNotificationChannelImpl(JavaMailSender mailSender, SpringTemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    @Override
    public void sendNotification(NotificationRequestDTO notificationRequestDTO) {
        try {
            Map<String, Object> mailInfo = notificationRequestDTO.data();
            String recipient = (String) mailInfo.get("recipient");
            String subject = (String) mailInfo.get("subject");
            String templateName = (String) mailInfo.getOrDefault("template", "critical_template");

            // Prepare Thymeleaf variables
            Context context = new Context();
            context.setVariable("subject", subject);
            context.setVariable("body", mailInfo.get("body"));
            context.setVariable("tableHeaders", mailInfo.get("headers"));
            context.setVariable("tableData", mailInfo.get("rows"));

            String htmlContent = templateEngine.process(templateName, context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            // Inline image (optional)
//            helper.addInline("companyLogo", new ClassPathResource("static/logo.png"));

            // Attachment (optional)
            if (mailInfo.containsKey("attachmentPath")) {
                File file = new File((String) mailInfo.get("attachmentPath"));
                if (file.exists()) {
                    helper.addAttachment(file.getName(), file);
                }
            }

            mailSender.send(message);
            System.out.println("[INFO] HTML email sent to: " + recipient);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
        }
    }
}
