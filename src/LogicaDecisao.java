
public class LogicaDecisao {

    public static void executar(InputHelper in){

        System.out.print("Digite a media do aluno: ");
        double media = in.nextDouble();

        System.out.print("Digite a quantidade de faltas: ");
        int faltas = in.nextInt();

        if(media >= 7 && faltas <= 10){
            System.out.println("Aluno APROVADO");
        }else if(media >= 5 && faltas <= 10){
            System.out.println("Aluno em RECUPERACAO");
        }else{
            System.out.println("Aluno REPROVADO");
        }
    }
}
