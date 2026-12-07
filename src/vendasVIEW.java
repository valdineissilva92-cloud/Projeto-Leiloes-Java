import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/** Tela de consulta dos produtos vendidos. */
public class vendasVIEW extends JFrame {
    private final DefaultTableModel modelo;

    public vendasVIEW() {
        setTitle("Produtos Vendidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 360);
        setResizable(false);
        setLayout(null);

        JLabel titulo = new JLabel("Produtos Vendidos", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Lucida Fax", java.awt.Font.PLAIN, 18));
        titulo.setBounds(120, 18, 320, 30);
        add(titulo);

        modelo = new DefaultTableModel(new Object[]{"ID", "Nome", "Valor", "Status"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabela = new JTable(modelo);
        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBounds(35, 65, 490, 200);
        add(rolagem);

        JButton atualizar = new JButton("Atualizar");
        atualizar.setBounds(325, 285, 95, 28);
        atualizar.addActionListener(e -> listarProdutosVendidos());
        add(atualizar);

        JButton voltar = new JButton("Voltar");
        voltar.setBounds(430, 285, 95, 28);
        voltar.addActionListener(e -> dispose());
        add(voltar);

        listarProdutosVendidos();
        setLocationRelativeTo(null);
    }

    private void listarProdutosVendidos() {
        modelo.setRowCount(0);
        try {
            ArrayList<ProdutosDTO> produtos = new ProdutosDAO().listarProdutosVendidos();
            for (ProdutosDTO produto : produtos) {
                modelo.addRow(new Object[]{produto.getId(), produto.getNome(), produto.getValor(), produto.getStatus()});
            }
            if (produtos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ainda não existem produtos vendidos.", "Consulta de vendas", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(this, "Não foi possível consultar as vendas: " + erro.getMessage(), "Erro na consulta", JOptionPane.ERROR_MESSAGE);
        }
    }
}
