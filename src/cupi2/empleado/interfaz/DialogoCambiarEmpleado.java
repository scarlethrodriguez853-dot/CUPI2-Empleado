//DialogoCambiarEmpleado.java


package cupi2.empleado.interfaz;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import cupi2.empleado.mundo.Empleado;
import cupi2.empleado.mundo.Fecha;

public class DialogoCambiarEmpleado extends JDialog
    implements ActionListener {

    private JTextField campoNombre;
    private JTextField campoApellido;
    private JComboBox<String> listaGenero;
    private JTextField campoNacimiento;
    private JTextField campoIngreso;
    private JTextField campoSalario;
    private JTextField campoImagen;

    private JButton botonAceptar;
    private JButton botonCancelar;

    private Empleado empleado;
    private boolean aceptado;

    public DialogoCambiarEmpleado(
        InterfazEmpleado pVentana, Empleado pEmpleado) {

        super(pVentana, "Cambiar empleado", true);

        empleado = pEmpleado;
        aceptado = false;

        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(7, 2, 5, 5));
        panelDatos.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        campoNombre = new JTextField(empleado.darNombre());
        campoApellido = new JTextField(empleado.darApellido());

        listaGenero = new JComboBox<>(
            new String[] {"Masculino", "Femenino"}
        );
        listaGenero.setSelectedIndex(empleado.darGenero() - 1);

        campoNacimiento = new JTextField(
            empleado.darFechaNacimiento().toString()
        );

        campoIngreso = new JTextField(
            empleado.darFechaIngreso().toString()
        );

        campoSalario = new JTextField(
            String.valueOf(empleado.darSalario())
        );

        campoImagen = new JTextField(empleado.darImagen());

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(campoNombre);

        panelDatos.add(new JLabel("Apellido:"));
        panelDatos.add(campoApellido);

        panelDatos.add(new JLabel("Género:"));
        panelDatos.add(listaGenero);

        panelDatos.add(new JLabel("Nacimiento (dd/mm/aaaa):"));
        panelDatos.add(campoNacimiento);

        panelDatos.add(new JLabel("Ingreso (dd/mm/aaaa):"));
        panelDatos.add(campoIngreso);

        panelDatos.add(new JLabel("Salario básico:"));
        panelDatos.add(campoSalario);

        panelDatos.add(new JLabel("Fotografía:"));
        panelDatos.add(campoImagen);

        JPanel panelBotones = new JPanel();

        botonAceptar = new JButton("Aceptar");
        botonCancelar = new JButton("Cancelar");

        botonAceptar.addActionListener(this);
        botonCancelar.addActionListener(this);

        panelBotones.add(botonAceptar);
        panelBotones.add(botonCancelar);

        add(panelDatos, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(pVentana);
    }

    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == botonAceptar) {
            try {
                String nombre = campoNombre.getText().trim();
                String apellido = campoApellido.getText().trim();

                int genero = listaGenero.getSelectedIndex() + 1;

                Fecha nacimiento = convertirFecha(
                    campoNacimiento.getText()
                );

                Fecha ingreso = convertirFecha(
                    campoIngreso.getText()
                );

                double salario = Double.parseDouble(
                    campoSalario.getText().trim()
                );

                String imagen = campoImagen.getText().trim();

                empleado.cambiarEmpleado(
                    nombre, apellido, genero,
                    nacimiento, ingreso, salario, imagen
                );

                aceptado = true;
                dispose();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Verifica los datos ingresados.\n"
                    + "Las fechas deben tener el formato dd/mm/aaaa.",
                    "Datos incorrectos",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } else if (evento.getSource() == botonCancelar) {
            dispose();
        }
    }

    private Fecha convertirFecha(String pFecha) {

        String[] partes = pFecha.trim().split("/");

        if (partes.length != 3) {
            throw new IllegalArgumentException("Formato de fecha inválido.");
        }

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int anio = Integer.parseInt(partes[2]);

        return new Fecha(dia, mes, anio);
    }

    public boolean fueAceptado() {
        return aceptado;
    }
}
