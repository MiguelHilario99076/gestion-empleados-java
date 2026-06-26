package gestionempleados;

public class Empleado {

    private String nombre;
    private String puesto;
    private double salarioBase;

    // Constructor por defecto
    public Empleado() {
        this.nombre = "Sin nombre";
        this.puesto = "Pasante";
        this.salarioBase = 1000.0;
    }

    // Constructor parametrizado
    public Empleado(String nombre, String puesto, double salarioBase) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.salarioBase = salarioBase;
    }

    // Métodos
    public double calcularSalarioTotal(double porcentajeBono) {
        double bono = this.salarioBase * (porcentajeBono / 100);
        return this.salarioBase + bono;
    }

    public void mostrarInformacion() {
        System.out.println("----- DETALLES DEL EMPLEADO -----");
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