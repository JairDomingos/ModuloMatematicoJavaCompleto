
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            InputHelper in = new InputHelper(sc);
            int opcao;

            do {
                System.out.println("\n===== MODULO MATEMATICO COMPUTACIONAL =====");
                System.out.println("1 - Operacoes com Conjuntos");
                System.out.println("2 - Funcoes e Media");
                System.out.println("3 - Logica de Decisao");
                System.out.println("4 - Probabilidade");
                System.out.println("5 - Vetores e Matrizes");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opcao: ");

                opcao = in.nextInt();

                switch (opcao) {
                    case 1:
                        Conjuntos.executar(in);
                        break;
                    case 2:
                        Funcoes.executar(in);
                        break;
                    case 3:
                        LogicaDecisao.executar(in);
                        break;
                    case 4:
                        Probabilidade.executar(in);
                        break;
                    case 5:
                        Matrizes.executar(in);
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }

            } while (opcao != 0);
        }
    }
}
