//PanelConsultas.java


package cupi2.empleado.interfaz;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelConsultas extends JPanel {

    private JLabel etiquetaEdad;
    private JLabel etiquetaAntiguedad;
    private JLabel etiquetaPrestaciones;

    public PanelConsultas(ActionListener pListener) {
        setLayout(new GridLayout(3, 2, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Consultas"));

        JButton botonEdad = new JButton("Calcular edad");
        JButton botonAntiguedad = new JButton("Calcular antigüedad");
        JButton botonPrestaciones = new JButton("Calcular prestaciones");

        etiquetaEdad = new JLabel("Sin calcular");
        etiquetaAntiguedad = new JLabel("Sin calcular");
        etiquetaPrestaciones = new JLabel("Sin calcular");

        botonEdad.setActionCommand("calcularEdad");
        botonAntiguedad.setActionCommand("calcularAntiguedad");
        botonPrestaciones.setActionCommand("calcularPrestaciones");

        botonEdad.addActionListener(pListener);
        botonAntiguedad.addActionListener(pListener);
        botonPrestaciones.addActionListener(pListener);

        add(botonEdad);
        add(etiquetaEdad);

        add(botonAntiguedad);
        add(etiquetaAntiguedad);

        add(botonPrestaciones);
        add(etiquetaPrestaciones);
    }

    public void mostrarEdad(int pEdad) {
        etiquetaEdad.setText(pEdad + " años");
    }

    public void mostrarAntiguedad(int pAntiguedad) {
        etiquetaAntiguedad.setText(pAntiguedad + " años");
    }

    public void mostrarPrestaciones(double pPrestaciones) {
        etiquetaPrestaciones.setText(
            String.format("$%.2f", pPrestaciones)
        );
    }
}
