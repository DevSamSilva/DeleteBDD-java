package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import db.DB;
import db.DBintegracaoException;

public class Program {

    public static void main(String[] args) {

        // Referência para a conexão com o banco de dados
        Connection conn = null;

        // PreparedStatement usado para executar o comando SQL
        PreparedStatement st = null;

        try {
            // Abre a conexão com o banco
            conn = DB.getConnection();

            // Cria o comando SQL para deletar um departamento pelo Id
            st = conn.prepareStatement(
                    "DELETE FROM department "
                            + "WHERE "
                            + "Id = ?");

            // Define qual Id será removido
            st.setInt(1, 5);

            int rowsAffected = st.executeUpdate();

            System.out.println("Pronto! Linhas afetadas: " + rowsAffected);
        } catch (SQLException e) {
            throw new DBintegracaoException(e.getMessage());
        } finally {
            DB.closeStatement(st);
            DB.closeConnection();
        }
    }

}
