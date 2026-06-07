
import java.util.HashSet;
import java.util.Set;

public class Conjuntos {

    public static void executar(InputHelper in) {

        Set<Integer> conjuntoA = new HashSet<>();
        Set<Integer> conjuntoB = new HashSet<>();

        int qtdA = in.nextPositiveInt("Quantidade de elementos do conjunto A: ");

        for(int i=0;i<qtdA;i++){
            System.out.print("Elemento A " + (i+1) + ": ");
            conjuntoA.add(in.nextInt());
        }

        int qtdB = in.nextPositiveInt("Quantidade de elementos do conjunto B: ");

        for(int i=0;i<qtdB;i++){
            System.out.print("Elemento B " + (i+1) + ": ");
            conjuntoB.add(in.nextInt());
        }

        Set<Integer> uniao = new HashSet<>(conjuntoA);
        uniao.addAll(conjuntoB);

        Set<Integer> intersecao = new HashSet<>(conjuntoA);
        intersecao.retainAll(conjuntoB);

        Set<Integer> diferenca = new HashSet<>(conjuntoA);
        diferenca.removeAll(conjuntoB);

        System.out.println("Uniao: " + uniao);
        System.out.println("Intersecao: " + intersecao);
        System.out.println("Diferenca (A-B): " + diferenca);
    }
}
