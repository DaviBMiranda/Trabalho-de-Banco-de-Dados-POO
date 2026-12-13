package dao;

import database.DatabaseConnection;
import model.Curso;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoDAO {

    public static List<Curso> cursoList = new ArrayList<>();

    public static void Create(Curso curso) {
        String sql = "INSERT INTO cursos (cod_C, nome, turno) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(curso.getCod_C()));
            stmt.setString(2, curso.getNome());
            stmt.setString(3, curso.getTurno());

            stmt.executeUpdate();
            System.out.println("Curso cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar curso no banco de dados", e);
        }
    }

    public static Optional<Curso> Read(int cod_C) {
        String sql = "SELECT * FROM cursos WHERE cod_C = ?";
        Optional<Curso> curso = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(cod_C));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Cria o objeto Curso a partir dos dados retornados
                    curso = Optional.of(new Curso(
                            rs.getInt("cod_C"),
                            rs.getString("nome"),
                            rs.getString("turno")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar curso no banco de dados", e);
        }

        return curso;
    }

    public static boolean Delete(int cod_C) {
        String sql = "DELETE FROM cursos WHERE cod_C = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(cod_C));

            stmt.executeUpdate();
            System.out.println("Curso excluido com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar curso no banco de dados", e);
        }
    }
    public static void CreateTable() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS cursos (
                cod_C INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                turno VARCHAR(9) NOT NULL
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'cursos' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
