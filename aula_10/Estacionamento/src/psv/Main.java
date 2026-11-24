package psv;

import javax.swing.table.*;
import java.sql.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Formulário "Cadastramento de veículos" (Parte II do tutorial).
 * No tutorial a classe se chama FrmCarro e depois é renomeada para Main
 * para gerar o .jar; aqui já está como Main.
 */
public class Main extends JFrame {

    public Main() {
        initComponents();
    }

    private void initComponents() {
        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        jPanel2 = new JPanel();
        jLabel2 = new JLabel();
        txtPlaca = new JTextField();
        jLabel3 = new JLabel();
        txtCor = new JTextField();
        jLabel4 = new JLabel();
        txtDescricao = new JTextField();
        lblMensagem = new JLabel();
        jPanel3 = new JPanel();
        btnIncluir = new JButton("Incluir");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");
        Limpar = new JButton("Limpar");
        btnFechar = new JButton("Fechar");
        jScrollPane1 = new JScrollPane();
        tblConsulta = new JTable();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Estacionamento");
        setResizable(false);

        // Faixa superior (branca) com o título
        jPanel1.setBackground(new Color(255, 255, 255));
        jPanel1.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));
        jLabel1.setFont(new Font("Arial Black", 0, 20));
        jLabel1.setForeground(new Color(204, 102, 0));
        jLabel1.setText("Cadastramento de veículos");
        jPanel1.add(jLabel1);

        // Painel dos campos (cinza)
        jPanel2.setBackground(new Color(204, 204, 204));
        jPanel2.setLayout(new GridBagLayout());
        jLabel2.setText("Placa");
        jLabel3.setText("Cor");
        jLabel4.setText("Descrição");
        txtPlaca.setColumns(10);
        txtCor.setColumns(18);
        lblMensagem.setFont(new Font("Arial Black", 0, 14));
        lblMensagem.setForeground(new Color(255, 102, 102));
        lblMensagem.setText(" ");

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 10, 5, 10);
        g.anchor = GridBagConstraints.WEST;
        g.gridx = 0; g.gridy = 0; jPanel2.add(jLabel2, g);
        g.gridx = 1; jPanel2.add(txtPlaca, g);
        g.gridx = 0; g.gridy = 1; jPanel2.add(jLabel3, g);
        g.gridx = 1; jPanel2.add(txtCor, g);
        g.gridx = 0; g.gridy = 2; jPanel2.add(jLabel4, g);
        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        jPanel2.add(txtDescricao, g);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2; jPanel2.add(lblMensagem, g);

        // Painel dos botões
        jPanel3.setBackground(new Color(204, 204, 204));
        jPanel3.setLayout(new FlowLayout(FlowLayout.CENTER, 18, 8));
        jPanel3.add(btnIncluir);
        jPanel3.add(btnAlterar);
        jPanel3.add(btnExcluir);
        jPanel3.add(btnPesquisar);
        jPanel3.add(Limpar);
        jPanel3.add(btnFechar);

        // Tabela: 3 colunas, 0 linhas, não editável, colunas não redimensionáveis
        tblConsulta.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"Placa", "Cor", "Descrição"}) {
            Class[] types = new Class[]{String.class, String.class, String.class};
            boolean[] canEdit = new boolean[]{false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblConsulta);
        tblConsulta.getColumnModel().getColumn(0).setResizable(false);
        tblConsulta.getColumnModel().getColumn(1).setResizable(false);
        tblConsulta.getColumnModel().getColumn(2).setResizable(false);
        jScrollPane1.setPreferredSize(new Dimension(600, 236));

        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setBackground(new Color(204, 204, 204));
        jPanel4.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        jPanel4.add(jScrollPane1, BorderLayout.CENTER);

        // Eventos (mouseClicked, como no tutorial)
        btnIncluir.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { btnIncluirMouseClicked(evt); }
        });
        btnAlterar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { btnAlterarMouseClicked(evt); }
        });
        btnExcluir.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { btnExcluirMouseClicked(evt); }
        });
        btnPesquisar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { btnPesquisarMouseClicked(evt); }
        });
        Limpar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { LimparMouseClicked(evt); }
        });
        btnFechar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { btnFecharMouseClicked(evt); }
        });
        tblConsulta.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) { tblConsultaMouseClicked(evt); }
        });

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(jPanel2, BorderLayout.NORTH);
        centro.add(jPanel3, BorderLayout.CENTER);
        centro.add(jPanel4, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(jPanel1, BorderLayout.NORTH);
        getContentPane().add(centro, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
    }

    private void LimparMouseClicked(MouseEvent evt) {
        txtPlaca.setText("");
        txtCor.setText("");
        txtDescricao.setText("");
        lblMensagem.setText("");

        DefaultTableModel tbm = (DefaultTableModel) tblConsulta.getModel();
        for (int i = tbm.getRowCount() - 1; i >= 0; i--) {
            tbm.removeRow(i);
        }
    }

    private void btnFecharMouseClicked(MouseEvent evt) {
        System.exit(0);
    }

    private void btnIncluirMouseClicked(MouseEvent evt) {
        Connection con = Conexao.abrirConexao();
        if (con == null) { erroConexao(); return; }
        CarroBean cb = new CarroBean();
        CarroDAO cd = new CarroDAO(con);

        cb.setPlaca(txtPlaca.getText());
        cb.setCor(txtCor.getText());
        cb.setDescricao(txtDescricao.getText());

        lblMensagem.setText(cd.inserir(cb));
        Conexao.fecharConexao(con);
    }

    private void btnPesquisarMouseClicked(MouseEvent evt) {
        Connection con = Conexao.abrirConexao();
        if (con == null) { erroConexao(); return; }
        CarroDAO cd = new CarroDAO(con);

        java.util.List<CarroBean> listaCarro = cd.listarTodos();
        DefaultTableModel tbm = (DefaultTableModel) tblConsulta.getModel();

        for (int i = tbm.getRowCount() - 1; i >= 0; i--) {
            tbm.removeRow(i);
        }

        if (listaCarro != null) {
            int i = 0;
            for (CarroBean cb : listaCarro) {
                tbm.addRow(new String[1]);
                tblConsulta.setValueAt(cb.getPlaca(), i, 0);
                tblConsulta.setValueAt(cb.getCor(), i, 1);
                tblConsulta.setValueAt(cb.getDescricao(), i, 2);
                i++;
            }
        }
        Conexao.fecharConexao(con);
    }

    private void tblConsultaMouseClicked(MouseEvent evt) {
        int linha = tblConsulta.getSelectedRow();
        if (linha < 0) { return; }

        String placa = (String) tblConsulta.getValueAt(linha, 0);
        String cor = (String) tblConsulta.getValueAt(linha, 1);
        String descricao = (String) tblConsulta.getValueAt(linha, 2);

        txtPlaca.setText(placa);
        txtCor.setText(cor);
        txtDescricao.setText(descricao);
    }

    private void btnAlterarMouseClicked(MouseEvent evt) {
        Connection con = Conexao.abrirConexao();
        if (con == null) { erroConexao(); return; }
        CarroBean cb = new CarroBean();
        CarroDAO cd = new CarroDAO(con);

        cb.setPlaca(txtPlaca.getText());
        cb.setCor(txtCor.getText());
        cb.setDescricao(txtDescricao.getText());

        lblMensagem.setText(cd.alterar(cb));
        Conexao.fecharConexao(con);
    }

    private void btnExcluirMouseClicked(MouseEvent evt) {
        Connection con = Conexao.abrirConexao();
        if (con == null) { erroConexao(); return; }
        CarroBean cb = new CarroBean();
        CarroDAO cd = new CarroDAO(con);

        cb.setPlaca(txtPlaca.getText());

        Object[] opcoes = {"Sim", "Não"};
        int i = JOptionPane.showOptionDialog(null,
                "Deseja excluir esse veículo: " + txtPlaca.getText() + "?", "Exclusão",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                opcoes, opcoes[0]);

        if (i == JOptionPane.YES_OPTION) {
            lblMensagem.setText(cd.excluir(cb));
        }
        Conexao.fecharConexao(con);
    }

    private void erroConexao() {
        lblMensagem.setText("Sem conexão com o banco (veja o console).");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    private JButton Limpar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnFechar;
    private JButton btnIncluir;
    private JButton btnPesquisar;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JPanel jPanel1;
    private JPanel jPanel2;
    private JPanel jPanel3;
    private JScrollPane jScrollPane1;
    private JLabel lblMensagem;
    private JTable tblConsulta;
    private JTextField txtCor;
    private JTextField txtDescricao;
    private JTextField txtPlaca;
}
