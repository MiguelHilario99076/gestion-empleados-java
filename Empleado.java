package gestionempleados;

/**
 * -----------------------------------------------------------------------------
 * CLASE: Empleado
 * PROPÓSITO: Representa la entidad de un trabajador dentro del sistema de nómina.
 * Aplica el principio de Encapsulamiento al mantener sus atributos privados
 * y proveer métodos públicos de acceso (Getters y Setters).
 * -----------------------------------------------------------------------------
 */
public class Empleado {

    // =========================================================================
    // ATRIBUTOS DE LA CLASE (Encapsulados mediante modificador private)
    // =========================================================================

    /** El nombre completo del empleado */
    private String nombre;

    /** El cargo o función que desempeña el empleado en la empresa */
    private String puesto;

    /** El salario mensual básico antes de aplicar bonos o deducciones */
    private double salarioBase;

    // =========================================================================
    // CONSTRUCTORES (Mecanismos para la instanciación de objetos)
    // =========================================================================

    /**
     * CONSTRUCTOR POR DEFECTO
     * Propósito: Inicializar un objeto Empleado con valores de prueba predeterminados
     * cuando no se suministran datos específicos al momento de su creación.
     */
    public Empleado() {
        // Asignación de valores por defecto para evitar punteros nulos o datos vacíos
        this.nombre = "Sin nombre";
        this.puesto = "Pasante";
        this.salarioBase = 1000.0;
    }

    /**
     * CONSTRUCTOR PARAMETRIZADO
     * Propósito: Crear un objeto Empleado asignándole valores concretos a sus atributos
     * desde el mismo instante en que se reserva su espacio en memoria.
     * * @param nombre      Nombre completo a asignar al empleado.
     * @param puesto      Cargo que ocupará el empleado.
     * @param salarioBase Salario inicial acordado para el empleado.
     */
    public Empleado(String nombre, String puesto, double salarioBase) {
        // Uso de 'this' para diferenciar el atributo de la clase del parámetro del método
        this.nombre = nombre;
        this.puesto = puesto;
        this.salarioBase = salarioBase;
    }

    // =========================================================================
    // MÉTODOS DE COMPORTAMIENTO (Lógica de negocio de la aplicación)
    // =========================================================================

    /**
     * MÉTODO: calcularSalarioTotal
     * Propósito: Calcular el salario neto sumando un bono variable al salario base.
     * Lógica aplicada: Formula matemática para obtener el porcentaje e incrementarlo.
     * * @param porcentajeBono Porcentaje del bono a otorgar (ej. 10 para el 10%).
     * @return El salario final calculado con el incremento del bono aplicado.
     */
    public double calcularSalarioTotal(double porcentajeBono) {
        // 1. Calcular el valor monetario del bono multiplicando el salario por el porcentaje
        double bono = this.salarioBase * (porcentajeBono / 100);

        // 2. Retornar la suma del salario original más el incentivo calculado
        return this.salarioBase + bono;
    }

    /**
     * MÉTODO: mostrarInformacion
     * Propósito: Imprimir de manera formateada y legible los datos actuales del empleado
     * en la consola del sistema.
     */
    public void mostrarInformacion() {
        // Bloque visual de salida estructurada
        System.out.println("----- DETALLES DEL EMPLEADO -----");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Puesto: " + this.puesto);
        System.out.println("Salario Base: $" + this.salarioBase);
    }

    // =========================================================================
    // MÉTODOS DE ACCESO (Getters y Setters - Control de lectura y escritura)
    // =========================================================================

    /** @return El nombre del empleado */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre El nuevo nombre a asignar */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return El puesto del empleado */
    public String getPuesto() {
        return puesto;
    }

    /** @param puesto El nuevo puesto a asignar */
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    /** @return El salario base del empleado */
    public double getSalarioBase() {
        return salarioBase;
    }

    /** @param salarioBase El nuevo salario base a asignar */
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
}