package Lista00Revisao.src;

import java.util.Scanner;

public class Main {

    public static void main(String args[]) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o tamanho do vetor 1: ");
        int m = scanner.nextInt();

        System.out.println("Insira o tamanho do vetor 2: ");
        int n = scanner.nextInt();

        int[] vetor1 = new int[m];
        int[] vetor2 = new int[n];

        for (int x = 0; x < vetor1.length; x++) {
            System.out.println("Insira o próximo elemento a ser adicionado no vetor 1");
            int j = scanner.nextInt();
            vetor1[x] = j;
        };

        for (int x = 0; x < vetor2.length; x++) {
            System.out.println("Insira o próximo elemento a ser adicionado no vetor 2");
            int j = scanner.nextInt();
            vetor2[x] = j;
        };

        int[] vetorUniao = new int[n+m];
        for (int x = 0; x < vetor1.length; x++) {
            vetorUniao[x] = x;
        };

        for (int x = 0; x < vetor2.length; x++) {
            
            boolean jaExiste = false;
            for (int j = 0; j < vetorUniao.length; j++) {
                if (vetor2[x] == vetorUniao[j]) {
                    jaExiste = true;
                };
            };

            if (!jaExiste) {
                vetorUniao[x] = vetor2[x];
            };
        }

        System.out.println("aaaa");
        for (int x = 0; x < vetorUniao.length; x++) {
            System.out.println(vetorUniao[x]);
        };
    };
};