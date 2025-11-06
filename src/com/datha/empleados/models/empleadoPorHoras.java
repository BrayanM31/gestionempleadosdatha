package com.datha.empleados.models;

/**
 * Representa un empleado que trabaja por cierto numero de determinadas horas en el trabajo.
 * Su salario se calcula multiplicando las horas trabajadas por el pago por hora segun los requerimeintos de la organizacion ficticia.
 */
public class empleadoPorHoras extends Empleados {
    
    private int horasTrabajadas;
    private double pagoPorHora;
    
    /**
     * Constructor para empleado por horas semejante a lso demas clases.
     * @param nombre Nombre del empleado
     * @param apellido Apellido del empleado
     * @param id ID del empleado
     * @param salarioBase Salario base (puede ser 0 para este tipo)
     * @param horasTrabajadas Número de horas trabajadas en el período
     * @param pagoPorHora Pago que recibe por cada hora trabajada
     * @throws IllegalArgumentException si los parámetros son inválidos
     */
    public empleadoPorHoras(String nombre, String apellido, String id, double salarioBase, 
                           int horasTrabajadas, double pagoPorHora) {
        super(nombre, apellido, id, salarioBase);
        
        if (horasTrabajadas < 0) {
            throw new IllegalArgumentException("Las horas trabajadas no pueden ser negativas");
        }
        if (pagoPorHora < 0) {
            throw new IllegalArgumentException("El pago por hora no puede ser negativo");
        }
        
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }
    
    /**
     * Calcula el salario del empleado por horas.
     * REGLA DE NEGOCIO: horasTrabajadas * pagoPorHora
     * @return El salario calculado según las horas trabajadas
     */
    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }
    
    // Getters
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    
    public double getPagoPorHora() {
        return pagoPorHora;
    }
    
    // Setters con validación
    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas < 0) {
            throw new IllegalArgumentException("Las horas trabajadas no pueden ser negativas");
        }
        this.horasTrabajadas = horasTrabajadas;
    }
    
    public void setPagoPorHora(double pagoPorHora) {
        if (pagoPorHora < 0) {
            throw new IllegalArgumentException("El pago por hora no puede ser negativo");
        }
        this.pagoPorHora = pagoPorHora;
    }
    
    /**
     * Sobrescribe el método para mostrar información adicional específica SI SE LO REQUIERE
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Pago por hora: $" + String.format("%.2f", pagoPorHora));
        System.out.println("=================================");
    }
}