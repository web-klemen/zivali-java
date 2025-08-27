import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        List<Zival> zivali = new ArrayList<>();

        System.out.println("=== Vnos živali (Enter na imenu konča) ===");
        while (true) {
            String ime = prompt("Ime (Enter za konec): ").trim();
            if (ime.isEmpty()) break; 

            String tip = promptEnum("Tip [pes/macka]: ", new String[]{"pes", "macka"});
            int starost = readInt("Starost (leta): ", 0, 50);
            double teza = readDouble("Teža (kg): ", 0.5, 200.0);

            try {
                if (tip.equalsIgnoreCase("pes")) {
                    String pasma = promptNonEmpty("Pasma: ");
                    zivali.add(new Pes(ime, starost, teza, pasma));
                } else { 
                    zivali.add(new Macka(ime, starost, teza));
                }
                System.out.println("  ✓ Dodano. Skupaj v seznamu: " + zivali.size());
            } catch (IllegalArgumentException ex) {
                System.out.println("  ✗ Napaka pri ustvarjanju: " + ex.getMessage());
                System.out.println("    (Vnos preskočen – poskusi znova.)");
            }
            System.out.println();
        }

        
        System.out.println("\n=== Seznam vnesenih živali ===");
        if (zivali.isEmpty()) {
            System.out.println("(prazno)");
        } else {
            for (int i = 0; i < zivali.size(); i++) {
                Zival z = zivali.get(i);
                System.out.print((i + 1) + ") " + z);
                if (z instanceof Pes p) {
                    System.out.print("  [žoge=" + p.getPrinesenihZog() + "]");
                } else if (z instanceof Macka m) {
                    System.out.print("  [miši=" + m.getUjetihMisi() + "]");
                }
                System.out.println();
            }
        }
        System.out.println("=== Konec ===");
    }

    
    private static String prompt(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
    private static String promptNonEmpty(String msg) {
        while (true) {
            String s = prompt(msg).trim();
            if (!s.isBlank()) return s;
            System.out.println("  Vnos ne sme biti prazen.");
        }
    }
    private static String promptEnum(String msg, String[] allowed) {
        while (true) {
            String s = prompt(msg).trim().toLowerCase();
            for (String a : allowed) if (s.equals(a)) return s;
            System.out.println("  Dovoljene vrednosti: " + String.join("/", allowed));
        }
    }
    private static int readInt(String msg, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(prompt(msg).trim());
                if (v < min || v > max)
                    System.out.printf("  Vnesi celo število v intervalu [%d, %d].%n", min, max);
                else return v;
            } catch (NumberFormatException e) {
                System.out.println("  Vnesi celo število.");
            }
        }
    }
    private static double readDouble(String msg, double min, double max) {
        while (true) {
            try {
                String s = prompt(msg).trim().replace(',', '.');
                double v = Double.parseDouble(s);
                if (v < min || v > max)
                    System.out.printf("  Vnesi število v intervalu [%.2f, %.2f].%n", min, max);
                else return v;
            } catch (NumberFormatException e) {
                System.out.println("  Vnesi številsko vrednost.");
            }
        }
    }
}