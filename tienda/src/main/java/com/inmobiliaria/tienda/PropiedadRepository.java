package com.inmobiliaria.tienda;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropiedadRepository extends JpaRepository<Propiedad, Long> {

    List<Propiedad> findByEnOfertaTrue();

    List<Propiedad> findByTipoIgnoreCase(String tipo);
}