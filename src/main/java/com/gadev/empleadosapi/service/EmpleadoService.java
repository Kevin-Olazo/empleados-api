package com.gadev.empleadosapi.service;

import com.gadev.empleadosapi.model.Empleado;
import com.gadev.empleadosapi.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService  {

    private final EmpleadoRepository empleadoRepository;

    // Inyectamos el repositorio
    public EmpleadoService(EmpleadoRepository empleadoRepository){
        this.empleadoRepository = empleadoRepository;
    }

    // Metodo para listar
    public List<Empleado> obtenerTodosLosEmpleados(){
        return empleadoRepository.findAll();
    }

    // Metodo para guardar
    public Empleado registrarEmpleado(Empleado empleado) {
        // Regla de negocio de ejemplo (no puede ser negativo el salario)
        if (empleado.getSalario() != null && empleado.getSalario() < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        return empleadoRepository.save(empleado);
    }
}
