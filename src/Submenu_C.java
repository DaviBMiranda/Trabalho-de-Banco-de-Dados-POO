import controller.CursoController;

import java.util.Scanner;

public class Submenu_C {

    public static void Show() {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("Submenu");
            System.out.println("---------------");
            System.out.println("1 - Criar Curso");
            System.out.println("2 - Ler Curso");
            System.out.println("3 - Deletar Curso");
            System.out.println("4 - Atualizar Curso");
            System.out.println("5 - Sair");
            System.out.println("---------------");
            System.out.print("Opção: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    CursoController.Create();
                    break;
                case 2:
                    CursoController.Read();
                    break;
                case 3:
                    CursoController.Delete();
                    break;
                case 4:
                    CursoController.Update();
                    break;
            }
        }
        while (opcao < 5);
    }
}
