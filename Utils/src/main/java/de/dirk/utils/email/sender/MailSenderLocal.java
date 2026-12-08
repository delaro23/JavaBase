package de.dirk.utils.email.sender;

public class MailSenderLocal extends MailSender {

  @Override
  protected String getHost() {
    return "192.168.178.68";
  }

  @Override
  protected String getUsername() {
    return "Dirk";
  }

  @Override
  protected String getPassword() {
    return "dirk";
  }

  @Override
  protected String getSmtpPort() {
    return "587";
  }
}