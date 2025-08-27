public class Pes extends Zival {
    private final String pasma;
    private int prinesenihZog = 0;

    public Pes(String ime, int starost, double tezaKg, String pasma) {
        super(ime, starost, tezaKg);
        this.pasma = (pasma == null || pasma.isBlank()) ? "Neznana pasma" : pasma.trim();
    }


    public int prinesiZogo(int ponovitev) {
        if (ponovitev <= 0) throw new IllegalArgumentException("Ponovitev prinašanja mora biti > 0.");
        int dE = 4 * ponovitev;   
        int dL = 3 * ponovitev;   
        if (energija - dE < 0) throw new IllegalStateException("Premalo energije za " + ponovitev + " ponovitev.");
        if (lakota + dL > 100) throw new IllegalStateException("Preveč lačna za " + ponovitev + " ponovitev (lakota > 100).");

        
        energija -= dE;
        lakota   += dL;
        tezaKg    = Math.max(0.5, tezaKg - 0.01 * ponovitev);
        prinesenihZog += ponovitev;
        return ponovitev;
    }

    public int getPrinesenihZog() { return prinesenihZog; }

    @Override
    public String toString() {
        return super.stanje() + String.format(", pasma=%s, žoge=%d", pasma, prinesenihZog);
    }
}