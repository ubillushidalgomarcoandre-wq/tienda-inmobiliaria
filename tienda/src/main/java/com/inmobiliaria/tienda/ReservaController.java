package com.inmobiliaria.tienda;

import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReservaController {

    private final PropiedadRepository propiedades;
    private final ReservaRepository reservas;

    public ReservaController(PropiedadRepository propiedades, ReservaRepository reservas) {
        this.propiedades = propiedades;
        this.reservas = reservas;
    }

    @GetMapping("/propiedad/{id}")
    public String detalle(@PathVariable("id") Long id, Model model) {
        Propiedad p = propiedades.findById(id).orElse(null);
        if (p == null) {
            return "redirect:/";
        }
        model.addAttribute("p", p);
        return "detalle";
    }

    @PostMapping("/reservar")
    public String reservar(@RequestParam("propiedadId") Long propiedadId,
                           @RequestParam("nombre") String nombre,
                           @RequestParam("email") String email) {
        Propiedad p = propiedades.findById(propiedadId).orElse(null);
        if (p == null) {
            return "redirect:/";
        }
        Reserva r = new Reserva();
        r.setPropiedad(p);
        r.setNombreCliente(nombre);
        r.setEmailCliente(email);
        r.setPrecioFinal(p.getPrecioFinal());
        r.setFecha(LocalDateTime.now());
        reservas.save(r);
        return "redirect:/reserva/" + r.getId();
    }

    @GetMapping("/reserva/{id}")
    public String confirmacion(@PathVariable("id") Long id, Model model) {
        Reserva r = reservas.findById(id).orElse(null);
        if (r == null) {
            return "redirect:/";
        }
        model.addAttribute("r", r);
        return "confirmacion";
    }
}