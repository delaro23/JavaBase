package de.dirk.utils.email.sender;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.activation.FileDataSource;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public abstract class MailSender {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(MailSender.class);

    protected abstract String getSmtpPort();
    protected abstract String getHost();
    protected abstract String getUsername();
    protected abstract String getPassword();


    public void sendMail(String to, String betreff, String text) {
        sendMail(to, betreff, text, null);

    }

    public void sendMail(String to, String betreff, String text, String attachmentpath) {

        String from = getUsername();
        Properties props = getProperties();

        //create the Session object
        Session session = Session.getInstance(props,
                new jakarta.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(getUsername(), getPassword());
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(betreff);

            if (attachmentpath == null) {
                message.setText(text);
            } else {
                addAttachment(message, text, attachmentpath);
            }


            Transport.send(message);
        } catch (MessagingException e) {
            LOGGER.info("Fehler beim Mailversand", e);
            throw new RuntimeException(e);
        }
    }

    private Properties getProperties() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", getHost());
        props.put("mail.smtp.port", getSmtpPort());
        props.put("mail.smtp.ssl.trust", getHost());
        //props.put("mail.debug", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        return props;
    }

    private void addAttachment(Message message, String text, String attachmentpath) throws MessagingException {

        //create the message body part
        BodyPart messageBodyPart = new MimeBodyPart();

        //set the actual message
        messageBodyPart.setText(text);

        //create an instance of multipart object
        Multipart multipart = new MimeMultipart();

        //set the first text message part
        multipart.addBodyPart(messageBodyPart);

        //set the second part, which is the attachment
        messageBodyPart = new MimeBodyPart();
        DataSource source = new FileDataSource(attachmentpath);
        messageBodyPart.setDataHandler(new DataHandler(source));
        messageBodyPart.setFileName(attachmentpath);
        multipart.addBodyPart(messageBodyPart);

        //send the entire message parts
        message.setContent(multipart);

    }

}
