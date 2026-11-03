package de.dirk.utils.email.sender;

public abstract class MailSenderGmx extends MailSender {

  @Override
  protected String getHost() {
    return "mail.gmx.net";
  }
  @Override
  protected String getSmtpPort() {
    return "587";
  }
}
