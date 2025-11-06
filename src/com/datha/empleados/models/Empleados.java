package com.datha.empleados.models;

/**
 * Para las respectivas pruebas, usaremos una clase abstracta base que representa un empleado random.
 * Aqui se implementa el encapsulamiento y define la relacion para clases hijas.
 */
public abstract class Empleados {
    
    // Atributos privados para el encapsulamiento
    private final String nombre; 
    private final String apellido;
    private final String id;
    private double salarioBase; //Necesariamente para la cantidad monetaria.
    
    /**
     * Constructor que inicializa un empleado con sus datos básicos.
     * @param nombre Aqui el nombre del empleado
     * @param apellido El apellido del empleado
     * @param id El id del empleado
     * @param salarioBase El salario base del empleado
     * @throws IllegalArgumentException validaciones de los parametros anteriores.
     */
    public Empleados(String nombre, String apellido, String id, double salarioBase) {
       
        // Validaciones para garantizar integridad de datos
       
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Introduzca el nombre del empleado");
        }
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("Introduzca el apellido del empleado");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Introduzca el ID del empleado");
        }
        if (salarioBase < 0) {
            throw new IllegalArgumentException("Introduzca un salario base valido");
        }
        
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.salarioBase = salarioBase;
    }
    
    // Aqui van los Getters - Solo lectura para atributos que no deben cambiar
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public String getId() {
        return id;
    }
    
    public double getSalarioBase() {
        return salarioBase;
    }
    
    // Aqui van los setter con validación para salarioBase 
    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0) {
            throw new IllegalArgumentException("El salario base no puede ser negativo");
        }
        this.salarioBase = salarioBase;
    }
    
    /**
     * Método abstracto que debe ser implementado por cada tipo de empleado.
     * Cada subclase define su propia lógica de cálculo del negocio.
     * @return El salario calculado según el tipo de empleado registrado 
     */
    public abstract double calcularSalario();
    
    /**
     * Aqui va a mostrar la información completa del empleado.
     */
    public void mostrarInformacion() {
        System.out.println("=================================");
        System.out.println("ID: " + id);
        System.out.println("Nombre completo: " + nombre + " " + apellido);
        System.out.println("Salario base: $" + String.format("%.2f", salarioBase));
        System.out.println("Salario calculado: $" + String.format("%.2f", calcularSalario()));
        System.out.println("Tipo: " + this.getClass().getSimpleName());
        System.out.println("=================================");
    }
}