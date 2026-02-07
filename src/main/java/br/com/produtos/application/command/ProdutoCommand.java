package br.com.produtos.application.command;

public record ProdutoCommand(
        String descricao,
        String status
) {
        public ProdutoCommand {

                if (!status.equals("A") && !status.equals("I")) {
                        throw new IllegalArgumentException("Status deve ser A (Ativo) ou I (Inativo)");
                }
                if (descricao.trim().length() < 10) {
                        throw new IllegalArgumentException("Descrição muito curta");
                }
        }
}