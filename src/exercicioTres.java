import java.util.Scanner;

public class exercicioTres {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um nome: ");
        String nome = sc.nextLine().trim();


        char[] vetor = nome.toCharArray();


        for (int i = 0; i < vetor.length / 2; i++) {
            char aux = vetor[i];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = aux;
        }


        String nomeInvertido = new String(vetor);

        System.out.println("Nome invertido: " + nomeInvertido);

        sc.close();
    }
}