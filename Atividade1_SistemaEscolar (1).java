import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double notas[] = new double[8];

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais
        double bimestres[] = new double[4];
        for (int i = 0; i < 4; i++) {
            bimestres[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Médias semestrais
        double semestre1 = (bimestres[0] + bimestres[1]) / 2;
        double semestre2 = (bimestres[2] + bimestres[3]) / 2;

        // Média final
        double mediaFinal = (semestre1 + semestre2) / 2;

        // Saída formatada
        System.out.println("\n===== RESULTADOS =====");
        System.out.println("1º Bimestre: " + bimestres[0]);
        System.out.println("2º Bimestre: " + bimestres[1]);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + bimestres[2]);
        System.out.println("4º Bimestre: " + bimestres[3]);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}