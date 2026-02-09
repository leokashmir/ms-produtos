package br.com.produtos.infrastructure.persistence.jpa;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class MovimentoManualId implements Serializable {

        private Integer mes;
        private Integer ano;
        private Long numeroLancamento;
        private  String codigoProduto;
        private  String codigoCosif;

        @Override
        public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;

                MovimentoManualId that = (MovimentoManualId) o;

                if (!Objects.equals(mes, that.mes)) return false;
                if (!Objects.equals(ano, that.ano)) return false;
                if (!Objects.equals(numeroLancamento, that.numeroLancamento)) return false;
                if (!Objects.equals(codigoProduto, that.codigoProduto)) return false;
                return Objects.equals(codigoCosif, that.codigoCosif);
        }

        @Override
        public int hashCode() {
                int result = mes != null ? mes.hashCode() : 0;
                result = 31 * result + (ano != null ? ano.hashCode() : 0);
                result = 31 * result + (numeroLancamento != null ? numeroLancamento.hashCode() : 0);
                result = 31 * result + (codigoProduto != null ? codigoProduto.hashCode() : 0);
                result = 31 * result + (codigoCosif != null ? codigoCosif.hashCode() : 0);
                return result;
        }

}
