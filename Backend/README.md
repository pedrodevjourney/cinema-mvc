# Backend - Sistema de Cinema

## Pré-requisitos
- Java 11 ou superior
- Maven instalado
- MySQL rodando

## Configuração do Banco de Dados

1. Certifique-se de que o MySQL está rodando
2. Execute o script SQL fornecido para criar o banco `cinema` e as tabelas
3. Verifique as credenciais em `src/main/java/br/com/cinema/util/Conexao.java`:
   - URL: `jdbc:mysql://localhost:3306/cinema`
   - Usuário: `root`
   - Senha: `29122005`

## Como Executar o Backend

### Opção 1: Usando Jetty Embutido (Recomendado - Mais Simples)

Não precisa instalar Tomcat! O Maven tem um servidor embutido.

```bash
cd Backend
mvn jetty:run
```

O servidor iniciará automaticamente na porta **8080** e você verá algo como:
```
[INFO] Started Jetty Server
[INFO] Started ServerConnector@xxxxx{HTTP/1.1, (http/1.1)}{0.0.0.0:8080}
```

Para parar o servidor, pressione `Ctrl+C`

### Opção 2: Compilar e Deploy Manual (Se preferir Tomcat)

```bash
cd Backend
mvn clean package
```

Isso gerará o arquivo `target/ROOT.war` que pode ser deployado no Tomcat se você quiser.

## Verificação

Após iniciar o servidor, teste acessando no navegador:

- **GET**: `http://localhost:8080/api/filmes`
  - Deve retornar `[]` (array vazio) ou um JSON com filmes

## Porta

O backend roda na porta **8080** por padrão.

## Troubleshooting

### Erro 404:
- Verifique se o servidor está rodando (veja a mensagem "Started Jetty Server")
- Aguarde alguns segundos após iniciar
- Confirme que está acessando `http://localhost:8080/api/filmes`

### Erro de conexão com banco:
- Verifique se o MySQL está rodando
- Confirme as credenciais em `Conexao.java`
- Verifique se o banco `cinema` existe e as tabelas foram criadas

### Erro ao compilar:
- Execute `mvn clean install` para baixar todas as dependências
- Verifique se o Java 11+ está instalado: `java -version`

### Porta 8080 já em uso:
- Pare outros serviços na porta 8080
- Ou altere a porta no `pom.xml` na seção `jetty-maven-plugin`
