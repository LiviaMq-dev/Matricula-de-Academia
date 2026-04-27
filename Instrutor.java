public class Instrutor extends Pessoa {
    
    private String cref;
    private String especialidade;

    public Instrutor(String nome, int idade, String cpf, String cref, String especialidade) {
        super(nome, idade, cpf);
        this.cref = cref;
        this.especialidade = especialidade;
    }

    public String getCref() {
        return cref;
    }

    public String getEspecialidade() {
        return especialidade;
    }
}