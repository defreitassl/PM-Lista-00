package Lista00Revisao.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite o número para calcular o fatorial: ");
        int n = scanner.nextInt();

        int accum = n;


        if (n == 1 || n == 0) {
            accum = 1;
            
        } else if (n < 0) {
            System.out.println("O fatorial não pode ser calculado para números negativos");
            accum = 0;

        } else {
            for (int x = n-1; x >= 1; x--) {
                accum = accum * x;
            };
        }

        System.out.println("O fatorial de " + n + " é " + accum);
        scanner.close();
    };
}