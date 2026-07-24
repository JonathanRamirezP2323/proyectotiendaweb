package com.tiendaapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Controller
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String manejarError(Exception e, Model model) {
        e.printStackTrace();
        model.addAttribute("mensaje", "Ocurrio un problema inesperado.");
        return "error/500";
    }
}