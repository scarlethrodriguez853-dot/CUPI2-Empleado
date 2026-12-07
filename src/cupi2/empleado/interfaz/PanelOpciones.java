//PanelOpciones.java


package cupi2.empleado.interfaz;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanelOpciones extends JPanel {

    private JButton botonCambiarEmpleado;
    private JButton botonOpcion1;
    private JButton botonOpcion2;

    public PanelOpciones(ActionListener pListener) {
        setLayout(new GridLayout(3, 1, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Opciones"));

        botonCambiarEmpleado = new JButton("Cambiar empleado");
        botonOpcion1 = new JButton("Opción 1");
        botonOpcion2 = new JButton("Opción 2");

        botonCambiarEmpleado.setActionCommand("cambiarEmpleado");
        botonOpcion1.setActionCommand("opcion1");
        botonOpcion2.setActionCommand("opcion2");

        botonCambiarEmpleado.addActionListener(pListener);
        botonOpcion1.addActionListener(pListener);
        botonOpcion2.addActionListener(pListener);

        add(botonCambiarEmpleado);
        add(botonOpcion1);
        add(botonOpcion2);
    }
}
