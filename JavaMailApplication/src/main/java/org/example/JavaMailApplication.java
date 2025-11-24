package org.example;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class JavaMailApplication {

    public static void main(String[] args) throws MessagingException {

        String fromEmail = "vivekbhosale146@gmail.com";
        String toEmail = "bhosalevk0@gmail.com";

        // Use Gmail APP PASSWORD here
        String password = "qhdk omdi naky enuj";

        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        MimeMessage mimeMessage = new MimeMessage(session);
        mimeMessage.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
        mimeMessage.setSubject("Congratulations !!!!");
        mimeMessage.setText("Welcome to our company, Pune");

        Transport.send(mimeMessage);
        System.out.println("Mail sent successfully!");
    }
}
