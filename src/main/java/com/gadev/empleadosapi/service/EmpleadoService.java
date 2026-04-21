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

    // Metodo para listar (GET)
    public List<Empleado> obtenerTodosLosEmpleados(){
        return empleadoRepository.findAll();
    }

    // Metodo para guardar (POST)
    public Empleado registrarEmpleado(Empleado empleado) {
        // Regla de negocio de ejemplo (no puede ser negativo el salario)
        if (empleado.getSalario() != null && empleado.getSalario() < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        return empleadoRepository.save(empleado);
    }

    // Metodo para actualizar (PUT)
    public Empleado actualizarEmpleado(Integer id, Empleado empleadoActualizado) {
        //
        return empleadoRepository.findById(id)
                .map(empleadoExistente -> {
                    empleadoExistente.setNombre(empleadoActualizado.getNombre());
                    empleadoExistente.setPuesto(empleadoActualizado.getPuesto());
                    empleadoExistente.setSalario(empleadoActualizado.getSalario());
                    empleadoExistente.setFecha_contratacion(empleadoActualizado.getFecha_contratacion());

                    return empleadoRepository.save(empleadoExistente);
                })
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + id));
    }

    // Metodo para eliminar (DELETE)
    public void eliminarEmpleado(Integer id) {
        if(!empleadoRepository.existsById(id)){
            throw new RuntimeException("Empleado no encontrado con ID: " + id);
        }
        empleadoRepository.deleteById(id);
    }
}
