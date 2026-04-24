import java.util.Scanner;

public class vetorDois {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o tamanho do vetor que gostaria de usar:");
        int tamanhoVetor = sc.nextInt();
        int[] vetorDois = new int[tamanhoVetor];

        System.out.println("Digite os " + tamanhoVetor + " números do vetor:");
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.print("Posição " + i + ": ");
            vetorDois[i] = sc.nextInt();
        }


        for (int i=0; i < tamanhoVetor; i++) {
            if (vetorDois [i] % 2 == 0) {
                vetorDois[i] = vetorDois[i] * 2;
            }
            else {
                vetorDois[i] = vetorDois[i] * vetorDois[i];
            }
        }
        System.out.println("\nVetor após as modificações:");
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Posição " + i + ": " + vetorDois[i]);
        }

        sc.close();

    }
}
