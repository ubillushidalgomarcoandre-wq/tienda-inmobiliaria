package com.inmobiliaria.tienda;

import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CargadorDatos implements CommandLineRunner {

    private final PropiedadRepository repo;

    public CargadorDatos(PropiedadRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return; // ya hay datos, no duplicar
        }

        repo.save(crear("Casa moderna con jardín", "Casa de dos pisos, cocina integrada y amplio jardín.",
                "Casa", "Quito", 180.0, 4, "185000", 20, true, "casa1"));
        repo.save(crear("Departamento céntrico", "Departamento con balcón y vista a la ciudad, cerca de todo.",
                "Departamento", "Guayaquil", 85.0, 2, "92000", 15, true, "depa1"));
        repo.save(crear("Terreno esquinero", "Terreno plano de esquina, ideal para construir o invertir.",
                "Terreno", "Cuenca", 400.0, 0, "60000", 25, true, "terreno1"));
        repo.save(crear("Casa de playa", "Casa a pocos metros del mar, con terraza y parqueadero.",
                "Casa", "Manta", 150.0, 3, "130000", 10, true, "casa2"));
        repo.save(crear("Departamento ejecutivo", "Departamento amoblado, edificio con seguridad 24 horas.",
                "Departamento", "Quito", 70.0, 2, "78000", 0, false, "depa2"));
        repo.save(crear("Casa familiar", "Casa amplia en conjunto cerrado con área comunal.",
                "Casa", "Cuenca", 210.0, 5, "165000", 0, false, "casa3"));
        repo.save(crear("Terreno campestre", "Terreno rodeado de naturaleza, a 20 minutos de la ciudad.",
                "Terreno", "Guayaquil", 800.0, 0, "45000", 0, false, "terreno2"));
        repo.save(crear("Suite en torre nueva", "Suite de estreno con gimnasio y piscina en el edificio.",
                "Departamento", "Manta", 55.0, 1, "68000", 0, false, "depa3"));

        System.out.println(">>> Datos de ejemplo cargados: " + repo.count() + " propiedades");
    }

    private Propiedad crear(String titulo, String descripcion, String tipo, String ciudad,
                            double area, int habitaciones, String precio, int descuento,
                            boolean enOferta, String foto) {
        Propiedad p = new Propiedad();
        p.setTitulo(titulo);
        p.setDescripcion(descripcion);
        p.setTipo(tipo);
        p.setCiudad(ciudad);
        p.setArea(area);
        p.setHabitaciones(habitaciones);
        p.setPrecio(new BigDecimal(precio));
        p.setDescuento(descuento);
        p.setEnOferta(enOferta);
        p.setImagenUrl("https://picsum.photos/seed/" + foto + "/600/400");
        return p;
    }
}