package org.example;

import java.time.LocalDateTime;

public class CustomException extends Exception {
    //Burada Custom Exception özelleştirdim ancak istenen format özelleştirmeden aşağıdaki gibi olması isteniyor
    /*public CustomException(String message, Throwable cause) {
        super(message, cause);
    }*/

    private final String className;
    private final String methodName;
    private final LocalDateTime timestamp;

    public CustomException(String message, Throwable cause, String className, String methodName){
        super(message, cause);
        this.className = className;
        this.methodName = methodName;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "CustomException occurred\n"
                +"Time   : " + timestamp + "\n"
                +"Class  : " + className + "\n"
                +"Method : " + methodName + "\n"
                +"Message: " + getMessage() + "\n"
                +"Cause  : " + getCause() + "\n";
    }

}

