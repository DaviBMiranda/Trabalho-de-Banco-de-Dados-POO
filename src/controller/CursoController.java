package controller;

import dao.CursoDAO;
import model.Curso;
import view.CursoView;

import java.util.Optional;

public class CursoController {

    public static void Create() {
        Curso curso = new Curso();
        CursoView.Create(curso);

        if(curso.getCod_C() != 0) {
            CursoDAO.Create(curso);
        } else {
            CursoView.Message("Curso inválido!");
        }

    }

    public static void Read() {
        int cod_C = CursoView.Read();
        Optional<Curso> curso = CursoDAO.Read(cod_C);
        if (curso.isPresent()) {
            CursoView.Show(curso.get());
        } else {
            CursoView.Message("Curso não encontrado!");
        }
    }

    public static void Update() {
        int cod_C = CursoView.Read();
        Optional<Curso> curso = CursoDAO.Read(cod_C);
        if (curso.isPresent()) {
            CursoView.Update(curso.get());
        } else {
            CursoView.Message("Curso não encontrado!");
        }
    }

    public static void Delete() {
        int cod_C = CursoView.Read();
        if (CursoDAO.Delete(cod_C)) {
            CursoView.Message("Curso excluido com sucesso!");
        } else {
            CursoView.Message("Curso não encontrado!");
        }
    }
}
