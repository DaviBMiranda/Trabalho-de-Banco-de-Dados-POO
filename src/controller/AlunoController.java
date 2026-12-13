package controller;

import dao.AlunoDAO;
import model.Aluno;
import view.AlunoView;

import java.util.Optional;

public class AlunoController {

    public static void Create() {
        Aluno aluno = new Aluno();
        AlunoView.Create(aluno);

        if(aluno.getMatricula() != 0) {
            AlunoDAO.Create(aluno);
        } else {
            AlunoView.Message("Aluno inválido!");
        }

    }

    public static void Read() {
        int matricula = AlunoView.Read();
        Optional<Aluno> aluno = AlunoDAO.Read(matricula);
        if (aluno.isPresent()) {
            AlunoView.Show(aluno.get());
        } else {
            AlunoView.Message("Aluno não encontrado!");
        }
    }

    public static void Update() {
        int matricula = AlunoView.Read();
        Optional<Aluno> aluno = AlunoDAO.Read(matricula);
        if (aluno.isPresent()) {
            AlunoView.Update(aluno.get());
        } else {
            AlunoView.Message("Aluno não encontrado!");
        }
    }

    public static void Delete() {
        int matricula = AlunoView.Read();
        if (AlunoDAO.Delete(matricula)) {
            AlunoView.Message("Aluno excluido com sucesso!");
        } else {
            AlunoView.Message("Aluno não encontrado!");
        }
    }

}
