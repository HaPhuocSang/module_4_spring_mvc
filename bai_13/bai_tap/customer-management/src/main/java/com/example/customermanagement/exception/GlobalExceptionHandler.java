package com.example.customermanagement.exception;

import org.springframework.context.MessageSource;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Locale;

@ControllerAdvice
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
    public String handleLibraryError(RuntimeException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
    @ExceptionHandler({Exception.class})
    public String handleException(Exception ex, Model model, Locale locale) {
        model.addAttribute("errorMessage", messageSource.getMessage("error.server", null, locale));
        return "error";
    }
}
