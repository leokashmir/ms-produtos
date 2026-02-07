package br.com.produtos.interfaces.web.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

        @Value("${spring.application.name:Sistema de Produtos}")
        private String applicationName;

        @Value("${spring.application.version:1.0.0}")
        private String applicationVersion;

        @Value("${server.servlet.context-path:/}")
        private String contextPath;

        @Bean
        public OpenAPI customOpenAPI() {
                return new OpenAPI()
                        // Informações da API
                        .info(new Info()
                                .title("Sistema de Gestão de Produtos - API")
                                .version(applicationVersion)
                                .description("""
                            API RESTful para gestão de produtos, COSIFs e movimentos manuais.
                            
                            ### Diagrama de Estados - Produto
                            ```
                            [CRIADO] → [ATIVO] ↔ [INATIVO]
                            ```
                            
                            ### Autenticação
                            Utilize o token JWT no formato: `Authorization: Bearer {token}`
                            
                            ### Códigos de Status
                            - 200: Sucesso
                            - 201: Criado
                            - 400: Requisição inválida
                            - 401: Não autorizado
                            - 403: Proibido
                            - 404: Não encontrado
                            - 500: Erro interno
                            """)
                                .termsOfService("https://www.empresa.com/terms")
                                .contact(new Contact()
                                        .name("Suporte Técnico")
                                        .email("suporte@empresa.com")
                                        .url("https://www.empresa.com/support"))
                                .license(new License()
                                        .name("Apache 2.0")
                                        .url("http://www.apache.org/licenses/LICENSE-2.0.html")))

                        // Servidores
                        .servers(List.of(
                                new Server()
                                        .url("http://localhost:8080" + contextPath)
                                        .description("Servidor de Desenvolvimento"),
                                new Server()
                                        .url("https://api.produtos.empresa.com")
                                        .description("Servidor de Produção")
                        ))

                        // Tags (agrupamento de endpoints)
                        .tags(List.of(
                                new Tag()
                                        .name("Produtos")
                                        .description("Operações relacionadas a Produtos")
                                        .externalDocs(new io.swagger.v3.oas.models.ExternalDocumentation()
                                                .description("Documentação Completa")
                                                .url("https://docs.empresa.com/produtos")),

                                new Tag()
                                        .name("Produto COSIF")
                                        .description("Operações de COSIF do Produto"),

                                new Tag()
                                        .name("Movimentos Manuais")
                                        .description("Operações de Movimentação Manual"),

                                new Tag()
                                        .name("Relatórios")
                                        .description("Endpoints para geração de relatórios")
                        ))

                        // Segurança (JWT)
                        .components(new Components()
                                .addSecuritySchemes("bearerAuth",
                                        new SecurityScheme()
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                                .description("Insira o token JWT no formato: Bearer {token}")))

                        // Segurança global (opcional - descomente se usar)
                        // .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
                        ;
        }
}