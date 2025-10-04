package com.cinema.movie_api.infraestructure.exception;

public class DuplicateSessionException extends RuntimeException{

    public DuplicateSessionException(String message){
        super(message);
    }
}
