import javax.swing.*;
import java.awt.*;
import java.io.*;

public class EditorTexto extends JFrame {

    private JTextArea areaTexto;

    public EditorTexto() {

        setTitle("Editor de Texto");
        setSize(600, 400);
        setLocationRelativeTo(null);

        areaTexto = new JTextArea();

        JButton guardar = new JButton("Guardar");

        guardar.addActionListener(e -> guardarArchivo());

        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        add(guardar, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void guardarArchivo() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {

            try {
                FileWriter writer =
                        new FileWriter(chooser.getSelectedFile());

                writer.write(areaTexto.getText());
                writer.close();

                JOptionPane.showMessageDialog(this,
                        "Archivo guardado correctamente");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}