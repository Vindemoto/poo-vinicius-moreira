package psv;

import java.sql.*; // Importação do pacote que contém a classe Connection

public class Conexao {

    // >>> AJUSTE AQUI se o seu MySQL tiver outra senha/usuário <<<
    private static final String HOST = "127.0.0.1";
    private static final String BANCO = "estacionamento";
    private static final String USUARIO = "root";
    private static final String SENHA = "";   // tutorial: senha em branco

    public static Connection abrirConexao() {
        Connection con = null;
        try {
            registrarDriver();
            String url = "jdbc:mysql://" + HOST + "/" + BANCO
                    + "?allowPublicKeyRetrieval=true&useSSL=false";
            con = DriverManager.getConnection(url, USUARIO, SENHA);
            System.out.println("Conexão aberta.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Driver do MySQL não encontrado: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return con;
    }

    // O tutorial usa com.mysql.jdbc.Driver (conector antigo, 5.x).
    // Conectores novos (8.x/9.x) usam com.mysql.cj.jdbc.Driver; tentamos os dois.
    private static void registrarDriver() throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            Class.forName("com.mysql.jdbc.Driver");
        }
    }

    public static void fecharConexao(Connection con) {
        try {
            if (con != null) {
                con.close();
                System.out.println("Conexão fechada.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
