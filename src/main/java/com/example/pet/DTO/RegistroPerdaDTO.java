package com.example.pet.DTO;

public class RegistroPerdaDTO {
    // Dados do Pet
    private String nome;
    private String dataNascimento; // Recebe como String do HTML
    private String cor;
    private String raca;
    private boolean rastejante;
    private boolean voador;
    private int especieId;
    private String detalhes;
    // Dados da Perda
    private int perdaId;
    private String local;
    private String dataOcorrido;
    private String descricao;
    private String urlImagem;
    private String valoresBusca;
    private int petId;
    private int status;
    
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getDataNascimento() {
		return dataNascimento;
	}
	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getRaca() {
		return raca;
	}
	public void setRaca(String raca) {
		this.raca = raca;
	}
	public boolean isRastejante() {
		return rastejante;
	}
	public void setRastejante(boolean rastejante) {
		this.rastejante = rastejante;
	}

	public String getLocal() {
		return local;
	}
	public void setLocal(String local) {
		this.local = local;
	}
	public String getDataOcorrido() {
		return dataOcorrido;
	}
	public void setDataOcorrido(String dataOcorrido) {
		this.dataOcorrido = dataOcorrido;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public boolean isVoador() {
		return voador;
	}
	public void setVoador(boolean voador) {
		this.voador = voador;
	}

	public String getDetalhes() {
		return detalhes;
	}
	public void setDetalhes(String detalhes) {
		this.detalhes = detalhes;
	}

	public String getUrlImagem() {
		return urlImagem;
	}
	public void setUrlImagem(String urlImagem) {
		this.urlImagem = urlImagem;
	}
	
	public String getValoresBusca()
	{
		return valoresBusca;
	}
	public void setValoresBusca(String valoresBusca)
	{
		this.valoresBusca = valoresBusca;
	}
	
	public int getEspecieId() {
		return especieId;
	}
	public void setEspecieId(int especieId) {
		this.especieId = especieId;
	}
	public int getPerdaId() {
		return perdaId;
	}
	public void setPerdaId(int perdaId) {
		this.perdaId = perdaId;
	}
	public int getPetId() {
		return petId;
	}
	public void setPetId(int petId) {
		this.petId = petId;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
}
