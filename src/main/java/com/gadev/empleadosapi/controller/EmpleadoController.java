package com.gadev.empleadosapi.controller;

import com.gadev.empleadosapi.model.Empleado;
import com.gadev.empleadosapi.repository.EmpleadoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoRepository repo;

    public EmpleadoController(EmpleadoRepository repo) {
        this.repo = repo;
    }

    //
    @GetMapping
    public List<Empleado> listar(){
        return repo.findAll();
    }

    @PostMapping
    public Empleado guardar(Empleado empleado){
        return repo.save(empleado);
    }
}
