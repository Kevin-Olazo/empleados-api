package com.gadev.empleadosapi.repository;

import com.gadev.empleadosapi.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

// Al dejar vacio JPARepository ya nos da los metodos basicos para manejar la entidad Empleado, como guardar, eliminar, buscar por ID, etc.
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
}
