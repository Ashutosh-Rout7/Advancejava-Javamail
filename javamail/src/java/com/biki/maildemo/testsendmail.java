
package com.biki.maildemo;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class testsendmail {

    public static void sendmail(String to_email) throws Exception {

        // Ensure TLS 1.2 is used (important for Gmail)
        System.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");

        // 1. Mail Server Configuration
        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.sm/tp.starttls.enable", "true");
        prop.put("mail.smtp.ssl.protocols", "TLSv1.2"); // required for some Java versions

        // 2. Sender Credentials
        String from_email = "ashutoshbiki786@gmail.com";
        String from_email_password = "xtzc gafo slet txvj";  // Use App Password here

        // 3. Create a Session with Authenticator
        Session session = Session.getInstance(prop, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from_email, from_email_password);
            }
        });

        // 4. Prepare and send the email
        Message message = prepareMessage(session, from_email, to_email);
        Transport.send(message);
        System.out.println("Message sent successfully.");
    }

    private static Message prepareMessage(Session session, String from_email, String to_email) throws Exception {
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from_email));
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(to_email));
        message.setSubject("Hello from Java Mail");
        message.setText("This is a test mail sent using JavaMail API. Regards, Biki.");
        return message;
    }
}
