package com.gadev.empleadosapi.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String puesto;
    private Double salario;
    private LocalDate fecha_contratacion;

   public Empleado(){}

    public Empleado(String nombre, String puesto, Double salario, LocalDate fecha_contratacion) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        this.fecha_contratacion = fecha_contratacion;
    }

    public Empleado(Integer id, String nombre, String puesto, Double salario, LocalDate fecha_contratacion) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        this.fecha_contratacion = fecha_contratacion;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public Double getSalario() {
        return salario;
    }

    public LocalDate getFecha_contratacion() {
        return fecha_contratacion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setFecha_contratacion(LocalDate fecha_contratacion) {
        this.fecha_contratacion = fecha_contratacion;
    }

    @Override
    public String toString() {
       return "Empleado[ id: " +
                id + ", nombre: " + nombre + ", puesto: " + puesto +
                ", salario: " + salario + ", fecha_contratacion: " + fecha_contratacion + " ]";

    }
}

