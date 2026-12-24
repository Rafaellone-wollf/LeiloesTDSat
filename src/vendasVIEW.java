import java.awt.BorderLayout;
import java.awt.Font;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    private final DefaultTableModel modelo;
    private final JTable tabela;

    public vendasVIEW() {

        setTitle("Sistema de Leilões - Vendas");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "Produtos Vendidos",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        titulo.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Produto",
                    "Valor",
                    "Status"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setRowHeight(28);
        tabela.setAutoCreateRowSorter(true);

        JScrollPane painelTabela = new JScrollPane(tabela);

        add(painelTabela, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();

        JButton btnAtualizar = new JButton("Atualizar");

        JButton btnVoltar = new JButton("Voltar");

        btnAtualizar.addActionListener(
                e -> carregarVendas()
        );

        btnVoltar.addActionListener(
                e -> dispose()
        );

        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnVoltar);

        add(painelBotoes, BorderLayout.SOUTH);

        carregarVendas();
    }

    private void carregarVendas() {

        modelo.setRowCount(0);

        ProdutosDAO dao = new ProdutosDAO();

        NumberFormat moeda = NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("pt-BR")
        );

        for (ProdutosDTO produto
                : dao.listarProdutosVendidos()) {

            modelo.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                moeda.format(produto.getValor()),
                produto.getStatus()
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new vendasVIEW().setVisible(true)
        );
    }
}