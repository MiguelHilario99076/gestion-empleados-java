package gestionempleados;

/**
 * CLASE BASE (SUPERCLASE): Empleado
 * PROPÓSITO: Define los atributos y comportamientos comunes para CUALQUIER empleado.
 * Las subclases heredarán automáticamente todo lo que se defina aquí.
 */
public class Empleado {

    // Atributos protegidos (protected) para que las clases derivadas puedan acceder a ellos directamente
    protected String nombre;
    protected String puesto;
    protected double salarioBase;

    // Constructor por defecto
    public Empleado() {
        this.nombre = "Sin nombre";
        this.puesto = "Personal General";
        this.salarioBase = 1000.0;
    }

    // Constructor parametrizado
    public Empleado(String nombre, String puesto, double salarioBase) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.salarioBase = salarioBase;
    }

    /**
     * Método base para calcular el salario con un bono porcentual.
     * Será reutilizado o sobrescrito por las subclases.
     */
    public double calcularSalarioTotal(double porcentajeBono) {
        double bono = this.salarioBase * (porcentajeBono / 100);
        return this.salarioBase + bono;
    }

    /**
     * Método para mostrar la información básica en consola.
     */
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Puesto: " + this.puesto);
        System.out.println("Salario Base: $" + this.salarioBase);
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
}
