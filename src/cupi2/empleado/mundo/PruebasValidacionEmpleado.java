// PruebasValidacionEmpleado.java
package cupi2.empleado.mundo;

/**
 * Pruebas automatizadas por consola para verificar las validaciones
 * de las clases Empleado y Fecha. No requiere bibliotecas externas.
 */
public class PruebasValidacionEmpleado {

    private static int aprobadas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println(" PRUEBAS DE VALIDACION DEL EMPLEADO");
        System.out.println("========================================");

        probar("V-01 Fecha válida", () ->
            new Fecha(15, 6, 2000));

        probarExcepcion("V-02 Rechaza día inexistente", () ->
            new Fecha(31, 2, 2000));

        probarExcepcion("V-03 Rechaza mes fuera de rango", () ->
            new Fecha(10, 13, 2000));

        probarExcepcion("V-04 Rechaza nombre vacío al cambiar empleado", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado(" ", "Lopez", 2,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 2015),
                18000, "empleado.png");
        });

        probarExcepcion("V-05 Rechaza apellido vacío al cambiar empleado", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "  ", 2,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 2015),
                18000, "empleado.png");
        });

        probarExcepcion("V-06 Rechaza género distinto de 1 o 2", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "Lopez", 3,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 2015),
                18000, "empleado.png");
        });

        probarExcepcion("V-07 Rechaza salario cero", () -> {
            Empleado e = new Empleado();
            e.cambiarSalario(0);
        });

        probarExcepcion("V-08 Rechaza salario negativo", () -> {
            Empleado e = new Empleado();
            e.cambiarSalario(-1000);
        });

        probarExcepcion("V-09 Rechaza salario NaN", () -> {
            Empleado e = new Empleado();
            e.cambiarSalario(Double.NaN);
        });

        probarExcepcion("V-10 Rechaza salario infinito", () -> {
            Empleado e = new Empleado();
            e.cambiarSalario(Double.POSITIVE_INFINITY);
        });

        probarExcepcion("V-11 Rechaza fecha de nacimiento futura", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "Lopez", 2,
                new Fecha(10, 5, 2099), new Fecha(15, 3, 2015),
                18000, "empleado.png");
        });

        probarExcepcion("V-12 Rechaza fecha de ingreso futura", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "Lopez", 2,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 2099),
                18000, "empleado.png");
        });

        probarExcepcion("V-13 Rechaza ingreso anterior al nacimiento", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "Lopez", 2,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 1990),
                18000, "empleado.png");
        });

        probarExcepcion("V-14 Rechaza nombre de imagen vacío", () -> {
            Empleado e = new Empleado();
            e.cambiarEmpleado("Maria", "Lopez", 2,
                new Fecha(10, 5, 1995), new Fecha(15, 3, 2015),
                18000, " ");
        });

        System.out.println("----------------------------------------");
        System.out.println("Pruebas aprobadas: " + aprobadas);
        System.out.println("Pruebas fallidas: " + fallidas);
        System.out.println("========================================");

        if (fallidas > 0) {
            throw new AssertionError("Una o más pruebas de validación fallaron.");
        }
    }

    private static void probar(String nombre, Runnable accion) {
        try {
            accion.run();
            aprobadas++;
            System.out.println("[CORRECTO] " + nombre);
        } catch (Throwable e) {
            fallidas++;
            System.out.println("[ERROR] " + nombre + " -> " + e);
        }
    }

    private static void probarExcepcion(String nombre, Runnable accion) {
        try {
            accion.run();
            fallidas++;
            System.out.println("[ERROR] " + nombre + " -> No se lanzó la excepción esperada");
        } catch (IllegalArgumentException e) {
            aprobadas++;
            System.out.println("[CORRECTO] " + nombre);
        } catch (Throwable e) {
            fallidas++;
            System.out.println("[ERROR] " + nombre + " -> Excepción inesperada: " + e);
        }
    }
}
