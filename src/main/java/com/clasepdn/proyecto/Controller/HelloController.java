package com.clasepdn.proyecto.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController

public class HelloController {

    @GetMapping("/hola")
    public String hola(){
        return "hola soy un controlador cambio desde sprin boot";
    }

}
