package de.dirk.utils.email.sender;

public abstract class MailSenderOutlook extends MailSender {

    @Override
    protected String getHost() {
        return "smtp-mail.outlook.com";
    }
    @Override
    protected String getSmtpPort() {
        return "587";
    }
}
