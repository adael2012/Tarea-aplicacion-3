import javax.swing.*;
import java.awt.*;

public class Calculadora extends JFrame {

    private JTextField pantalla;

    private double numero1 = 0;
    private String operacion = "";

    public Calculadora() {

        setTitle("Calculadora");
        setSize(350,450);
        setLocationRelativeTo(null);

        pantalla = new JTextField();
        pantalla.setEditable(false);

        JPanel panel = new JPanel(new GridLayout(4,4));

        String[] botones = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "C","0","=","+"
        };

        for(String texto : botones){

            JButton boton = new JButton(texto);

            boton.addActionListener(e -> procesar(texto));

            panel.add(boton);
        }

        add(pantalla, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void procesar(String valor){

        if(valor.matches("[0-9]")){
            pantalla.setText(
                    pantalla.getText() + valor
            );
        }

        else if(valor.equals("C")){
            pantalla.setText("");
            numero1 = 0;
            operacion = "";
        }

        else if(valor.equals("+")
                || valor.equals("-")
                || valor.equals("*")
                || valor.equals("/")){

            numero1 = Double.parseDouble(
                    pantalla.getText());

            operacion = valor;

            pantalla.setText("");
        }

        else if(valor.equals("=")){

            double numero2 =
                    Double.parseDouble(
                            pantalla.getText());

            double resultado = 0;

            switch (operacion){

                case "+":
                    resultado = numero1 + numero2;
                    break;

                case "-":
                    resultado = numero1 - numero2;
                    break;

                case "*":
                    resultado = numero1 * numero2;
                    break;

                case "/":
                    resultado = numero1 / numero2;
                    break;
            }

            pantalla.setText(
                    String.valueOf(resultado));
        }
    }
}