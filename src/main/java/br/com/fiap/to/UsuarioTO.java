package br.com.fiap.to;

import jakarta.validation.constraints.*;

public class UsuarioTO {

    private int idUsuario;
    @NotBlank(message = "O nome não pode ficar em branco!")
    private String nome;
    @NotBlank(message = "O emial não pode estar em branco!")
    @Email(message = "Formato do email invalido!")
    private String email;
    @NotBlank(message = "A senha não pode estar em branco ou vazia!")
    private String senha;
    @Min(16)
    @Max(100)
    private int idade;

    public UsuarioTO() {
    }

    public UsuarioTO(int idUsuario, String nome, String email, String senha, int idade) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.idade = idade;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
