import controller.AlunoController;

import java.util.Scanner;

public class Submenu {

    public static void Show() {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("Submenu");
            System.out.println("---------------");
            System.out.println("1 - Criar Aluno");
            System.out.println("2 - Ler Aluno");
            System.out.println("3 - Deletar Aluno");
            System.out.println("4 - Atualizar Aluno");
            System.out.println("5 - Sair");
            System.out.println("---------------");
            System.out.print("Opção: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    AlunoController.Create();
                    break;
                case 2:
                    AlunoController.Read();
                    break;
                case 3:
                    AlunoController.Delete();
                    break;
                case 4:
                    AlunoController.Update();
                    break;
            }
        }
        while (opcao < 5);
    }

}
