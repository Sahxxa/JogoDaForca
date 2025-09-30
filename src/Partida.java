public class Partida {

    private final String palavraSecreta;
    private final char[] letrasDaPalavra;
    private final char[] mascara;
    private final int maxErros;

    private final char[] letrasUsadas;
    private int contadorLetrasUsadas;
    private int erros;

    public Partida(String palavraSecreta, int maxErros) {
        this.palavraSecreta = palavraSecreta;
        this.letrasDaPalavra = palavraSecreta.toCharArray();
        this.maxErros = maxErros;
        this.mascara = new char[palavraSecreta.length()];
        this.letrasUsadas = new char[26]; // Alfabeto
        this.contadorLetrasUsadas = 0;
        this.erros = 0;

        for (int i = 0; i < this.mascara.length; i++) {
            this.mascara[i] = '_';
        }
    }

    public boolean fazerPalpite(char palpite) {
        adicionarLetraUsada(palpite);
        boolean acertou = false;
        for (int i = 0; i < letrasDaPalavra.length; i++) {
            if (letrasDaPalavra[i] == palpite) {
                mascara[i] = palpite;
                acertou = true;
            }
        }
        if (!acertou) {
            erros++;
        }
        return acertou;
    }

    public boolean isPalpiteRepetido(char palpite) {
        for (int i = 0; i < contadorLetrasUsadas; i++) {
            if (letrasUsadas[i] == palpite) {
                return true;
            }
        }
        return false;
    }

    public boolean isVenceu() {
        for (char c : mascara) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean isPerdeu() {
        return erros >= maxErros;
    }

    private void adicionarLetraUsada(char palpite) {
        if (!isPalpiteRepetido(palpite) && contadorLetrasUsadas < letrasUsadas.length) {
            letrasUsadas[contadorLetrasUsadas] = palpite;
            contadorLetrasUsadas++;
        }
    }

    // getters pra o launcher mostrar o estado
    public char[] getMascara() { return mascara; }
    public char[] getLetrasUsadas() { return letrasUsadas; }
    public int getContadorLetrasUsadas() { return contadorLetrasUsadas; }
    public int getErros() { return erros; }
    public int getMaxErros() { return maxErros; }
    public String getPalavraSecreta() { return palavraSecreta; }
}