package com.sursalud.citas.controller;

import com.sursalud.citas.model.Cita;
import com.sursalud.citas.service.CitaService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public List<Cita> listar() {
        return citaService.listar();
    }

    @PostMapping
    public Cita crear(@RequestBody Cita cita) {
        return citaService.crear(cita);
    }

    @DeleteMapping("/{id}")
    public Cita cancelar(@PathVariable Long id) {
        return citaService.cancelar(id);
    }
}