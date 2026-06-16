import javax.swing.*;
import java.awt.*;

public class PaintSimple extends JFrame {

    private JPanel panelColor;

    public PaintSimple() {

        setTitle("Paint");
        setSize(600,400);
        setLocationRelativeTo(null);

        panelColor = new JPanel();

        JButton rojo = new JButton("Rojo");
        JButton azul = new JButton("Azul");
        JButton verde = new JButton("Verde");
        JButton amarillo = new JButton("Amarillo");

        rojo.addActionListener(e ->
                panelColor.setBackground(Color.RED));

        azul.addActionListener(e ->
                panelColor.setBackground(Color.BLUE));

        verde.addActionListener(e ->
                panelColor.setBackground(Color.GREEN));

        amarillo.addActionListener(e ->
                panelColor.setBackground(Color.YELLOW));

        JPanel botones = new JPanel();

        botones.add(rojo);
        botones.add(azul);
        botones.add(verde);
        botones.add(amarillo);

        add(botones, BorderLayout.NORTH);
        add(panelColor, BorderLayout.CENTER);

        setVisible(true);
    }
}