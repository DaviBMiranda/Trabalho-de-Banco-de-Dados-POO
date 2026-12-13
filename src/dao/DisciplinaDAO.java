package dao;

import database.DatabaseConnection;
import model.Disciplina;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DisciplinaDAO {

    public static List<Disciplina> disciplinaList = new ArrayList<>();

    public static void Create(Disciplina disciplina) {
        String sql = "INSERT INTO disciplinas (cod_D, nome, cargaHoraria) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(disciplina.getCod_D()));
            stmt.setString(2, disciplina.getNome());
            stmt.setInt(3, disciplina.getCargaHoraria());

            stmt.executeUpdate();
            System.out.println("Disciplina cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar disciplina no banco de dados", e);
        }
    }

    public static Optional<Disciplina> Read(int cod_D) {
        String sql = "SELECT * FROM disciplinas WHERE cod_D = ?";
        Optional<Disciplina> disciplina = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(cod_D));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Cria o objeto Disciplina a partir dos dados retornados
                    disciplina = Optional.of(new Disciplina(
                            rs.getInt("cod_D"),
                            rs.getString("nome"),
                            rs.getInt("cargaHoraria")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar disciplina no banco de dados", e);
        }

        return disciplina;
    }

    public static boolean Delete(int cod_D) {
        String sql = "DELETE FROM disciplinas WHERE cod_D = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(cod_D));

            stmt.executeUpdate();
            System.out.println("Disciplina excluido com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar disciplina no banco de dados", e);
        }
    }
    public static void CreateTable() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS disciplinas (
                cod_D INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                cargaHoraria INT NOT NULL
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'disciplinas' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
