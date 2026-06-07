
import java.util.Random;

public class Probabilidade {

    public static void executar(InputHelper in){

        Random random = new Random();

        int simulacoes = in.nextPositiveInt("Quantas simulacoes deseja realizar? ");

        int aprovados = 0;

        for(int i=0;i<simulacoes;i++){

            int nota = random.nextInt(11);

            if(nota >= 7){
                aprovados++;
            }
        }

        double percentual = (double) aprovados / simulacoes * 100;

        System.out.println("Aprovados: " + aprovados);
        System.out.printf("Probabilidade estimada: %.2f%%\n", percentual);
    }
}
