package com.sursalud.citas.service;

import com.sursalud.citas.model.Cita;
import com.sursalud.citas.repository.CitaRepository;
import com.sursalud.citas.repository.MedicoRepository;
import com.sursalud.citas.repository.PacienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public CitaService(CitaRepository citaRepository,
                       PacienteRepository pacienteRepository,
                       MedicoRepository medicoRepository) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    public Cita crear(Cita cita) {
        if (cita.getPaciente() == null || cita.getPaciente().getId() == null
                || cita.getMedico() == null || cita.getMedico().getId() == null) {
            throw new IllegalArgumentException("La cita debe indicar el paciente y el médico (con su id)");
        }

        // Buscamos paciente y médico reales en la base de datos
        cita.setPaciente(pacienteRepository.findById(cita.getPaciente().getId())
                .orElseThrow(() -> new IllegalArgumentException("El paciente no existe")));
        cita.setMedico(medicoRepository.findById(cita.getMedico().getId())
                .orElseThrow(() -> new IllegalArgumentException("El médico no existe")));

        // Regla: un médico no puede tener dos citas programadas a la misma fecha y hora
        if (citaRepository.existsByMedicoAndFechaAndHoraAndEstado(
                cita.getMedico(), cita.getFecha(), cita.getHora(), "PROGRAMADA")) {
            throw new IllegalStateException("El médico ya tiene una cita programada en esa fecha y hora");
        }

        cita.setEstado("PROGRAMADA");
        return citaRepository.save(cita);
    }

    public Cita cancelar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La cita no existe"));
        cita.setEstado("CANCELADA");
        return citaRepository.save(cita);
    }
}