
public class Funcoes {

    public static double calcularMedia(double n1, double n2){
        return (n1 + n2) / 2.0;
    }

    public static void executar(InputHelper in){

        System.out.print("Digite a primeira nota: ");
        double n1 = in.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = in.nextDouble();

        double media = calcularMedia(n1,n2);

        System.out.println("Media final: " + media);
    }
}
