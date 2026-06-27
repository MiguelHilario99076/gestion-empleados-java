package gestionempleados;

/**
 * -----------------------------------------------------------------------------
 * CLASE: Main
 * PROPÓSITO: Clase punto de entrada para ejecutar la aplicación. Se encarga de
 * instanciar objetos de la clase Empleado, manipular su estado por
 * medio de métodos y realizar impresiones de control.
 * -----------------------------------------------------------------------------
 */
public class Main {

    /**
     * Método de inicio (punto de entrada obligatorio para todo programa Java).
     * @param args Parámetros de la línea de comandos (no utilizados en esta app).
     */
    public static void main(String[] args) {

        // =====================================================================
        // SECCIÓN 1: INSTANCIACIÓN DE OBJETOS (Creación de instancias)
        // =====================================================================

        System.out.println(">>> INICIANDO SISTEMA DE GESTIÓN DE EMPLEADOS <<<\n");

        // Objeto 1: Instanciado directamente usando el Constructor Parametrizado.
        // Se definen los datos inmediatamente al momento de reservar memoria.
        Empleado empleado1 = new Empleado("Ana Gómez", "Desarrolladora Senior", 3500.0);

        // Objeto 2: Instanciado inicialmente usando el Constructor por Defecto.
        // Se inicializa con valores predeterminados de fábrica.
        Empleado empleado2 = new Empleado();

        // =====================================================================
        // SECCIÓN 2: MANIPULACIÓN DEL ESTADO (Uso de Setters)
        // =====================================================================

        // Modificación controlada del estado del Objeto 2 mediante sus Setters públicos.
        // Esto cambia los valores genéricos por información del nuevo empleado contratado.
        empleado2.setNombre("Carlos Ruiz");
        empleado2.setPuesto("Diseñador UI/UX");
        empleado2.setSalarioBase(2400.0);

        // =====================================================================
        // SECCIÓN 3: PRUEBA DE COMPORTAMIENTO Y LLAMADO A MÉTODOS
        // =====================================================================

        // 3.1. Pruebas y procesamiento para el Empleado 1 (Ana Gómez)
        // Imprimimos sus datos actuales usando el método de salida formateada.
        empleado1.mostrarInformacion();

        // Calculamos un bono por rendimiento del 15% llamando a nuestro método lógico.
        double salarioConBono1 = empleado1.calcularSalarioTotal(15);
        System.out.println("Salario Neto con Bono (15%): $" + salarioConBono1);
        System.out.println(); // Salto de línea separador para mejorar la lectura

        // 3.2. Pruebas y procesamiento para el Empleado 2 (Carlos Ruiz)
        // Imprimimos sus datos actualizados usando el mismo comportamiento estructurado.
        empleado2.mostrarInformacion();

        // Calculamos un bono por rendimiento del 10% para el segundo trabajador.
        double salarioConBono2 = empleado2.calcularSalarioTotal(10);
        System.out.println("Salario Neto con Bono (10%): $" + salarioConBono2);

        System.out.println("\n>>> PROCESO DE NÓMINA FINALIZADO CON ÉXITO <<<");
    }
}