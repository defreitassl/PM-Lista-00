package Lista00Revisao.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[3];

        for (int x = 0; x <= 2; x++) {
            System.out.println("Digite um número a ser inserido no vetor: ");
            int n = scanner.nextInt();
            numeros[x] = n;
        };

        int maior = numeros[0], menor = numeros[0];

        for (int i = 0; i < numeros.length; i ++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            };
            if (numeros[i] < menor) {
                menor = numeros[i];
            };
        };

        String estaNoIntervalo = "O número X não está no intervalo Y, Z";
        if (numeros[0] >= numeros[1] && numeros[0] <= numeros[2]) {
            estaNoIntervalo = "O número X está no intervalo Y, Z";
        };

        String eDivisivel;
        if (numeros[1] != 0 && numeros[2] != 0) {
            if (numeros[0] % numeros[1] == 0 && numeros[0] % numeros[2] == 0) {
                eDivisivel = "O número X é divisível por Y e por Z";
            } else if (numeros[0] % numeros[1] == 0) {
                eDivisivel = "O número X é divisível apenas por Y";
            } else if (numeros[0] % numeros[2] == 0) {
                eDivisivel = "O número X é divisível apenas por Z";
            } else {
                eDivisivel = "O número X não é divisível nem por Y e nem por Z";
            }
        } else {
            eDivisivel = "Não é possível fazer divisões por 0";
        };

        System.out.println("O maior número digitado foi " + maior + " e o menor foi " + menor);
        System.out.println(estaNoIntervalo);
        System.out.println(eDivisivel);

        scanner.close();
    }
}