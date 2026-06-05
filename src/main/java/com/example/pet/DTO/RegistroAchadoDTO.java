package com.example.pet.DTO;

import java.time.LocalDate;

public class RegistroAchadoDTO {

    private Integer achadoId;
    private Integer idRegistroPerdida;
    private LocalDate dataAchado;
    private String localAchado;
    private String detalhes;
    private Integer statusOcorrencia;

    public RegistroAchadoDTO() {
    }
    public Integer getIdRegistroPerdida() {
        return idRegistroPerdida;
    }

    public void setIdRegistroPerdida(Integer idRegistroPerdida) {
        this.idRegistroPerdida = idRegistroPerdida;
    }
    public Integer getAchadoId() {
        return achadoId;
    }

    public void setAchadoId(Integer achadoId) {
        this.achadoId = achadoId;
    }

    public LocalDate getDataAchado() {
        return dataAchado;
    }

    public void setDataAchado(LocalDate dataAchado) {
        this.dataAchado = dataAchado;
    }

    public String getLocalAchado() {
        return localAchado;
    }

    public void setLocalAchado(String localAchado) {
        this.localAchado = localAchado;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }

    public Integer getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public void setStatusOcorrencia(Integer statusOcorrencia) {
        this.statusOcorrencia = statusOcorrencia;
    }
}