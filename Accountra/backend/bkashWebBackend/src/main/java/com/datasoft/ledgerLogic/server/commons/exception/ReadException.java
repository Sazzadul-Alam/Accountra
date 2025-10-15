package com.datasoft.ledgerLogic.server.commons.exception;

public class ReadException extends RuntimeException {

  public ReadException(String msg, Exception e) {
    super(msg, e);
  }
}
