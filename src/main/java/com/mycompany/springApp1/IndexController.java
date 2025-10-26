package com.mycompany.springapp1; // Asegúrate que el paquete sea el correcto

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String index() {
        // Retorna el nombre lógico de la vista JSP (sin la extensión .jsp)
        return "index"; 
    }
}
