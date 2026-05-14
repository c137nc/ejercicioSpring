package com.example.demo.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Model.Producto;

@Controller
public class ProductoController {
    //permite que atienda a esa solicitud 
    @GetMapping("/productos")
    public String listarProductos(Model model){ //es lo que me permite crear un modelo
        List<Producto> productos = List.of(
            new Producto (id: 1L, "Notebook", 850.000),
            new Producto (id: 2L, "Mouse",1500.00),
            new Producto (id: 3L, "Teclado", 3000.00)
        );
        model.addAllAttributes("productos" , productos);
        //debo retornar el modelo 
        return "productos";//este es el mismo nombre que debe estar en el html
    }

}
