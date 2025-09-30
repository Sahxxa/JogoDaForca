import java.util.Random;

public class Dicionario {
// tematico do twiceteen <3
    private static final String[] PALAVRAS = {
            "SEUNGKWAN", "MINGHAO", "SCOUPS", "MINGYU", "JEONGHAN",
            "WONWOO", "DINO", "VERNON", "JOSHUA", "DOKYEOM",
            "JUN", "WOOZI", "HOSHI",
            "NAYEON","JEONGYEON", "SANA", "MOMO", "JIHYO", "MINA", "DAHYUN", "CHAEYOUNG", "TZUYU"
    };

    private static final Random random = new Random();

    public static String sortearPalavra() {
        int indiceSorteado = random.nextInt(PALAVRAS.length);
        return PALAVRAS[indiceSorteado].toUpperCase();
    }
}