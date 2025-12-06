# Backend - Sistema de Cinema

## ⚠️ IMPORTANTE: Execução Local (SEM Servidor)

**Este projeto pode ser executado localmente sem precisar instalar servidor!**

As Views Swing (interface gráfica) são aplicações desktop que rodam diretamente no Java, sem necessidade de servidor web.

## Pré-requisitos
- Java 11 ou superior
- Maven instalado
- MySQL rodando

## Configuração do Banco de Dados

1. Certifique-se de que o MySQL está rodando
2. Execute o script SQL fornecido para criar o banco `cinema` e as tabelas
3. Verifique as credenciais em `src/main/resources/application.properties`:
   - URL: `jdbc:mysql://localhost:3306/cinema`
   - Usuário: `root`
   - Senha: `root` (ou ajuste conforme sua configuração)

## Como Executar a Aplicação Localmente (SEM Servidor)

### 🎯 Opção 1: Script Automático (Mais Fácil)

**Linux/Mac:**
```bash
cd Backend
./run-local.sh
```

**Windows:**
```bash
cd Backend
run-local.bat
```

### Opção 2: Comando Maven Direto

```bash
cd Backend
mvn clean compile exec:java
```

### Opção 3: Via IDE

1. Abra o projeto no seu IDE (Eclipse, IntelliJ, VS Code, etc.)
2. Execute a classe `br.com.cinema.views.MainView` como aplicação Java
3. **NÃO configure servidor!** Apenas execute como aplicação Java normal

A tela principal será aberta com um menu para acessar todos os módulos (Filmes, Salas, Sessões, etc.)

## Como Executar o Backend Web (Opcional - Apenas se precisar da API REST)

### Opção 1: Usando Jetty Embutido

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

### Para Aplicação Local (Views Swing):
Após executar, a janela principal do sistema deve abrir automaticamente. Use o menu "Cadastros" para acessar os módulos.

### Para Backend Web (API REST):
Após iniciar o servidor, teste acessando no navegador:

- **GET**: `http://localhost:8080/api/filmes`
  - Deve retornar `[]` (array vazio) ou um JSON com filmes

## Porta

O backend web roda na porta **8080** por padrão (apenas se executar `mvn jetty:run`).
A aplicação local (Views Swing) **NÃO usa porta**, roda diretamente no Java.

## Troubleshooting

### ❌ IDE pedindo para instalar servidor:
**Solução:** Ignore essa mensagem! O projeto tem duas partes:
- **Views Swing**: Execute como aplicação Java normal (sem servidor)
- **Backend Web**: Opcional, apenas se precisar da API REST

Para executar as Views localmente:
- Use o script `run-local.sh` (Linux/Mac) ou `run-local.bat` (Windows)
- Ou execute: `mvn clean compile exec:java`
- Ou execute a classe `MainView` diretamente no IDE como aplicação Java

### Erro de conexão com banco:
- Verifique se o MySQL está rodando
- Confirme as credenciais em `src/main/resources/application.properties`
- Verifique se o banco `cinema` existe e as tabelas foram criadas
- Verifique se a senha no `application.properties` está correta

### Erro ao compilar:
- Execute `mvn clean install` para baixar todas as dependências
- Verifique se o Java 11+ está instalado: `java -version`
- Verifique se o Maven está instalado: `mvn -version`

### Porta 8080 já em uso (apenas para backend web):
- Pare outros serviços na porta 8080
- Ou altere a porta no `pom.xml` na seção `jetty-maven-plugin`

### Erro 404 (apenas para backend web):
- Verifique se o servidor está rodando (veja a mensagem "Started Jetty Server")
- Aguarde alguns segundos após iniciar
- Confirme que está acessando `http://localhost:8080/api/filmes`
