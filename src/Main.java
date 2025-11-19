import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Unesite broj iz skupa prirodnih brojeva:");
        int broj = unosBroja();
        if (!Double.isInfinite(faktorijel(broj))) {
            System.out.println("Faktorijel broja " + broj + " iznosi " + String.format("%.0f", faktorijel(broj)));
        } else {
            System.out.println("Neuspjesno racunanje! Faktorijel je prevelik.");
        }
    }

    private static double faktorijel(int broj) {
        double faktorijel = 1;
        if (broj == 0) {
            return faktorijel;
        }
        while (broj > 0) {
            faktorijel *= broj--;
        }
        return faktorijel;
    }

    private static int unosBroja() {
        Scanner scanner = new Scanner(System.in);
        int broj = 0;
        boolean iznimka;
        do {
            try {
                String unos = scanner.nextLine();
                broj = Integer.parseInt(unos);
                if (broj < 0) {
                    throw new Exception("Neispravan unos! Faktorijel nije definiran za negativne brojeve.\r\nUnesite broj iz skupa prirodnih brojeva:");
                }
                iznimka = false;
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos! Ocekivani unos je broj: ");
                iznimka = true;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                iznimka = true;
            }
        } while (iznimka);
        return broj;
    }
}
