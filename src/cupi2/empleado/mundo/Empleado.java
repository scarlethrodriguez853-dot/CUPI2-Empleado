//Empleado.java


package cupi2.empleado.mundo;

import java.time.LocalDate;

public class Empleado {

    // Atributos
    private String nombre;
    private String apellido;
    private int genero; // 1 = Masculino, 2 = Femenino
    private Fecha fechaNacimiento;
    private Fecha fechaIngreso;
    private double salario;
    private String imagen;

    // Constructor
    public Empleado() {
        nombre = "Juan";
        apellido = "Perez";
        genero = 1;
        fechaNacimiento = new Fecha(16, 6, 1982);
        fechaIngreso = new Fecha(5, 4, 2000);
        salario = 15000;
        imagen = "empleado.png";
    }

    // Consultar nombre
    public String darNombre() {
        return nombre;
    }

    // Consultar apellido
    public String darApellido() {
        return apellido;
    }

    // Consultar género
    public int darGenero() {
        return genero;
    }

    // Consultar fecha de nacimiento
    public Fecha darFechaNacimiento() {
        return fechaNacimiento;
    }

    // Consultar fecha de ingreso
    public Fecha darFechaIngreso() {
        return fechaIngreso;
    }

    // Consultar salario
    public double darSalario() {
        return salario;
    }

    // Consultar imagen
    public String darImagen() {
        return imagen;
    }

    // Cambiar información del empleado
    public void cambiarEmpleado(String pNombre,
                                String pApellido,
                                int pGenero,
                                Fecha pNacimiento,
                                Fecha pIngreso,
                                double pSalario,
                                String pImagen) {

        if (pNombre == null || pNombre.trim().isEmpty()
            || pApellido == null || pApellido.trim().isEmpty()
            || (pGenero != 1 && pGenero != 2)
            || pNacimiento == null
            || pIngreso == null
            || pSalario <= 0
            || !Double.isFinite(pSalario)
            || pImagen == null || pImagen.trim().isEmpty()) {

            throw new IllegalArgumentException("Datos inválidos.");
        }

        LocalDate hoy = LocalDate.now();

        LocalDate nacimiento = LocalDate.of(
            pNacimiento.darAnio(),
            pNacimiento.darMes(),
            pNacimiento.darDia()
        );

        LocalDate ingreso = LocalDate.of(
            pIngreso.darAnio(),
            pIngreso.darMes(),
            pIngreso.darDia()
        );

        if (nacimiento.isAfter(hoy)
            || ingreso.isAfter(hoy)
            || ingreso.isBefore(nacimiento)) {

            throw new IllegalArgumentException("Fechas inválidas.");
        }

        nombre = pNombre.trim();
        apellido = pApellido.trim();
        genero = pGenero;
        fechaNacimiento = pNacimiento;
        fechaIngreso = pIngreso;
        salario = pSalario;
        imagen = pImagen.trim();
    }

    // Modificar salario
    public void cambiarSalario(double pSalario) {

        if (pSalario <= 0 || !Double.isFinite(pSalario)) {
            throw new IllegalArgumentException("Salario inválido.");
        }

        salario = pSalario;
    }

    // Calcular edad
    public int calcularEdad() {
        Fecha hoy = new Fecha(
            LocalDate.now().getDayOfMonth(),
            LocalDate.now().getMonthValue(),
            LocalDate.now().getYear()
        );

        return fechaNacimiento.darDiferenciaEnAnios(hoy);
    }

    // Calcular antigüedad
    public int calcularAntiguedad() {
        LocalDate hoy = LocalDate.now();

        Fecha fechaActual = new Fecha(
            hoy.getDayOfMonth(),
            hoy.getMonthValue(),
            hoy.getYear()
        );

        return fechaIngreso.darDiferenciaEnAnios(fechaActual);
    }

    // Calcular prestaciones
    public double calcularPrestaciones() {
        return (salario * calcularAntiguedad()) / 12;
    }

    // Extensión 1
    public String metodo1() {
        return "Opción 1 - Empleado: " + nombre + " " + apellido;
    }

    // Extensión 2
    public String metodo2() {
        return "Opción 2 - Salario: $" + salario;
    }
}
