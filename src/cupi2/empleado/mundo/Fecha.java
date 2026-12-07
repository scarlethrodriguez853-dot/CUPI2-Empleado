//Fecha.java


package cupi2.empleado.mundo;

import java.time.LocalDate;
import java.time.DateTimeException;

public class Fecha {

    // Atributos
    private int dia;
    private int mes;
    private int anio;

    // Constructor
    public Fecha(int pDia, int pMes, int pAnio) {

        try {
            LocalDate.of(pAnio, pMes, pDia);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("La fecha no es válida.");
        }

        dia = pDia;
        mes = pMes;
        anio = pAnio;
    }

    // Consultar día
    public int darDia() {
        return dia;
    }

    // Consultar mes
    public int darMes() {
        return mes;
    }

    // Consultar año
    public int darAnio() {
        return anio;
    }

    // Calcular diferencia en meses
    public int darDiferenciaEnMeses(Fecha pOtraFecha) {

        int meses1 = anio * 12 + mes;
        int meses2 = pOtraFecha.darAnio() * 12
                   + pOtraFecha.darMes();

        int diferencia = meses2 - meses1;

        if (pOtraFecha.darDia() < dia) {
            diferencia--;
        }

        return diferencia;
    }

    // Calcular diferencia en años
    public int darDiferenciaEnAnios(Fecha pOtraFecha) {
        return darDiferenciaEnMeses(pOtraFecha) / 12;
    }

    // Representar la fecha como texto
    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}

