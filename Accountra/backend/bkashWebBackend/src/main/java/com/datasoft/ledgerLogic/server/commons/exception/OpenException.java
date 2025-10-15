package com.datasoft.ledgerLogic.server.commons.exception;

public class OpenException extends RuntimeException {

  public OpenException(String msg, Exception e) {
    super(msg, e);
  }

}
