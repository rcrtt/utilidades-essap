package com.example.utils.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;


@Getter
public class CustomBusinessException extends RuntimeException {

    public CustomBusinessException(String mensaje) {
        super(mensaje);
    }
}
