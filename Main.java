package gestionempleados;

public class Main {
    public static void main(String[] args) {

        // Instanciación de Objetos
        Empleado empleado1 = new Empleado("Ana Gómez", "Desarrolladora Senior", 3500.0);
        Empleado empleado2 = new Empleado();

        empleado2.setNombre("Carlos Ruiz");
        empleado2.setPuesto("Diseñador UI/UX");
        empleado2.setSalarioBase(2400.0);

        // Prueba de Métodos
        empleado1.mostrarInformacion();
        double salarioConBono1 = empleado1.calcularSalarioTotal(15);
        System.out.println("Salario con Bono (15%): $" + salarioConBono1);
        System.out.println();

        empleado2.mostrarInformacion();
        double salarioConBono2 = empleado2.calcularSalarioTotal(10);
        System.out.println("Salario con Bono (10%): $" + salarioConBono2);
    }
}