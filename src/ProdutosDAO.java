import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {

        String sql = """
                INSERT INTO produtos (nome, valor, status)
                VALUES (?, ?, ?)
                """;

        if (produto.getNome() == null
                || produto.getNome().isBlank()
                || produto.getValor() == null
                || produto.getValor() <= 0) {

            JOptionPane.showMessageDialog(
                    null,
                    "Informe um nome e um valor válido.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        try (
                Connection conn = new conectaDAO().connectDB();
                PreparedStatement prep = conn.prepareStatement(sql)
        ) {

            prep.setString(1, produto.getNome().trim());
            prep.setInt(2, produto.getValor());
            prep.setString(3, "A Venda");

            int resultado = prep.executeUpdate();

            if (resultado > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Produto cadastrado com sucesso!",
                        "Cadastro realizado",
                        JOptionPane.INFORMATION_MESSAGE
                );

                return true;
            }

            return false;

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao cadastrar produto: "
                    + erro.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = """
                SELECT id, nome, valor, status
                FROM produtos
                ORDER BY id
                """;

        try (
                Connection conn = new conectaDAO().connectDB();
                PreparedStatement prep = conn.prepareStatement(sql);
                ResultSet resultado = prep.executeQuery()
        ) {

            while (resultado.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(resultado.getInt("id"));
                produto.setNome(resultado.getString("nome"));
                produto.setValor(resultado.getInt("valor"));
                produto.setStatus(resultado.getString("status"));

                listagem.add(produto);
            }

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao listar produtos: "
                    + erro.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return listagem;
    }
public boolean venderProduto(int id) throws SQLException {

    if (id <= 0) {
        return false;
    }

    String sql = """
            UPDATE produtos
            SET status = 'Vendido'
            WHERE id = ?
            AND status = 'A Venda'
            """;

    try (
            Connection conn = new conectaDAO().connectDB();
            PreparedStatement prep = conn.prepareStatement(sql)
    ) {

        prep.setInt(1, id);

        return prep.executeUpdate() > 0;
    }
}
public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> vendidos = new ArrayList<>();

    String sql = """
            SELECT id, nome, valor, status
            FROM produtos
            WHERE status = 'Vendido'
            ORDER BY id
            """;

    try (
            Connection conn = new conectaDAO().connectDB();
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultado = prep.executeQuery()
    ) {

        while (resultado.next()) {

            ProdutosDTO produto = new ProdutosDTO();

            produto.setId(resultado.getInt("id"));
            produto.setNome(resultado.getString("nome"));
            produto.setValor(resultado.getInt("valor"));
            produto.setStatus(resultado.getString("status"));

            vendidos.add(produto);
        }

    } catch (SQLException erro) {

        JOptionPane.showMessageDialog(
                null,
                "Erro ao listar produtos vendidos: "
                + erro.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }

    return vendidos;
}
}