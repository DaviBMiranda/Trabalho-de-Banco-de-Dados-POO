package view;

import model.Disciplina;

import java.util.Scanner;

public class DisciplinaView {

    public static void Create(Disciplina disciplina) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o código da disciplina: ");
        int cod_D = scan.nextInt();
        System.out.println("Informe o nome da disciplina: ");
        String nome = scan.next();
        System.out.println("Informe a carga horária da disciplina: ");
        int cargaHoraria = scan.nextInt();

        disciplina.setCod_D(cod_D);
        disciplina.setNome(nome);
        disciplina.setCargaHoraria(cargaHoraria);
    }

    public static int Read() {
        return GetCod_D();
    }

    public static void Update(Disciplina disciplina) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o novo código da disciplina: (" + disciplina.getCod_D() + ")");
        int cod_D = scan.nextInt();
        System.out.println("Informe o novo nome da disciplina: (" + disciplina.getNome() + ")");
        String nome = scan.next();
        System.out.println("Informe a nova carga horaria da disciplina: (" + disciplina.getCargaHoraria() + ")");
        int cargaHoraria = scan.nextInt();

        disciplina.setCod_D(cod_D);
        disciplina.setNome(nome);
        disciplina.setCargaHoraria(cargaHoraria);
    }

    public static void Delete() {

    }

    public static void Show(Disciplina disciplina) {
        System.out.println("Código: " + disciplina.getCod_D());
        System.out.println("Nome: " + disciplina.getNome());
        System.out.println("Carga Horaria: " + disciplina.getCargaHoraria());
    }

    public static void Message(String message) {
        System.out.println(message);
    }

    public static int GetCod_D() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o código da disciplina: ");
        return scan.nextInt();
    }
}
