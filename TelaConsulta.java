// ===============================
// TelaConsulta.java
// ===============================

import javax.swing.*;
import java.awt.event.*;

public class TelaConsulta extends JFrame {

    JTextArea area;
    JButton btnVoltar;

    public TelaConsulta() {

        setTitle("Consulta de Matrícula");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        area = new JTextArea();
        area.setBounds(20, 20, 440, 350);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setText(TelaAcademia.ultimaMatricula);

        add(area);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(180, 400, 120, 30);
        add(btnVoltar);

        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaMenu().setVisible(true);
                dispose();
            }
        });
    }
}