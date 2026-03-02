import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestCompte {

    public static void main(String[] args) {

        try (
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM compte")
        ) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String proprietaire = rs.getString("proprietaire");
                double solde = rs.getDouble("solde");

                Compte compte = new Compte(id, proprietaire, solde);

                System.out.println(compte);
            }

        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
        }
    }
}