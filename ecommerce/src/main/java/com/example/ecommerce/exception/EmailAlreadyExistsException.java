package com.example.ecommerce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception for when a registration attempt is made with an email
 * that already exists in the database.
 *
 * @ResponseStatus(HttpStatus.CONFLICT) tells Spring to return a 409 Conflict
 * status code when this exception is thrown from a controller.
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
