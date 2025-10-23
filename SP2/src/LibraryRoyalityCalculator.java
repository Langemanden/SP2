import java.text.NumberFormat;
import java.util.Locale;

public class LibraryRoyalityCalculator {
    public static void main(String[] args) {

        // Opret forfatter
        Author olga = new Author("Olga Ravn");

        // Opret en printet bog
        PrintedBook celestinePrint = new PrintedBook("Celestine", "SKØN", 166, 140);

        // Opret en lydbog (3 timer og 12 minutter = 192 min)
        AudioBook celestineAudio = new AudioBook("Celestine (lyd)", "SKØN", 192, 140);

        // Tilføj titler til forfatteren
        olga.addTitle(celestinePrint);
        olga.addTitle(celestineAudio);

        // Beregn samlet beløb
        double payout = olga.calculateTotalPay();

        // Formater og skriv resultatet ud
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);

        System.out.println(olga.getName() + ": " + nf.format(payout) + "kr");
    }
}
