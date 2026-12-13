package view;

import model.Curso;

import java.util.Scanner;

public class CursoView {

    public static void Create(Curso curso) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o código do curso: ");
        int cod_C = scan.nextInt();
        System.out.println("Informe o nome do curso: ");
        String nome = scan.next();
        System.out.println("Informe o turno do curso: ");
        String turno = scan.next();

        curso.setCod_C(cod_C);
        curso.setNome(nome);
        curso.setTurno(turno);
    }

    public static int Read() {
        return GetCod_C();
    }

    public static void Update(Curso curso) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o novo código do curso: (" + curso.getCod_C() + ")");
        int cod_C = scan.nextInt();
        System.out.println("Informe o novo nome do curso: (" + curso.getNome() + ")");
        String nome = scan.next();
        System.out.println("Informe o novo turno do curso: (" + curso.getTurno() + ")");
        String turno = scan.next();

        curso.setCod_C(cod_C);
        curso.setNome(nome);
        curso.setTurno(turno);
    }

    public static void Delete() {

    }

    public static void Show(Curso curso) {
        System.out.println("Cod_C: " + curso.getCod_C());
        System.out.println("Nome: " + curso.getNome());
        System.out.println("Turno: " + curso.getTurno());
    }

    public static void Message(String message) {
        System.out.println(message);
    }

    public static int GetCod_C() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Informe o código do curso: ");
        return scan.nextInt();
    }
}
