package de.dirk.utils.email.receiver;

public abstract class MailReceiverOutlook extends MailReceiver {

    @Override
    protected String getHost() {
        return "imap-mail.outlook.com";
    }

}
