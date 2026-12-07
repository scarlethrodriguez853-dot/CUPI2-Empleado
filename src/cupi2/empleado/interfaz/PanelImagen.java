//PanelImagen.java



package cupi2.empleado.interfaz;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelImagen extends JPanel {

    private JLabel etiquetaImagen;

    public PanelImagen(String pImagen) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Fotografía del empleado"));

        etiquetaImagen = new JLabel();
        etiquetaImagen.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaImagen.setPreferredSize(new Dimension(200, 250));

        cambiarImagen(pImagen);

        add(etiquetaImagen, BorderLayout.CENTER);
    }

    public void cambiarImagen(String pImagen) {
        ImageIcon imagenOriginal = new ImageIcon("./data/" + pImagen);

        if (imagenOriginal.getIconWidth() > 0) {
            Image imagen = imagenOriginal.getImage();
            Image imagenEscalada = imagen.getScaledInstance(
                180, 220, Image.SCALE_SMOOTH
            );

            etiquetaImagen.setIcon(new ImageIcon(imagenEscalada));
            etiquetaImagen.setText("");
        } else {
            etiquetaImagen.setIcon(null);
            etiquetaImagen.setText("Imagen no disponible");
        }
    }
}
