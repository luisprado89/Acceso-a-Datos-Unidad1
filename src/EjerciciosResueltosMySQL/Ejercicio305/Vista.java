package EjerciciosResueltosMySQL.Ejercicio305;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {

    private JButton jButton1;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JScrollPane jScrollPane1;
    private JTextField jTextField1;
    private JTextField jTextField2;
    private JTextPane jTextPane1;

    private Controlador controlador;

    public Vista() {
    }

    public void arranca() {
        initComponents();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
        jButton1.addActionListener(controlador);
        jButton1.setActionCommand("SUMAR");
    }

    public String[] getCampos() {
        return new String[]{jTextField1.getText(), jTextField2.getText()};
    }

    public void escribirResultado(String resultado) {
        this.jTextPane1.setText(resultado);
    }

    private void initComponents() {

        jLabel1 = new JLabel("Número 1:");
        jLabel2 = new JLabel("Número 2:");
        jTextField1 = new JTextField(10);
        jTextField2 = new JTextField(10);
        jButton1 = new JButton("SUMAR");
        jTextPane1 = new JTextPane();
        jScrollPane1 = new JScrollPane(jTextPane1);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Suma de dos números");
        setSize(300, 200);

        // Layout simple con GridLayout
        setLayout(new GridLayout(4, 2, 5, 5));

        add(jLabel1);
        add(jTextField1);
        add(jLabel2);
        add(jTextField2);
        add(new JLabel("Resultado:"));
        add(jScrollPane1);
        add(new JLabel());
        add(jButton1);
    }
}
