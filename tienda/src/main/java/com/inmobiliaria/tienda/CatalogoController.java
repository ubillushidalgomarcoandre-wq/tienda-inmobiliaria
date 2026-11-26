package com.inmobiliaria.tienda;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CatalogoController {

    private final PropiedadRepository repo;

    public CatalogoController(PropiedadRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String catalogo(@RequestParam(name = "tipo", required = false) String tipo, Model model) {
        List<Propiedad> lista;
        if (tipo == null || tipo.isBlank()) {
            lista = repo.findAll();
        } else {
            lista = repo.findByTipoIgnoreCase(tipo);
        }
        model.addAttribute("propiedades", lista);
        model.addAttribute("tipoActual", tipo);
        return "catalogo";
    }
}