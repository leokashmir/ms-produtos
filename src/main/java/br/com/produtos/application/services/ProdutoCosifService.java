package br.com.produtos.application.services;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.application.mapper.ProdutoCosifAplicationMapper;
import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.repository.ProdutoCosifInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoCosifService {

        private final ProdutoCosifInterface produtoCosifInterface;
        private final ProdutoCosifAplicationMapper produtoCosifAplicationMapper;

        public ProdutoCosifDTO criarProdutoCosif(ProdutoCosifDTO produtoCosifDTO) {

                ProdutoCosif produtoCosif = produtoCosifAplicationMapper.toDomain(produtoCosifDTO);
                ProdutoCosif produtoCosifSalvo = produtoCosifInterface.salvar(produtoCosif);
                return produtoCosifAplicationMapper.toDTO(produtoCosifSalvo);
        }

        public ProdutoCosifDTO atualizarProdutoCosif(String produtoCodigo, String cosifCodigo, ProdutoCosifDTO produtoCosifDTO) {

                ProdutoCosif produtoCosif = produtoCosifAplicationMapper.toDomain(produtoCosifDTO);
                ProdutoCosif produtoCosifExistente = produtoCosifInterface.buscar(produtoCodigo, cosifCodigo);
                if (produtoCosifExistente == null) {
                        throw new IllegalArgumentException("ProdutoCosif não encontrado");
                }
                produtoCosif.setCodigoProduto(produtoCodigo);
                produtoCosif.setCodigoCosif(cosifCodigo);
                produtoCosif.setStatus(produtoCosifExistente.getStatus());
                produtoCosif.setClassificacao(produtoCosifExistente.getClassificacao());
                ProdutoCosif produtoCosifAtualizado = produtoCosifInterface.salvar(produtoCosif);
                return produtoCosifAplicationMapper.toDTO(produtoCosifAtualizado);
        }

        public List<ProdutoCosifDTO> listarProdutosCosif() {
                List<ProdutoCosif> produtosCosif = produtoCosifInterface.buscar();

                return produtosCosif.stream()
                        .map(pc -> ProdutoCosifDTO.builder()
                                .codigoProduto(pc.getCodigoProduto())
                                .codigoCosif(pc.getCodigoCosif())
                                .classificacao(pc.getClassificacao())
                                .status(pc.getStatus())
                                .build())
                        .toList();
        }

        public List<ProdutoCosifDTO> listarProdutosCosifPorCodigoProduto(String codigoProduto) {
                List<ProdutoCosif> produtosCosif = produtoCosifInterface.buscarPorCodigoProduto(codigoProduto);

                return produtosCosif.stream()
                        .map(pc -> ProdutoCosifDTO.builder()
                                .codigoProduto(pc.getCodigoProduto())
                                .codigoCosif(pc.getCodigoCosif())
                                .classificacao(pc.getClassificacao())
                                .status(pc.getStatus())
                                .build())
                        .toList();
        }

        public void deletarProdutoCosif(String produtoCodigo, String cosifCodigo) {
                produtoCosifInterface.deletar(produtoCodigo, cosifCodigo);
        }

        public boolean buscarPorCodigoProdutoECodigoCosif(String codProduto, String codigoCosif) {
                return produtoCosifInterface.buscarPorCodigoProdutoECodigoCosif(codProduto, codigoCosif);
        }
}