package com.datha.empleados.models;

/**
 * Representa un empleado de tiempo completo.
 * Su salario se calcula como el salario base más un bono del 10%.
 */
public class empleadoTiempoCompleto extends Empleados {
    
    private static final double PORCENTAJE_BONO = 0.10; // 10% de bono si es factible
    
    /**
     * Constructor para empleado de tiempo completo.
     * @param nombre Nombre del empleado
     * @param apellido Apellido del empleado
     * @param id ID del empleado
     * @param salarioBase Salario base del empleado
     */
    public empleadoTiempoCompleto(String nombre, String apellido, String id, double salarioBase) {
        super(nombre, apellido, id, salarioBase);
    }
    
    /**
     * Calcula el salario del empleado de tiempo completo.
     * @return El salario total incluyendo el bono
     */
    @Override
    public double calcularSalario() {
        double bono = getSalarioBase() * PORCENTAJE_BONO;
        return getSalarioBase() + bono;
    }
    
    /**
     * Obtiene el monto del bono calculado.
     * @return El valor del bono (10% del salario base)
     */
    public double obtenerBono() {
        return getSalarioBase() * PORCENTAJE_BONO;
    }
}