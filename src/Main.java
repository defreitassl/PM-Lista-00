package Lista00Revisao.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o número de matrículas a serem coletadas: ");
        int n = scanner.nextInt();

        int[] matriculasPM = new int[n];
        int[] matriculasCalc = new int[n];

        
        for (int x = 0; x < n; x++) {
            System.out.println("Insira o número da matrícula do aluno em Programação Modular: ");
            int numMatricula = scanner.nextInt();
            matriculasPM[x] = numMatricula;
        };

        for (int x = 0; x < n; x++) {
            System.out.println("Insira o número da matrícula do aluno em Cálculo: ");
            int numMatricula = scanner.nextInt();
            matriculasCalc[x] = numMatricula;
        };

        int[] intersecao = new int[n]; 
        int matriculasRepetidas = 0;
        for (int i = 0; i < matriculasPM.length; i++) {
            for (int j = 0; j < matriculasCalc.length; j++) {
                if (matriculasPM[i] == matriculasCalc[j]) {
                    intersecao[matriculasRepetidas] = matriculasCalc[j];
                    matriculasRepetidas += 1;
                };
            };
        };

        System.out.println("O número de alunos matriculados nas duas matérias é: " + matriculasRepetidas);
        System.out.println("As matrículas repetidas são: ");
        for (int x = 0; x < matriculasRepetidas; x++) {
            System.out.println(intersecao[x]);
        };
        
        scanner.close();
    };
};
