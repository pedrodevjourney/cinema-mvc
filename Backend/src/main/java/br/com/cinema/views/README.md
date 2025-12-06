# Views do Sistema de Cinema

Este diretório contém as interfaces gráficas (views) do sistema de cinema, desenvolvidas em Java Swing.

## Estrutura

- **MainView.java**: Tela principal com menu para acessar todos os módulos
- **FilmeView.java**: CRUD de Filmes
- **SalaView.java**: CRUD de Salas
- **SessaoView.java**: CRUD de Sessões
- **IngressoView.java**: CRUD de Ingressos
- **ProdutoView.java**: CRUD de Produtos
- **VendaProdutoView.java**: CRUD de Vendas de Produtos
- **CaixaView.java**: CRUD de Movimentações de Caixa

## Como Executar

### Opção 1: Executar diretamente pela MainView

```bash
cd Backend
mvn compile exec:java -Dexec.mainClass="br.com.cinema.views.MainView"
```

### Opção 2: Compilar e executar manualmente

```bash
cd Backend
mvn compile
java -cp target/classes:target/dependency/* br.com.cinema.views.MainView
```

### Opção 3: Executar via IDE

1. Abra o projeto no seu IDE (Eclipse, IntelliJ, etc.)
2. Execute a classe `MainView.java` como aplicação Java
3. A tela principal será aberta com um menu para acessar todos os módulos

## Requisitos

- Java 8 ou superior
- MySQL rodando e banco `cinema` criado
- Dependências do Maven instaladas (execute `mvn install` se necessário)

## Funcionalidades

Cada view possui:
- **Formulário de cadastro** com validação de campos obrigatórios
- **Tabela** listando todos os registros
- **Botões**: Salvar, Editar, Excluir, Limpar
- **Validações** de dados antes de salvar
- **Mensagens** de sucesso/erro

## Navegação

1. Execute a `MainView`
2. Use o menu **Cadastros** para acessar qualquer módulo
3. Cada módulo abre em uma janela separada
4. Preencha os campos e clique em **Salvar**
5. Para editar, selecione uma linha na tabela e clique em **Editar**
6. Para excluir, selecione uma linha e clique em **Excluir**

