import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class conectaDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/uc11"
            + "?serverTimezone=America/Sao_Paulo";

    private static final String USUARIO = "root";

    private static String senhaSessao;

    public Connection connectDB() throws SQLException {

        if (senhaSessao == null) {

            JPasswordField campoSenha = new JPasswordField();

            int opcao = JOptionPane.showConfirmDialog(
                    null,
                    campoSenha,
                    "Informe a senha do MySQL",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (opcao != JOptionPane.OK_OPTION) {
                throw new SQLException("Conexão cancelada.");
            }

            senhaSessao = new String(campoSenha.getPassword());
        }

        Properties propriedades = new Properties();

        propriedades.setProperty("user", USUARIO);
        propriedades.setProperty("password", senhaSessao);

        try {

            return new com.mysql.cj.jdbc.Driver()
                    .connect(URL, propriedades);

        } catch (SQLException erro) {

            senhaSessao = null;
            throw erro;
        }
    }
}