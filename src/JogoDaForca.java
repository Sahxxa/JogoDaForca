import java.util.Scanner;

public class JogoDaForca {

    private static final int MAX_ERROS = 6;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Partida partida = new Partida(Dicionario.sortearPalavra(), MAX_ERROS);

        int rodadas = 0;

        while (!partida.isVenceu() && !partida.isPerdeu()) {
            rodadas++;
            exibirEstadoDoJogo(partida);

            System.out.print("Palpite: ");
            String entrada = scanner.next();
            char palpite = entrada.toUpperCase().charAt(0);


            if (!Character.isLetter(palpite)) {
                System.out.println("Entrada inválida. Por favor, digite apenas uma letra (A-Z).");
                continue;
            }
            if (partida.isPalpiteRepetido(palpite)) {
                System.out.println("A letra '" + palpite + "'já foi usada.");
                continue;
            }

            if (partida.fazerPalpite(palpite)) {
                System.out.println("Acertou!");
            } else {
                System.out.println("Errou!");
            }
        }


        exibirResultadoFinal(partida, rodadas);
        scanner.close();
    }

    public static void exibirEstadoDoJogo(Partida partida) {
        System.out.println("\n ୧ ‧₊˚ ☆FORCA DO TWICETEEN‧₊˚ ☆  (erros: " + partida.getErros() + "/" + partida.getMaxErros() + ")");
        System.out.print("Palavra: ");
        for (char c : partida.getMascara()) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.print("Usadas : ");
        if (partida.getContadorLetrasUsadas() == 0) {
            System.out.print("—");
        } else {
            for (int i = 0; i < partida.getContadorLetrasUsadas(); i++) {
                System.out.print(partida.getLetrasUsadas()[i] + " ");
            }
        }
        System.out.println();
    }

    public static void exibirResultadoFinal(Partida partida, int rodadas) {
        System.out.println("\n---------------------------------");
        if (partida.isVenceu()) {
            System.out.println("Você venceu! Pode ir escutar Celebrate - Twice!!\n");
        } else {
            System.out.println("FIM DE JOGO — Você perdeu. :(");
        }

        System.out.println("Palavra: " + partida.getPalavraSecreta());
        System.out.println("Rodadas: " + rodadas);
        System.out.println("Erros: " + partida.getErros());

        System.out.print("Usadas: ");
        for (int i = 0; i < partida.getContadorLetrasUsadas(); i++) {
            System.out.print(partida.getLetrasUsadas()[i] + " ");
        }
        System.out.println("\n---------------------------------");
    }
}