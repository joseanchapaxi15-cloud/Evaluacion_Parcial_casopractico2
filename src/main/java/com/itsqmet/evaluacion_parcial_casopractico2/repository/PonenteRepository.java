package com.itsqmet.evaluacion_parcial_casopractico2.repository;

import com.itsqmet.evaluacion_parcial_casopractico2.model.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PonenteRepository extends JpaRepository<Ponente, Long> {
    // Consulta 2: Buscar ponentes cuya especialidad contenga palabra clave (case-insensitive)
    List<Ponente> findByEspecialidadContainingIgnoreCase(String palabra);
}