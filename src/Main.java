import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = en.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = en.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.println("\nNota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + String.format("%.2f", media));

        char conceito;
        if (media >= 9.0 && media <= 10.0) {
            conceito = 'A';
        } else if (media >= 7.5 && media < 9.0) {
            conceito = 'B';
        } else if (media >= 6.0 && media < 7.5) {
            conceito = 'C';
        } else if (media >= 4.0 && media < 6.0) {
            conceito = 'D';
        } else if (media >= 0 && media < 4.0) {
            conceito = 'E';
        } else {
            System.out.println("Notas inválidas.");
            return;
        }

        System.out.println("Conceito: " + conceito);

        if (conceito == 'A' || conceito == 'B' || conceito == 'C') {
            System.out.println("APROVADO");
        } else {
            System.out.println("REPROVADO");
        }
    }
}
