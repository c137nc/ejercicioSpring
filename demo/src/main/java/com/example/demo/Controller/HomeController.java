package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//su proposito es trabajar como un controlador
@RestController("/")
public class HomeController {
    @GetMapping
    public String Controller (){
        //respuesta a la peticion localhost:8080/
        return "Bienvenido a la pagina principal";
    }


}
