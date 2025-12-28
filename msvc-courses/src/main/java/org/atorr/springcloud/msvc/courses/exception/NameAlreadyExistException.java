package org.atorr.springcloud.msvc.courses.exception;

public class NameAlreadyExistException extends RuntimeException{

    public NameAlreadyExistException(String name){
        super( name );
    }
}
