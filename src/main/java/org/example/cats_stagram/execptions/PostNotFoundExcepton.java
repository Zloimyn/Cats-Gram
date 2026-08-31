package org.example.cats_stagram.execptions;

public class PostNotFoundExcepton extends RuntimeException{
    public PostNotFoundExcepton(String e){
        super(e);
    }
}
