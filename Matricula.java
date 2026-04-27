public class Matricula {

    private static int contador = 1000;

    private int numeroMatricula;
    private Aluno aluno;
    private Instrutor instrutor;
    private Plano plano;

    public Matricula(Aluno aluno, Instrutor instrutor, Plano plano) {
        contador++;
        this.numeroMatricula = contador;

        this.aluno = aluno;
        this.instrutor = instrutor;
        this.plano = plano;
    }

    public String mostrarDados() {
        return "Matrícula Nº: " + numeroMatricula
                + "\nAluno: " + aluno.getNome()
                + "\nCPF: " + aluno.getCpf()
                + "\nPeso: " + aluno.getPeso() + " kg"
                + "\nPlano: " + plano.getNomePlano()
                + "\nDuração: " + plano.getDuracao() + " meses"
                + "\nValor: R$ " + plano.getValor()
                + "\nInstrutor: " + instrutor.getNome()
                + "\nEspecialidade: " + instrutor.getEspecialidade();
    }
}