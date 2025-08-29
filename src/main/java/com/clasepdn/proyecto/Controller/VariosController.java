package com.clasepdn.proyecto.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/varios")
public class VariosController
{
    @GetMapping("/aleatorio")
    public int aleatorio()
    {
        return (int)(Math.random()*100);
    }

    //Ejercicio
    @GetMapping("/nombreedad")
    public String nombreedad(@RequestParam int a,   @RequestParam String nombre)
    {
      return "Hola "+nombre+" , tienes la edad de "+a;
    }

    @GetMapping("/estudiantes")
    public List<String> estudiantes()
    {
        return List.of("Javier","Andres","Mauricio","Andres Felipe","Jordy");
    }

    private String[] emoji = {
            "👍", "✨", "😁", "😂"
    };

    @GetMapping("/emoji")
    public String emoji()
    {
        Random random = new Random();
        int index = random.nextInt(emoji.length);
        return emoji[index];
    }
}
