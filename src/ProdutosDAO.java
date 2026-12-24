import java.sql.Connection;
import java.sql.PreparedStatement;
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

        return new ArrayList<>();
    }
}