//PruebasEmpleado.java


package cupi2.empleado.mundo;

public class PruebasEmpleado {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     PRUEBAS DE EMPLEADO");
        System.out.println("================================");

        // Crear empleado
        Empleado empleado = new Empleado();

        // Prueba 1: Información
        System.out.println("\nPRUEBA 1: Datos del empleado");

        System.out.println("Nombre: " + empleado.darNombre());
        System.out.println("Apellido: " + empleado.darApellido());
        System.out.println("Salario: $" + empleado.darSalario());

        // Prueba 2: Edad
        System.out.println("\nPRUEBA 2: Calcular edad");

        int edad = empleado.calcularEdad();
        System.out.println("Edad: " + edad + " años");

        // Prueba 3: Antigüedad
        System.out.println("\nPRUEBA 3: Calcular antiguedad");

        int antiguedad = empleado.calcularAntiguedad();
        System.out.println("Antiguedad: " + antiguedad + " años");

        // Prueba 4: Prestaciones
        System.out.println("\nPRUEBA 4: Calcular prestaciones");

        double prestaciones = empleado.calcularPrestaciones();
        System.out.println("Prestaciones: $" + prestaciones);

        // Prueba 5: Modificar salario
        System.out.println("\nPRUEBA 5: Modificar salario");

        empleado.cambiarSalario(20000);

        System.out.println("Nuevo salario: $" + empleado.darSalario());

        System.out.println("Nuevas prestaciones: $"
                + empleado.calcularPrestaciones());

        // Prueba 6: Cambiar empleado
        System.out.println("\nPRUEBA 6: Cambiar empleado");

        empleado.cambiarEmpleado(
            "Maria",
            "Lopez",
            2,
            new Fecha(10, 5, 1995),
            new Fecha(15, 3, 2015),
            18000,
            "empleado.png"
        );

        System.out.println("Nuevo nombre: "
                + empleado.darNombre());

        System.out.println("Nuevo apellido: "
                + empleado.darApellido());

        System.out.println("Nuevo salario: $"
                + empleado.darSalario());

        System.out.println("\n================================");
        System.out.println("       PRUEBAS FINALIZADAS");
        System.out.println("================================");
    }
}
