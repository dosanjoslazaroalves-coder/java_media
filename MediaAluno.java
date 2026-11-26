import java.util.Locale;
import java.util.Scanner;

public class MediaAluno {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Nome do aluno: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            String nome = entrada.nextLine().trim();
            double soma = 0;

            for (int numero = 1; numero <= 4; numero++) {
                while (true) {
                    System.out.printf("Nota %d (0 a 10): ", numero);
                    if (!entrada.hasNextLine()) {
                        return;
                    }
                    String texto = entrada.nextLine().trim().replace(',', '.');
                    try {
                        double nota = Double.parseDouble(texto);
                        if (nota >= 0 && nota <= 10) {
                            soma += nota;
                            break;
                        }
                    } catch (NumberFormatException erro) {
                        // A mensagem abaixo também vale para entradas que não são números.
                    }
                    System.out.println("Digite uma nota válida entre 0 e 10.");
                }
            }

            double media = soma / 4;
            String situacao;
            if (media >= 7) {
                situacao = "Aprovado";
            } else if (media >= 5) {
                situacao = "Recuperação";
            } else {
                situacao = "Reprovado";
            }

            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "%nAluno: %s%nMédia: %.2f%nSituação: %s%n", nome, media, situacao);
        }
    }
}
