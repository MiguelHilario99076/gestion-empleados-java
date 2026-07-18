package gestionempleados;

public class Main {
    public static void main(String[] args) {

        System.out.println(">>> SISTEMA DE NÓMINA CON HERENCIA <<<\n");

        // =====================================================================
        // 1. INSTANCIACIÓN DE SUBCLASES (Objetos con Herencia)
        // =====================================================================

        // Creamos una instancia de Gerente
        Gerente gerente = new Gerente("Ana Gómez", 4000.0, "Tecnología de la Información");

        // Creamos una instancia de Desarrollador
        Desarrollador dev = new Desarrollador("Carlos Ruiz", 2500.0, "Java");

        // =====================================================================
        // 2. PRUEBA DE MÉTODOS Y REUTILIZACIÓN
        // =====================================================================

        // --- Prueba del Gerente ---
        gerente.mostrarInformacion(); // Llama al método sobrescrito
        // Calcula salario: Base ($4000) + 10% bono ($400) + Bono Gerencial ($500) = $4900
        System.out.println("Salario Neto (Bono 10% + Bono Liderazgo): $" + gerente.calcularSalarioTotal(10));
        System.out.println();

        // --- Prueba del Desarrollador ---
        dev.mostrarInformacion(); // Llama al método sobrescrito
        // Calcula salario usando el método directo de la superclase heredado ($2500 + 10%) = $2750
        System.out.println("Salario Neto (Bono 10%): $" + dev.calcularSalarioTotal(10));

        // --- Prueba del Método Exclusivo ---
        // Llamado al método propio de la subclase Desarrollador
        dev.escribirCodigo();

        System.out.println("\n>>> PROCESO FINALIZADO <<<");
    }
}
