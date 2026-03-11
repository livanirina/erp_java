package com.ecole.gestion.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MetierException.class)
    public String handleMetierException(MetierException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("pageTitle", "Erreur");
        return "error";
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFoundException(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("pageTitle", "Ressource introuvable");
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model) {
        model.addAttribute("errorMessage", "Une erreur inattendue est survenue : " + ex.getMessage());
        model.addAttribute("pageTitle", "Erreur système");
        return "error";
    }
}
