# Estacionamento — Aplicação Java + MySQL (Parte I e II do tutorial)

CRUD de carros (placa, cor, descrição) com tela Swing.

```
Estacionamento/
├── banco.sql            <- cria o banco e a tabela (Parte I, passos 2–5)
├── src/psv/
│   ├── Conexao.java     <- abre/fecha conexão
│   ├── CarroBean.java   <- atributos + get/set
│   ├── CarroDAO.java    <- inserir, alterar, excluir, listarTodos
│   ├── Teste.java       <- teste no console
│   └── Main.java        <- tela "Cadastramento de veículos" (era FrmCarro)
├── lib/                 <- coloque aqui o conector do MySQL
├── manifest.txt
├── compilar.bat / compilar.sh   <- gera dist/Estacionamento.jar
└── executar.bat / executar.sh   <- abre o aplicativo
```

## 1. O que instalar

1. **Java JDK 8 ou superior** (testado com JDK 21). Confira no terminal: `java -version` e `javac -version`.
2. **MySQL Server** (5.7 / 8.x) rodando na sua máquina.
3. **Conector do MySQL** (Connector/J): https://dev.mysql.com/downloads/connector/j/
   - Baixe o "Platform Independent" (.zip), extraia e pegue o arquivo `mysql-connector-j-X.X.X.jar`.
   - Copie para a pasta `lib/` e **renomeie para `mysql-connector-j.jar`**.
4. (Opcional) **NetBeans**, se quiser abrir como no tutorial.

## 2. Criar o banco de dados

Abra o *MySQL Command Line Client* (ou MySQL Workbench), entre com a senha e rode o conteúdo de `banco.sql`:

```sql
create database if not exists estacionamento;
use estacionamento;
create table if not exists carro(
  placa char(7) not null primary key,
  cor varchar(20),
  descricao varchar(100)
);
```

Pelo terminal também funciona: `mysql -u root -p < banco.sql`

## 3. Ajustar usuário e senha (importante)

O tutorial usa usuário `root` com **senha em branco**. Se o seu MySQL tem senha (o mais comum), abra
`src/psv/Conexao.java` e altere no topo:

```java
private static final String USUARIO = "root";
private static final String SENHA = "SUA_SENHA_AQUI";
```

## 4. Compilar e rodar (sem NetBeans)

**Windows:** dê duplo clique em `compilar.bat` e depois em `executar.bat`.

**Linux / macOS:**
```bash
./compilar.sh
./executar.sh
```

Isso gera `dist/Estacionamento.jar`. Os scripts `executar` já incluem a pasta `lib/` no classpath.

Para abrir o `.jar` com **duplo clique**, copie a pasta `lib` para dentro de `dist/`
(o manifesto procura `lib/mysql-connector-j.jar` ao lado do `.jar`, igual ao NetBeans).

## 5. Usando a tela

| Botão | O que faz |
|---|---|
| Incluir | grava um carro novo (placa não pode repetir) |
| Pesquisar | lista todos os carros na tabela |
| (clicar numa linha) | joga os dados da linha nos campos |
| Alterar | altera cor/descrição da placa informada (a placa não muda) |
| Excluir | pergunta "Sim/Não" e exclui a placa informada |
| Limpar | limpa campos, mensagem e tabela |
| Fechar | encerra |

A mensagem de retorno (ex.: "Inserido com sucesso.") aparece em vermelho acima dos botões.

Para testar só o banco, sem tela: `java -cp "dist/Estacionamento.jar:lib/*" psv.Teste` (Windows: `;` no lugar de `:`).

## 6. Abrir no NetBeans (opcional, como no tutorial)

1. *Arquivo → Novo projeto → Java → Aplicativo Java*, nome `Estacionamento`, **desmarque** "Criar classe principal".
2. Copie os 5 arquivos de `src/psv/` para `Pacotes de código-fonte → psv`.
3. Botão direito em *Bibliotecas → Adicionar JAR/pasta* → escolha o conector do MySQL.
4. Defina `psv.Main` como classe principal (*Propriedades → Executar*) e aperte **F6**.
5. Para gerar o jar: *Executar → Limpar e Construir Projeto* (Shift+F11). O resultado fica em `dist/`, com a pasta `lib` junto.

## 7. Problemas comuns

- **"Driver do MySQL não encontrado"**: o conector não está em `lib/` ou o nome não é `mysql-connector-j.jar`.
- **"Access denied for user 'root'"**: senha errada em `Conexao.java`.
- **"Communications link failure" / "Connection refused"**: o MySQL não está rodando.
- **"Unknown database 'estacionamento'"**: você não executou o `banco.sql`.
- **"Data too long for column 'placa'"**: a placa tem no máximo 7 caracteres (ex.: `JKK1900`).

## O que mudou em relação ao tutorial

- A conexão tenta o driver novo (`com.mysql.cj.jdbc.Driver`) e cai para o antigo do tutorial (`com.mysql.jdbc.Driver`).
- Usuário/senha ficam em constantes em `Conexao.java`.
- A tela foi escrita à mão (layout equivalente) em vez de gerada pelo editor visual do NetBeans; os nomes dos componentes são os do tutorial.
- Se o banco estiver fora do ar, a tela mostra um aviso em vez de dar erro.
