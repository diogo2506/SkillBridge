package br.com.fiap.to;

import jakarta.validation.constraints.NotBlank;

public class PerfilTO {

    private int idPerfil;
    private int idUsuario;
    @NotBlank(message = "A profissão não pode ficar em branco!")
    private String profissaoAtual;
    private int anosExperiencia;
    @NotBlank(message = "O nivel de educação não pode ficar em branco!")
    private String nivelEducacao;
    @NotBlank(message = "A skill não pode ficar em branco!")
    private String skills;
    @NotBlank(message = "A cidade não pode ficar em branco!")
    private String cidade;

    public PerfilTO() {
    }

    public PerfilTO(int idPerfil, int idUsuario, String profissaoAtual, int anosExperiencia, String nivelEducacao, String skills, String cidade) {
        this.idPerfil = idPerfil;
        this.idUsuario = idUsuario;
        this.profissaoAtual = profissaoAtual;
        this.anosExperiencia = anosExperiencia;
        this.nivelEducacao = nivelEducacao;
        this.skills = skills;
        this.cidade = cidade;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getProfissaoAtual() {
        return profissaoAtual;
    }

    public void setProfissaoAtual(String profissaoAtual) {
        this.profissaoAtual = profissaoAtual;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    public String getNivelEducacao() {
        return nivelEducacao;
    }

    public void setNivelEducacao(String nivelEducacao) {
        this.nivelEducacao = nivelEducacao;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}
