
import java.util.Scanner;

public class Matrizes {

    public static void executar(InputHelper in){

        int linhas = in.nextPositiveInt("Quantidade de linhas: ");

        int colunas = in.nextPositiveInt("Quantidade de colunas: ");

        int[][] matriz = new int[linhas][colunas];

        int soma = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for(int i=0;i<linhas;i++){

            for(int j=0;j<colunas;j++){

                System.out.print("Valor ["+i+"]["+j+"]: ");
                matriz[i][j] = in.nextInt();

                soma += matriz[i][j];

                if(matriz[i][j] > maior){
                    maior = matriz[i][j];
                }

                if(matriz[i][j] < menor){
                    menor = matriz[i][j];
                }
            }
        }

        double media = (double) soma / (linhas * colunas);

        System.out.println("Soma: " + soma);
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        System.out.println("Media: " + media);
    }
}
