package com.mahdibou.customer.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

public class CustomerNotFoundException extends RuntimeException {

   public CustomerNotFoundException(String message) {
      super(message);
   }

   public CustomerNotFoundException(String message, Throwable cause) {
      super(message, cause);
   }
}
