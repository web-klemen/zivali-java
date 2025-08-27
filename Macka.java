public class Macka extends Zival {
    private int ujetihMisi = 0;

    public Macka(String ime, int starost, double tezaKg) {
        super(ime, starost, tezaKg);
    }

   
    public int loviMiske(int minute) {
        if (minute <= 0) throw new IllegalArgumentException("Minute lova morajo biti > 0.");
        int poskusi = minute / 20;
        if (poskusi == 0) throw new IllegalArgumentException("Za lov je potrebnih vsaj 20 minut.");

        int dE = 6 * poskusi;
        int dL = 5 * poskusi;
        if (energija - dE < 0) throw new IllegalStateException("Premalo energije za " + poskusi + " poskusov lova.");
        if (lakota + dL > 100) throw new IllegalStateException("Preveč lačna za " + poskusi + " poskusov lova (lakota > 100).");

      
        energija -= dE;
        lakota   += dL;
        int ulov = poskusi;
        ujetihMisi += ulov;
        tezaKg = Math.max(0.5, tezaKg - ulov * 0.02);
        return ulov;
    }

    public int getUjetihMisi() { return ujetihMisi; }

    @Override
    public String toString() {
        return super.stanje() + String.format(", ujetih miši=%d", ujetihMisi);
    }
}