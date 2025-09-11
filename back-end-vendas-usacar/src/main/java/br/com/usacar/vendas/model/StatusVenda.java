package br.com.usacar.vendas.model;

public enum StatusVenda {
    PENDENTE,
    FINALIZADA,
    CANCELADA,
    AGUARDANDO_PAGAMENTO;

    // Opcional: método para converter de String para Enum
    public static StatusVenda fromString(String value) {
        if (value == null) return null;
        try {
            return StatusVenda.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

}
