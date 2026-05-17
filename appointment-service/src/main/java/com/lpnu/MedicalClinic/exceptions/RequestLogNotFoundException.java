package com.lpnu.MedicalClinic.exceptions;

public class RequestLogNotFoundException extends RuntimeException {
  public RequestLogNotFoundException(String message) {
    super(message);
  }
}
