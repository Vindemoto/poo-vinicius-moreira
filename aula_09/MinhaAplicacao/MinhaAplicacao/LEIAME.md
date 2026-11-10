# MinhaAplicacao – Cadastro de Usuário (Java + MySQL)

Projeto da aula DS 18/04/2024 (Prof. Thiago/Juarez), seguindo os 10 passos do roteiro.

## Estrutura

```
MinhaAplicacao/
├── banco/script.sql              (Passo 1 – banco e tabela)
├── lib/                          (coloque aqui o mysql-connector-java .jar)
└── src/
    ├── factory/ConnectionFactory.java   (Passo 3)
    ├── factory/TestaConexao.java        (Passo 3)
    ├── modelo/Usuario.java              (Passo 4)
    ├── dao/UsuarioDAO.java              (Passo 5)
    └── gui/UsuarioGUI.java              (Passos 6 a 9: formulário, SAIR, LIMPAR, CADASTRAR)
```

## Como usar

1. **Banco:** abra o MySQL Workbench e execute `banco/script.sql`.
2. **NetBeans:** Arquivo > Novo projeto > Java > Aplicativo Java, nome `MinhaAplicacao`, desmarque "Criar classe principal".
3. Copie as pastas `factory`, `modelo`, `dao` e `gui` de `src/` para "Pacotes de códigos-fonte" do projeto.
4. **Driver JDBC:** baixe o MySQL Connector/J (jar), clique com o botão direito em *Bibliotecas > Adicionar JAR/pasta...* e selecione o jar.
5. Execute `TestaConexao` (Shift+F6). Deve aparecer "Conexão aberta!".
6. Execute `UsuarioGUI` (Shift+F6) e cadastre um usuário.
7. **Consulta (Passo 10):** no Workbench, `use projetojava; select * from usuario;`.

## Observações

- Usuário `root` e senha vazia em `ConnectionFactory`; ajuste se o seu MySQL for diferente.
- Se a conexão falhar, informe a porta: `jdbc:mysql://localhost:3307/projetojava`.
- No roteiro, `Package factory;` aparece com "P" maiúsculo; o correto em Java é `package` minúsculo (corrigido aqui).
- O formulário foi escrito em código (sem o arquivo `.form` do NetBeans), com os mesmos nomes de componentes do roteiro (jTextField1..4, jButton1..3).
