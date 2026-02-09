-- Migration: V1__Create_tables.sql
-- Description: Criação das tabelas principais


-- ============================================
-- TABELA: PRODUTO
-- ============================================
CREATE TABLE IF NOT EXISTS PRODUTO (
                                       COD_PRODUTO VARCHAR(4) NOT NULL,
                                       DES_PRODUTO VARCHAR(30) NOT NULL,
                                       STA_STATUS CHAR(1) NOT NULL DEFAULT 'A',
                                       DAT_CADASTRO TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                       DAT_ATUALIZACAO TIMESTAMP NULL,

                                       CONSTRAINT PK_PRODUTO PRIMARY KEY (COD_PRODUTO),
                                       CONSTRAINT CK_PRODUTO_STATUS CHECK (STA_STATUS IN ('A', 'I')),
                                       CONSTRAINT CK_PRODUTO_CODIGO_LENGTH CHECK (LENGTH(COD_PRODUTO) = 4)
);

COMMENT ON TABLE PRODUTO IS 'Tabela de produtos do sistema';
COMMENT ON COLUMN PRODUTO.COD_PRODUTO IS 'Código do produto (4 caracteres)';
COMMENT ON COLUMN PRODUTO.DES_PRODUTO IS 'Descrição do produto';
COMMENT ON COLUMN PRODUTO.STA_STATUS IS 'Status: A=Ativo, I=Inativo';

-- ============================================
-- TABELA: PRODUTO_COSIF
-- ============================================
CREATE TABLE IF NOT EXISTS PRODUTO_COSIF (
                                             COD_PRODUTO VARCHAR(4) NOT NULL,
                                             COD_COSIF VARCHAR(11) NOT NULL,
                                             COD_CLASSIFICACAO VARCHAR(6) NOT NULL,
                                             STA_STATUS CHAR(1) NOT NULL DEFAULT 'A',
                                             DAT_CADASTRO TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                             DAT_ATUALIZACAO TIMESTAMP NULL,

                                             CONSTRAINT PK_PRODUTO_COSIF PRIMARY KEY (COD_PRODUTO, COD_COSIF),
                                             CONSTRAINT FK_PRODUTO_COSIF_PRODUTO
                                                 FOREIGN KEY (COD_PRODUTO)
                                                     REFERENCES PRODUTO(COD_PRODUTO)
                                                     ON DELETE CASCADE,
                                             CONSTRAINT CK_PRODUTO_COSIF_STATUS CHECK (STA_STATUS IN ('A', 'I')),
                                             CONSTRAINT CK_PRODUTO_COSIF_COSIF_LENGTH CHECK (LENGTH(COD_COSIF) = 11),
                                             CONSTRAINT CK_PRODUTO_COSIF_CLASSIF_LENGTH CHECK (LENGTH(COD_CLASSIFICACAO) = 6)
);

COMMENT ON TABLE PRODUTO_COSIF IS 'Tabela de COSIF dos produtos';
COMMENT ON COLUMN PRODUTO_COSIF.COD_COSIF IS 'Código COSIF (11 caracteres)';
COMMENT ON COLUMN PRODUTO_COSIF.COD_CLASSIFICACAO IS 'Código de classificação (6 caracteres)';

-- ============================================
-- TABELA: MOVIMENTO_MANUAL
-- ============================================
CREATE TABLE IF NOT EXISTS MOVIMENTO_MANUAL (
                                                DAT_MES INTEGER NOT NULL,
                                                DAT_ANO INTEGER NOT NULL,
                                                NUM_LANCAMENTO BIGINT NOT NULL,
                                                COD_PRODUTO VARCHAR(4) NOT NULL,
                                                COD_COSIF VARCHAR(11) NOT NULL,
                                                DES_DESCRICAO VARCHAR(50) NOT NULL,
                                                DAT_MOVIMENTO TIMESTAMP NOT NULL,
                                                COD_USUARIO VARCHAR(15) NOT NULL,
                                                VAL_VALOR DECIMAL(18,2) NOT NULL,
                                                DAT_CADASTRO TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                                DAT_ATUALIZACAO TIMESTAMP NULL,

                                                CONSTRAINT PK_MOVIMENTO_MANUAL
                                                    PRIMARY KEY (DAT_MES, DAT_ANO, NUM_LANCAMENTO),
                                                CONSTRAINT FK_MOVIMENTO_PRODUTO_COSIF
                                                    FOREIGN KEY (COD_PRODUTO, COD_COSIF)
                                                        REFERENCES PRODUTO_COSIF(COD_PRODUTO, COD_COSIF)
                                                        ON DELETE CASCADE,
                                                CONSTRAINT FK_MOVIMENTO_PRODUTO
                                                    FOREIGN KEY (COD_PRODUTO)
                                                        REFERENCES PRODUTO(COD_PRODUTO)
                                                        ON DELETE CASCADE,
                                                CONSTRAINT CK_MOVIMENTO_MES CHECK (DAT_MES BETWEEN 1 AND 12),
                                                CONSTRAINT CK_MOVIMENTO_ANO CHECK (DAT_ANO BETWEEN 2000 AND 2100),
                                                CONSTRAINT CK_MOVIMENTO_VALOR CHECK (VAL_VALOR > 0)
);

COMMENT ON TABLE MOVIMENTO_MANUAL IS 'Tabela de movimentos manuais';
COMMENT ON COLUMN MOVIMENTO_MANUAL.DAT_MES IS 'Mês do movimento (1-12)';
COMMENT ON COLUMN MOVIMENTO_MANUAL.DAT_ANO IS 'Ano do movimento';
COMMENT ON COLUMN MOVIMENTO_MANUAL.NUM_LANCAMENTO IS 'Número sequencial do lançamento';
COMMENT ON COLUMN MOVIMENTO_MANUAL.VAL_VALOR IS 'Valor do movimento (deve ser positivo)';