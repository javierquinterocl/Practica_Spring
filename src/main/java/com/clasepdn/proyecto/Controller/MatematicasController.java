package com.clasepdn.proyecto.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class MatematicasController
{
    //EndPoint para Suma
    @GetMapping("/suma")
    public int sumar(@RequestParam int a, @RequestParam int b){
        return a + b;
    }
    //EndPoint para resta
    @GetMapping("/resta") // http://localhost:8080/resta?a=5&b=10
    public int resta(@RequestParam int a, @RequestParam int b){
        return a - b;
    }
    //EndPoint para multiplicar
    @GetMapping("/multi") // http://localhost:8080/multi?a=5&b=10
    public int multi(@RequestParam int a, @RequestParam int b){
        return a * b;
    }
    //EndPoint para Elevar al cuadrado
    @GetMapping("/cuadrado") //http://localhost:8080/cuadrado?a=5
    public int cuadrado(@RequestParam int a){
        return a * a;
    }
}
