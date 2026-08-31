package org.example.cats_stagram.execptions;

import lombok.Getter;

@Getter
public class IncorrectParameterException extends RuntimeException{
    String parameter;
    public IncorrectParameterException(String parameter) {
        super(parameter);
        this.parameter = parameter;
    }
}
