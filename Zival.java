public class Zival {
   
    protected final String ime;
    protected int starost;      
    protected double tezaKg;    
    protected int energija;     
    protected int lakota;      

    public Zival(String ime, int starost, double tezaKg) {
        this.ime = (ime == null || ime.isBlank()) ? "Neznano" : ime.trim();
        if (starost < 0) throw new IllegalArgumentException("Starost ne sme biti negativna.");
        if (tezaKg < 0.5) throw new IllegalArgumentException("Teža mora biti ≥ 0.5 kg.");
        this.starost = starost;
        this.tezaKg = tezaKg;
        this.energija = 60;
        this.lakota   = 40;
    }

   

    
    public void igrajSe(int minute) {
        if (minute <= 0) throw new IllegalArgumentException("Minute igre morajo biti > 0.");
        int dE = 3 * minute, dL = 2 * minute;
        if (energija - dE < 0) throw new IllegalStateException("Premalo energije za igro (" + energija + ").");
        if (lakota + dL > 100) throw new IllegalStateException("Preveč lačna za igro (lakota bi šla čez 100).");
        energija -= dE;
        lakota   += dL;
        tezaKg    = Math.max(0.5, tezaKg - minute * 0.01);
    }

   
    public void spi(double ure) {
        if (ure <= 0) throw new IllegalArgumentException("Ure spanja morajo biti > 0.");
        if (ure > 24) throw new IllegalArgumentException("Nerealno: več kot 24 ur naenkrat.");
        energija = clamp(energija + (int)Math.round(20 * ure));
        lakota   = clamp(lakota   + (int)Math.round( 5 * ure));
    }

   
    public void nahrani(int grami) {
        if (grami <= 0) throw new IllegalArgumentException("Količina hrane mora biti > 0 g.");
        if (grami > 2000) throw new IllegalArgumentException("Preveč hrane naenkrat (> 2000 g).");
        lakota   = clamp(lakota - grami / 10);
        energija = clamp(energija + 5);
        tezaKg  += grami / 1000.0 * 0.3;
    }

   
    public String stanje() {
        return String.format("%s: starost=%d let, teža=%.2f kg, energija=%d, lakota=%d",
                ime, starost, tezaKg, energija, lakota);
    }

    protected static int clamp(int v) { return Math.max(0, Math.min(100, v)); }

    @Override public String toString() { return stanje(); }
}