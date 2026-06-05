package com.example.pet.Transformation;

public enum EnumStatusOcorrencia {
    AINDA_NAO_ENCONTRADO(1, "Ainda não encontrado"),
    VERIFICANDO_RELATO(2, "Verificando relato de achado"),
    ENCONTRADO(3, "Encontrado!!!"),
    FALECIDO(4, "Falecido"),
    DEVOLVIDO_PARA_DONO(5, "Devolvido para o dono");

    private final Integer valor;
    private final String descricao;

    EnumStatusOcorrencia(Integer valor, String descricao) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public Integer getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Obtém o enum a partir do valor numérico
     */
    public static EnumStatusOcorrencia porValor(Integer valor) {
        for (EnumStatusOcorrencia status : EnumStatusOcorrencia.values()) {
            if (status.valor.equals(valor)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status inválido: " + valor);
    }

    /**
     * Obtém a descrição legível do status
     */
    public static String obterDescricao(Integer valor) {
        try {
            return porValor(valor).descricao;
        } catch (IllegalArgumentException e) {
            return "Status desconhecido";
        }
    }
}