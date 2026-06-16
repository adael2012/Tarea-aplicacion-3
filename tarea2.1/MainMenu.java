import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Práctica Java");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnEditor = new JButton("Editor de Texto");
        JButton btnPaint = new JButton("Paint");
        JButton btnCalculadora = new JButton("Calculadora");

        btnEditor.addActionListener(e -> new EditorTexto());
        btnPaint.addActionListener(e -> new PaintSimple());
        btnCalculadora.addActionListener(e -> new Calculadora());

        setLayout(new GridLayout(3, 1, 10, 10));

        add(btnEditor);
        add(btnPaint);
        add(btnCalculadora);

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}