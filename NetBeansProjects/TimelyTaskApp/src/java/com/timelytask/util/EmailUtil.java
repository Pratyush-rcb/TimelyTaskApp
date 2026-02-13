package com.timelytask.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailUtil {

    public static void sendEmail(String to, String subject, String taskTitle, String deadline) {

        final String from = "pk201929@gmail.com";
        final String password = "amih jjwx hodc tipb";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);

            // HTML content
            String htmlContent = "<html>"
                    + "<body style='font-family:Arial,sans-serif;color:#333;'>"
                    + "<h2 style='color:#66a6ff;'>⏰ Task Reminder</h2>"
                    + "<p>Hello,</p>"
                    + "<p>This is a reminder for your upcoming task:</p>"
                    + "<table style='border-collapse:collapse;'>"
                    + "<tr><td><b>Task:</b></td><td>" + taskTitle + "</td></tr>"
                    + "<tr><td><b>Deadline:</b></td><td>" + deadline + "</td></tr>"
                    + "</table>"
                    + "<p>✅ Please complete it on time!</p>"
                    + "<p>— TimelyTask</p>"
                    + "</body>"
                    + "</html>";

            message.setContent(htmlContent, "text/html; charset=utf-8");

            Transport.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
