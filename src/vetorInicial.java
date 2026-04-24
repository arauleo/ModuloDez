import java.util.Scanner;

                        //  Exercício 1

public class vetorInicial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o tamanho do vetor que gostaria de usar:");
        int tamanhoVetor = sc.nextInt();
        int[] vetorUm = new int[tamanhoVetor];

        for (int i=0; i < tamanhoVetor; i++) {
            System.out.println("Digite o valor da posicao " + i + " do vetor.");
            vetorUm[i] = sc.nextInt();
        }

        System.out.println("Veja os valores do vetor:");
        exibeVetor(vetorUm);
        ordenarCrescNum(vetorUm);
        System.out.println("Veja agora ordenados de forma crescente:");
        exibeVetor(vetorUm);

        ordenarDecrescNum(vetorUm);
        System.out.println("Veja agora ordenados de forma decrescente:");
        exibeVetor(vetorUm);

        System.out.println("\nDigite um nome que queira saber quantas vogais existem nele:");
        sc.nextLine();                // pra limpar o buffer porque nao tava pegando o nome
        String nome = sc.nextLine().trim();
        String nomeMinusculo = nome.toLowerCase();
        int vogais = 0;

        for (char letra : nomeMinusculo.toCharArray()) {
            if ("aeiouáéíóúãõâêîôûàèìòùäëïöü".indexOf(letra) != -1) {
                vogais++;
            }
        }

        System.out.println("O nome \"" + nome + "\" possui " + vogais + " vogais.");
        sc.close();
    }


    public static void exibeVetor(int[] vetorUm){
        for(int i=0; i < vetorUm.length; i++){
            System.out.println(vetorUm[i]);
        }
    }

    public static void ordenarCrescNum(int[] vetorUm){
        for (int i=0; i<vetorUm.length; i++){
            for (int j = i ; j <vetorUm.length; j++){
                if (vetorUm[j] < vetorUm[i]){
                    int aux = vetorUm[i];
                    vetorUm[i] = vetorUm[j];
                    vetorUm[j] = aux;
                }
            }
        }

    }
    public static void ordenarDecrescNum(int[] vetorUm){
        for (int i=0; i<vetorUm.length; i++){
            for (int j = i ; j <vetorUm.length; j++){
                if (vetorUm[j] > vetorUm[i]){
                    int aux = vetorUm[i];
                    vetorUm[i] = vetorUm[j];
                    vetorUm[j] = aux;
                }
            }
        }

    }
}
