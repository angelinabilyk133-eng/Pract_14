package org.example.Task3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Step {
    int order();
}

class StepExecutionException extends RuntimeException {
    public StepExecutionException(String message) {
        super(message);
    }
    public StepExecutionException(String message, Throwable cause) {
        super(message, cause);
    }
}