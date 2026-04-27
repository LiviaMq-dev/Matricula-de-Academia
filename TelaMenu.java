import javax.swing.*;
import java.awt.event.*;

public class TelaMenu extends JFrame {

    JButton btnMatricula, btnConsulta, btnSair;

    public TelaMenu() {

        setTitle("Menu Principal");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnMatricula = new JButton("Matricular Aluno");
        btnMatricula.setBounds(100, 50, 180, 30);
        add(btnMatricula);

        btnConsulta = new JButton("Consultar Matrícula");
        btnConsulta.setBounds(100, 100, 180, 30);
        add(btnConsulta);

        btnSair = new JButton("Sair");
        btnSair.setBounds(100, 150, 180, 30);
        add(btnSair);

        btnMatricula.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaAcademia().setVisible(true);
                dispose();
            }
        });

        btnConsulta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaConsulta().setVisible(true);
                dispose();
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        new TelaMenu().setVisible(true);
    }
}