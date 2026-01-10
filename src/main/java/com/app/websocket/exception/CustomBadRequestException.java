package com.app.websocket.exception;

public class CustomBadRequestException extends RuntimeException{

    public CustomBadRequestException(String message){
          super(message);
    }
}
