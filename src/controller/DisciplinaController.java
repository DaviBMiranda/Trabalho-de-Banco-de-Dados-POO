package controller;

import dao.DisciplinaDAO;
import model.Disciplina;
import view.DisciplinaView;

import java.util.Optional;

public class DisciplinaController {

    public static void Create() {
        Disciplina disciplina = new Disciplina();
        DisciplinaView.Create(disciplina);

        if(disciplina.getCod_D() != 0) {
            DisciplinaDAO.Create(disciplina);
        } else {
            DisciplinaView.Message("Disciplina inválido!");
        }

    }

    public static void Read() {
        int cod_D = DisciplinaView.Read();
        Optional<Disciplina> disciplina = DisciplinaDAO.Read(cod_D);
        if (disciplina.isPresent()) {
            DisciplinaView.Show(disciplina.get());
        } else {
            DisciplinaView.Message("Disciplina não encontrado!");
        }
    }

    public static void Update() {
        int cod_D = DisciplinaView.Read();
        Optional<Disciplina> disciplina = DisciplinaDAO.Read(cod_D);
        if (disciplina.isPresent()) {
            DisciplinaView.Update(disciplina.get());
        } else {
            DisciplinaView.Message("Disciplina não encontrado!");
        }
    }

    public static void Delete() {
        int cod_D = DisciplinaView.Read();
        if (DisciplinaDAO.Delete(cod_D)) {
            DisciplinaView.Message("Disciplina excluido com sucesso!");
        } else {
            DisciplinaView.Message("Disciplina não encontrado!");
        }
    }
}
