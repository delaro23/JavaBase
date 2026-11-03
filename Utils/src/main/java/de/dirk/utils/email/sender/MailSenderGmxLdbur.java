package de.dirk.utils.email.sender;

import de.dirk.utils.email.Zugangsdaten;

public class MailSenderGmxLdbur extends MailSenderGmx{

  @Override
  protected String getUsername() {
    return Zugangsdaten.getUsernameGmxLdbur();
  }

  @Override
  protected String getPassword() {
    return Zugangsdaten.getPasswordGmxLdbur();
  }
}