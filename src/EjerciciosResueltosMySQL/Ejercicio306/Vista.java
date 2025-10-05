package EjerciciosResueltosMySQL.Ejercicio306;


import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {

    private JButton jButton1;
    private JLabel jLabel1;
    private JScrollPane jScrollPane2;
    private JTextArea jTextArea1;
    private JTextField jTextField1;

    private Controlador controlador;

    public Vista() {}

    public void arrancar() {
        initComponents();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
        jButton1.addActionListener(controlador);
        jButton1.setActionCommand("BUSCAR");
    }

    public String getNumero() {
        return jTextField1.getText();
    }

    public void datosAtabla(String resultado) {
        jTextArea1.setText(resultado);
    }

    private void initComponents() {
        jLabel1 = new JLabel("Número de empleado (NSS):");
        jTextField1 = new JTextField(10);
        jButton1 = new JButton("BUSCAR");
        jTextArea1 = new JTextArea(10, 30);
        jTextArea1.setEditable(false);
        jScrollPane2 = new JScrollPane(jTextArea1);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Consulta de Empleado");

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.gridx = 0; gbc.gridy = 0;
        add(jLabel1, gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        add(jTextField1, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        add(jButton1, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        add(jScrollPane2, gbc);

        pack();
    }
}
