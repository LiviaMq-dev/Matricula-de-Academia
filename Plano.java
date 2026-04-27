public class Plano {
    private String nomePlano;
    private int duracao;
    private double valor;

    public Plano(String nomePlano, int duracao, double valor) {
        this.nomePlano = nomePlano;
        this.duracao = duracao;
        this.valor = valor;
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public int getDuracao() {
        return duracao;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nomePlano;
    }
}
