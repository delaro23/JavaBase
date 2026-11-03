package de.dirk.utils.email.receiver;

import org.eclipse.angus.mail.imap.IMAPStore;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Store;

import java.util.Properties;

public abstract class MailReceiver {

    public final String imapPort = "993";
    public IMAPStore imapStore;

    public String getImapPort() { return imapPort; }

    protected abstract String getHost();

    protected abstract String getUsername();

    protected abstract String getPassword();

    public void login() throws MessagingException {
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imaps.port", getImapPort());
        props.put("mail.imaps.starttls.enable", "true");
        props.put("mail.imaps.ssl.trust", "*");

        Session mailSession = Session.getDefaultInstance(props);

        Store store = mailSession.getStore("imaps");
        store.connect(getHost(), getUsername(), getPassword());
        this.imapStore = (IMAPStore) store;
    }




}