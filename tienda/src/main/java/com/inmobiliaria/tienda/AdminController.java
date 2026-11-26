package com.inmobiliaria.tienda;

import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminController {

    private final PropiedadRepository repo;

    public AdminController(PropiedadRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/admin")
    public String panel(Model model) {
        model.addAttribute("propiedades", repo.findAll());
        return "admin";
    }

    @PostMapping("/admin/guardar")
    public String guardar(@RequestParam("titulo") String titulo,
                          @RequestParam("descripcion") String descripcion,
                          @RequestParam("tipo") String tipo,
                          @RequestParam("ciudad") String ciudad,
                          @RequestParam("area") Double area,
                          @RequestParam("habitaciones") Integer habitaciones,
                          @RequestParam("precio") BigDecimal precio,
                          @RequestParam(name = "descuento", defaultValue = "0") Integer descuento,
                          @RequestParam(name = "enOferta", required = false) String enOferta,
                          @RequestParam(name = "imagenUrl", defaultValue = "") String imagenUrl) {

        Propiedad p = new Propiedad();
        p.setTitulo(titulo);
        p.setDescripcion(descripcion);
        p.setTipo(tipo);
        p.setCiudad(ciudad);
        p.setArea(area);
        p.setHabitaciones(habitaciones);
        p.setPrecio(precio);
        p.setDescuento(Math.max(0, Math.min(90, descuento)));
        p.setEnOferta(enOferta != null);
        if (imagenUrl.isBlank()) {
            imagenUrl = "https://picsum.photos/seed/" + System.currentTimeMillis() + "/600/400";
        }
        p.setImagenUrl(imagenUrl);

        repo.save(p);
        return "redirect:/admin?guardado=true";
    }
}