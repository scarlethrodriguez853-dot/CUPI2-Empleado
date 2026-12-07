//PanelDatos.java


package cupi2.empleado.interfaz;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import cupi2.empleado.mundo.Empleado;

public class PanelDatos extends JPanel {

    private JLabel etiquetaNombre;
    private JLabel etiquetaApellido;
    private JLabel etiquetaGenero;
    private JLabel etiquetaNacimiento;
    private JLabel etiquetaIngreso;
    private JLabel etiquetaSalario;

    private JButton botonModificarSalario;

    public PanelDatos(ActionListener pListener) {
        setLayout(new GridLayout(7, 2, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Datos del empleado"));

        etiquetaNombre = new JLabel();
        etiquetaApellido = new JLabel();
        etiquetaGenero = new JLabel();
        etiquetaNacimiento = new JLabel();
        etiquetaIngreso = new JLabel();
        etiquetaSalario = new JLabel();

        botonModificarSalario = new JButton("Modificar salario");
        botonModificarSalario.setActionCommand("modificarSalario");
        botonModificarSalario.addActionListener(pListener);

        add(new JLabel("Nombre:"));
        add(etiquetaNombre);

        add(new JLabel("Apellido:"));
        add(etiquetaApellido);

        add(new JLabel("Género:"));
        add(etiquetaGenero);

        add(new JLabel("Fecha de nacimiento:"));
        add(etiquetaNacimiento);

        add(new JLabel("Fecha de ingreso:"));
        add(etiquetaIngreso);

        add(new JLabel("Salario básico:"));
        add(etiquetaSalario);

        add(new JLabel("Acción:"));
        add(botonModificarSalario);
    }

    public void actualizarDatos(Empleado pEmpleado) {
        etiquetaNombre.setText(pEmpleado.darNombre());
        etiquetaApellido.setText(pEmpleado.darApellido());

        if (pEmpleado.darGenero() == 1) {
            etiquetaGenero.setText("Masculino");
        } else {
            etiquetaGenero.setText("Femenino");
        }

        etiquetaNacimiento.setText(
            pEmpleado.darFechaNacimiento().toString()
        );

        etiquetaIngreso.setText(
            pEmpleado.darFechaIngreso().toString()
        );

        etiquetaSalario.setText(
            String.format("$%.2f", pEmpleado.darSalario())
        );
    }
}
