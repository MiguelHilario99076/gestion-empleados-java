package gestionempleados;

/**
 * CLASE DERIVADA (SUBCLASE): Desarrollador
 * PROPÓSITO: Modela a un empleado técnico.
 * Hereda de 'Empleado' e incorpora especializaciones técnicas.
 */
public class Desarrollador extends Empleado {

    // Atributo ÚNICO de la subclase Desarrollador
    private String lenguajePrincipal;

    public Desarrollador(String nombre, double salarioBase, String lenguajePrincipal) {
        // Reutiliza el constructor padre para setear el nombre, rol y salario
        super(nombre, "Desarrollador de Software", salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    /**
     * MÉTODO EXCLUSIVO de la subclase Desarrollador.
     * Este comportamiento solo existe para esta clase, un Empleado común o un Gerente no lo tienen.
     */
    public void escribirCodigo() {
        System.out.println("👨‍💻 " + this.nombre + " está programando una solución usando " + this.lenguajePrincipal + "...");
    }

    /**
     * SOBRESCRITURA DE MÉTODO
     * Extiende la presentación de datos para mostrar su lenguaje de especialidad.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("----- DETALLES DEL DESARROLLADOR -----");
        super.mostrarInformacion(); // Reutiliza el formateo base
        System.out.println("Lenguaje Principal: " + this.lenguajePrincipal);
    }

    // Getter y Setter exclusivo
    public String getLenguajePrincipal() { return lenguajePrincipal; }
    public void setLenguajePrincipal(String lenguajePrincipal) { this.lenguajePrincipal = lenguajePrincipal; }
}