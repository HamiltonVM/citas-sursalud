package com.sursalud.citas.repository;

import com.sursalud.citas.model.Cita;
import com.sursalud.citas.model.Medico;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    boolean existsByMedicoAndFechaAndHoraAndEstado(Medico medico, LocalDate fecha, LocalTime hora, String estado);
}