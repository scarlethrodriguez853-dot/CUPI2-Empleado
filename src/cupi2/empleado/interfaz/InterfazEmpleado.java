//InterfazEmpleado.java


package cupi2.empleado.interfaz;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;

import cupi2.empleado.mundo.Empleado;

public class InterfazEmpleado extends JFrame
    implements ActionListener {

    private Empleado empleado;

    private PanelImagen panelImagen;
    private PanelDatos panelDatos;
    private PanelConsultas panelConsultas;
    private PanelOpciones panelOpciones;

    public InterfazEmpleado() {

        super("Sistema de gestión de empleados");

        empleado = new Empleado();

        setLayout(new BorderLayout(10, 10));

        panelImagen = new PanelImagen(empleado.darImagen());
        panelDatos = new PanelDatos(this);
        panelConsultas = new PanelConsultas(this);
        panelOpciones = new PanelOpciones(this);

        panelDatos.actualizarDatos(empleado);

        JPanel panelCentral = new JPanel(new GridLayout(2, 1, 5, 5));
        panelCentral.add(panelDatos);
        panelCentral.add(panelConsultas);

        add(panelImagen, BorderLayout.WEST);
        add(panelCentral, BorderLayout.CENTER);
        add(panelOpciones, BorderLayout.EAST);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 480);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        String comando = evento.getActionCommand();

        if (comando.equals("calcularEdad")) {

            panelConsultas.mostrarEdad(
                empleado.calcularEdad()
            );

        } else if (comando.equals("calcularAntiguedad")) {

            panelConsultas.mostrarAntiguedad(
                empleado.calcularAntiguedad()
            );

        } else if (comando.equals("calcularPrestaciones")) {

            panelConsultas.mostrarPrestaciones(
                empleado.calcularPrestaciones()
            );

        } else if (comando.equals("modificarSalario")) {

            modificarSalario();

        } else if (comando.equals("cambiarEmpleado")) {

            cambiarEmpleado();

        } else if (comando.equals("opcion1")) {

            JOptionPane.showMessageDialog(
                this, empleado.metodo1(), "Opción 1",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (comando.equals("opcion2")) {

            JOptionPane.showMessageDialog(
                this, empleado.metodo2(), "Opción 2",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void modificarSalario() {

        String entrada = JOptionPane.showInputDialog(
            this,
            "Ingresa el nuevo salario básico:",
            "Modificar salario",
            JOptionPane.QUESTION_MESSAGE
        );

        if (entrada == null) {
            return;
        }

        try {
            double nuevoSalario = Double.parseDouble(entrada.trim());

            empleado.cambiarSalario(nuevoSalario);

            panelDatos.actualizarDatos(empleado);

            JOptionPane.showMessageDialog(
                this,
                "El salario se modificó correctamente.",
                "Salario actualizado",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa una cantidad numérica válida.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cambiarEmpleado() {

        DialogoCambiarEmpleado dialogo =
            new DialogoCambiarEmpleado(this, empleado);

        dialogo.setVisible(true);

        if (dialogo.fueAceptado()) {
            panelDatos.actualizarDatos(empleado);
            panelImagen.cambiarImagen(empleado.darImagen());
        }
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            // Se conserva el estilo predeterminado de Java.
        }

        InterfazEmpleado interfaz = new InterfazEmpleado();
        interfaz.setVisible(true);
    }
}
