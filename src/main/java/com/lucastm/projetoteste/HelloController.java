package com.lucastm.projetoteste;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/ola")
    public String dizerOla(){
        return "Olá, mundo!";
    }
}
