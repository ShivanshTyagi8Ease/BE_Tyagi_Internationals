package com.tyagi.tyagiinternationals.exception;


@SuppressWarnings("serial")
public class InvalidBookingRequestException extends RuntimeException {
    public InvalidBookingRequestException(String message) {
        super(message);
    }
}
