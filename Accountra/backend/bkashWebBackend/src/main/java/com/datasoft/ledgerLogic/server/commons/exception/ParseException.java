package com.datasoft.ledgerLogic.server.commons.exception;

public class ParseException extends RuntimeException {

  public ParseException(Exception e) {
    super(e);
  }

  public ParseException(String msg, Exception e) {
    super(msg, e);
  }
}
