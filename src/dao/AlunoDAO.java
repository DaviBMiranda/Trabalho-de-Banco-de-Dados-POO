package dao;

import database.DatabaseConnection;
import model.Aluno;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlunoDAO {

    public static List<Aluno> alunoList = new ArrayList<>();

    public static void Create(Aluno aluno) {
        String sql = "INSERT INTO alunos (matricula, nome, idade) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(aluno.getMatricula()));
            stmt.setString(2, aluno.getNome());
            stmt.setInt(3, aluno.getIdade());

            stmt.executeUpdate();
            System.out.println("Aluno cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar aluno no banco de dados", e);
        }
    }

    public static Optional<Aluno> Read(int matricula) {
        String sql = "SELECT * FROM alunos WHERE matricula = ?";
        Optional<Aluno> aluno = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(matricula));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Cria o objeto Aluno a partir dos dados retornados
                    aluno = Optional.of(new Aluno(
                            rs.getInt("matricula"),
                            rs.getString("nome"),
                            rs.getInt("idade")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar aluno no banco de dados", e);
        }

        return aluno;
    }

    public static boolean Delete(int matricula) {
        String sql = "DELETE FROM alunos WHERE matricula = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, Integer.toString(matricula));

            stmt.executeUpdate();
            System.out.println("Aluno excluido com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar aluno no banco de dados", e);
        }
    }
    public static void CreateTable() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS alunos (
                matricula INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                idade INT NOT NULL
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'alunos' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
