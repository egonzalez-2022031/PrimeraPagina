package com.eddergonzalez.primeraPractica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HomeController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        model.addAttribute("username", principal.getName());
        return "home";
    }

    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/home";
    }


    @GetMapping("/biografia")
    public String biografia(Model model) {
        model.addAttribute("biografia", "Hola, mi nombre es Edder González, tengo 17 años y estoy estudiando la carera de perito en informatica" +
                " en kinal, soy un apasionado de la programación, me gusta la carrera pero sobre todo me gusta estar en un colegio tan bueno. AMO AL TEACHER");
        return "biografia";
    }
}