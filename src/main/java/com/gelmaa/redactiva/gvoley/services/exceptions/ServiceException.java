package com.gelmaa.redactiva.gvoley.services.exceptions;

import lombok.Getter;

@Getter
public class ServiceException extends Exception {
    private final String code;
    private final TypeException type;

    public ServiceException(String code, TypeException type){
        this.code = code;
        this.type = type;
    }

    public ServiceException(String message, String code, TypeException type) {
        super(message);
        this.code = code;
        this.type = type;
    }

}
