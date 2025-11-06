package com.datha.empleados.main;

import com.datha.empleados.models.Empleados;
import com.datha.empleados.models.empleadoTiempoCompleto;
import com.datha.empleados.models.empleadoTiempoCompleto;
import com.datha.empleados.models.empleadoPorHoras;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de polimorfismo y POO
 * en el sistema de gestión de empleados.
 */
public class main {
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  Sistema de Gestión de Empleados - Datha+  ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Creación de empleados de tiempo completo
        empleadoTiempoCompleto emp1 = new empleadoTiempoCompleto(
            "Juan", 
            "Pérez", 
            "EMP001", 
            1500.00
        );
        
        empleadoTiempoCompleto emp2 = new empleadoTiempoCompleto(
            "María", 
            "González", 
            "EMP002", 
            2000.00
        );
        
        // Creación de empleados por horas
        empleadoPorHoras emp3 = new empleadoPorHoras(
            "Carlos", 
            "Rodríguez", 
            "EMP003", 
            0.00,  // Salario base
            160,   // Horas trabajadas
            12.50  // Pago por hora
        );
        
        empleadoPorHoras emp4 = new empleadoPorHoras(
            "Ana", 
            "Martínez", 
            "EMP004", 
            0.00,
            120,
            15.00
        );
        
        // Demostración de polimorfismo usando una lista de tipo Empleados
        List<Empleados> listaEmpleados = new ArrayList<>();
        listaEmpleados.add(emp1);
        listaEmpleados.add(emp2);
        listaEmpleados.add(emp3);
        listaEmpleados.add(emp4);
        
        // Mostrar información de todos los empleados usando polimorfismo
        System.out.println("📋 INFORMACIÓN DE TODOS LOS EMPLEADOS:\n");
        for (Empleados empleado : listaEmpleados) {
            empleado.mostrarInformacion();
            System.out.println();
        }
        
        // Cálculos y estadísticas
        System.out.println("\n📊 ESTADÍSTICAS GENERALES:\n");
        double totalNomina = 0;
        int totalEmpleados = listaEmpleados.size();
        
        for (Empleados empleado : listaEmpleados) {
            totalNomina += empleado.calcularSalario();
        }
        
        double promedioSalarial = totalNomina / totalEmpleados;
        
        System.out.println("Total de empleados: " + totalEmpleados);
        System.out.println("Nómina total: $" + String.format("%.2f", totalNomina));
        System.out.println("Promedio salarial: $" + String.format("%.2f", promedioSalarial));
        
        // Demostración adicional de encapsulamiento
        System.out.println("\n🔧 DEMOSTRACIÓN DE ENCAPSULAMIENTO:");
        System.out.println("\nModificando salario base de " + emp1.getNombre() + "...");
        emp1.setSalarioBase(1800.00);
        System.out.println("Nuevo salario calculado: $" + String.format("%.2f", emp1.calcularSalario()));
        
        System.out.println("\nModificando horas trabajadas de " + emp3.getNombre() + "...");
        emp3.setHorasTrabajadas(180);
        System.out.println("Nuevo salario calculado: $" + String.format("%.2f", emp3.calcularSalario()));
        
        System.out.println("\n✅ Programa finalizado exitosamente");
    }
}