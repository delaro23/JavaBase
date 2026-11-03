package de.dirk.utils.email.receiver;

public abstract class MailReceiverGmx extends MailReceiver {

  @Override
  protected String getHost() {
    return "imap.gmx.net";
  }

}

