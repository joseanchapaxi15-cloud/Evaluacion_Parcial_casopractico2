package com.itsqmet.evaluacion_parcial_casopractico2.repository;

import com.itsqmet.evaluacion_parcial_casopractico2.model.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double min, Double max);
}