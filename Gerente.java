package gestionempleados;

/**
 * CLASE DERIVADA (SUBCLASE): Gerente
 * PROPÓSITO: Modela a un empleado con un rol de liderazgo.
 * Hereda atributos y métodos de la clase 'Empleado' y añade lógica propia.
 */
public class Gerente extends Empleado {

    // 1. Atributo ÚNICO y exclusivo de la subclase Gerente
    private String departamento;

    /**
     * Constructor Parametrizado de la Subclase.
     * Utiliza 'super' para reutilizar el constructor de la clase base.
     */
    public Gerente(String nombre, double salarioBase, String departamento) {
        // 'super' llama obligatoriamente al constructor de Empleado para inicializar esos campos
        super(nombre, "Gerente de Área", salarioBase);
        this.departamento = departamento; // Inicializa el atributo exclusivo de esta subclase
    }

    /**
     * SOBRESCRITURA DE MÉTODO (Polimorfismo / Override)
     * Propósito: Modificar el comportamiento del método base. Un gerente recibe el
     * bono porcentual normal, MÁS un bono corporativo fijo de $500 por liderazgo.
     */
    @Override
    public double calcularSalarioTotal(double porcentajeBono) {
        // Reutilización de código: llamamos al método de la superclase y le sumamos el bono fijo
        double salarioBaseConBono = super.calcularSalarioTotal(porcentajeBono);
        double bonoLiderazgo = 500.0;
        return salarioBaseConBono + bonoLiderazgo;
    }

    /**
     * SOBRESCRITURA DE MÉTODO
     * Muestra la información base y le añade los datos exclusivos del departamento.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("----- DETALLES DEL GERENTE -----");
        super.mostrarInformacion(); // Reutiliza la impresión de nombre, puesto y salario base
        System.out.println("Departamento a Cargo: " + this.departamento);
    }

    // Getter y Setter exclusivo
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}