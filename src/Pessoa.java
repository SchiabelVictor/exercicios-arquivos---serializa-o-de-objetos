import java.io.Serializable;

public class Pessoa implements Serializable{
    private static final long serialVersionUID = 1L;
    private String nome;
    private int idade;

    

    private transient String senha;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;

    }

    @Override
    public String toString(){
        return("Nome: " + this.nome + " Idade: " + this.idade);
    }
    
    public String getSenha() {
        return this.senha;
    }
}