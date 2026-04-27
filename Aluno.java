public class Aluno extends Pessoa {
    private double peso;
    private double altura;

    public Aluno(String nome, int idade, String cpf, double peso, double altura) {
        super(nome, idade, cpf);
        this.peso = peso;
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }
}