import controller.DisciplinaController;

import java.util.Scanner;

public class Submenu_D {

    public static void Show() {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("Submenu");
            System.out.println("---------------");
            System.out.println("1 - Criar Disciplina");
            System.out.println("2 - Ler Disciplina");
            System.out.println("3 - Deletar Disciplina");
            System.out.println("4 - Atualizar Disciplina");
            System.out.println("5 - Sair");
            System.out.println("---------------");
            System.out.print("Opção: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    DisciplinaController.Create();
                    break;
                case 2:
                    DisciplinaController.Read();
                    break;
                case 3:
                    DisciplinaController.Delete();
                    break;
                case 4:
                    DisciplinaController.Update();
                    break;
            }
        }
        while (opcao < 5);
    }
}
