package com.rosecart.exception;

public class RoseNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public RoseNotFoundException(Long id) {
        super("Rose not found with ID: " + id);
    }
}