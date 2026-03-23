package com.example.moviedatabaseapp;

public class MovieLoadException extends Exception {

    public MovieLoadException(String message) {
        super(message);
    }

    public MovieLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}