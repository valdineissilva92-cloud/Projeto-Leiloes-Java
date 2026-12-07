import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Centraliza a conexão com o banco de dados MySQL do sistema. */
public class conectaDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/leiloes_atv3?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    /**
     * Abre uma conexão com o banco uc11.
     * Por padrão utiliza root sem senha; as propriedades db.user e db.password
     * permitem informar outras credenciais ao executar a aplicação.
     */
    public Connection connectDB() throws SQLException {
        String usuario = System.getProperty("db.user", "root");
        String senha = "29069218";
        return DriverManager.getConnection(URL, usuario, senha);
    }
}
