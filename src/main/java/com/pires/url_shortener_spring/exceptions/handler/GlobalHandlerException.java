package com.pires.url_shortener_spring.exceptions.handler;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class GlobalHandlerException extends ResponseEntityExceptionHandler {
}
