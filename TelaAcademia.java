import javax.swing.*;
import java.awt.event.*;

public class TelaAcademia extends JFrame {

    public static String ultimaMatricula = "Nenhuma matrícula realizada.";

    JLabel lblNome, lblPlano, lblInstrutor;
    JTextField txtNome;
    JComboBox<Plano> cbPlano;
    JComboBox<String> cbInstrutor;
    JButton btnMatricular, btnVoltar;
    JTextArea area;

    public TelaAcademia() {

        setTitle("Sistema Academia");
        setSize(500, 550);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(120, 20, 200, 25);
        add(txtNome);

        lblPlano = new JLabel("Plano:");
        lblPlano.setBounds(20, 60, 100, 25);
        add(lblPlano);

        cbPlano = new JComboBox<>();
        cbPlano.setBounds(120, 60, 200, 25);
        cbPlano.addItem(new Plano("Mensal", 1, 100));
        cbPlano.addItem(new Plano("Trimestral", 3, 250));
        cbPlano.addItem(new Plano("Anual", 12, 800));
        add(cbPlano);

        lblInstrutor = new JLabel("Instrutor:");
        lblInstrutor.setBounds(20, 100, 100, 25);
        add(lblInstrutor);

        cbInstrutor = new JComboBox<>();
        cbInstrutor.setBounds(120, 100, 200, 25);
        cbInstrutor.addItem("Noah");
        cbInstrutor.addItem("Mike");
        cbInstrutor.addItem("July");
        add(cbInstrutor);

        btnMatricular = new JButton("Matricular");
        btnMatricular.setBounds(80, 150, 120, 30);
        add(btnMatricular);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(230, 150, 120, 30);
        add(btnVoltar);

        area = new JTextArea();
        area.setBounds(20, 210, 440, 260);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        add(area);

        btnMatricular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String nome = txtNome.getText();

                Aluno aluno = new Aluno(nome, 20, "123-456-789-10", 60, 1.75);

                String nomeInstrutor = cbInstrutor.getSelectedItem().toString();

                Instrutor instrutor = new Instrutor(
                        nomeInstrutor,
                        30,
                        "111-222-333-44",
                        "12345",
                        "Musculação"
                );

                Plano plano = (Plano) cbPlano.getSelectedItem();

                Matricula matricula = new Matricula(aluno, instrutor, plano);

                ultimaMatricula = matricula.mostrarDados();

                area.setText(ultimaMatricula);
            }
        });

        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaMenu().setVisible(true);
                dispose();
            }
        });
    }
}