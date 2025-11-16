package Estruturas_E_Interface.model;

public class Cliente {
    private String nome;
    private String senha;

    public Cliente(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + " (Senha: " + senha + ")";
    }
}
