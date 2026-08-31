package org.example.cats_stagram.execptions;

import lombok.Getter;

@Getter
public class ErrorResponse {
    String error;
    public ErrorResponse(String error) {
        this.error = error;
    }
}
