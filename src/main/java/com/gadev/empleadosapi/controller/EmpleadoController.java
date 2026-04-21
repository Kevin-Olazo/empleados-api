package com.gadev.empleadosapi.controller;

import com.gadev.empleadosapi.model.Empleado;
import com.gadev.empleadosapi.service.EmpleadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    //
    @GetMapping
    public List<Empleado> listar(){
        return empleadoService.obtenerTodosLosEmpleados();
    }

    @PostMapping
    public Empleado guardar(@RequestBody Empleado empleado){
        return empleadoService.registrarEmpleado(empleado);
    }

    // PUT: Actualizar un empleado existente
    @PutMapping("/{id}")
    public Empleado actualizar(@PathVariable Integer id, @RequestBody Empleado empleado) {
        return empleadoService.actualizarEmpleado(id, empleado);
    }

    // DELETE: Eliminar un empleado
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        empleadoService.eliminarEmpleado(id);
    }
}
