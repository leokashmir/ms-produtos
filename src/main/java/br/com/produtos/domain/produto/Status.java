package br.com.produtos.domain.produto;

public enum Status {
        A("ATIVO"),
        I("INATIVO");

        private final String status;

        Status(String tipo) {
                this.status = tipo;
        }

        public String getValor() {
                return status;
        }
}
