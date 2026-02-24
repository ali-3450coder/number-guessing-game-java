package numberGuess;

import java.util.ArrayList;
import java.util.List;

/** SAYI TAHMİN OYUN MOTORU */
public class Motor {

    private final OyunAyar ayar;
    private final int gizliSayi;
    private int kalanDeneme;
    private final List<Deneme> denemeler;
    private final GeriSayim gerisayim;

    private boolean bitti;
    private boolean kazandi;

    public int getKalanDeneme() {
        return kalanDeneme;
    }

    public Motor(OyunAyar ayar, RandomUret uretici) {
        this.ayar = ayar;
        this.gizliSayi = uretici.uret();
        this.kalanDeneme = ayar.getMaxDeneme();
        this.denemeler = new ArrayList<>();
        this.bitti = false;
        this.kazandi = false;

        if (ayar.sureSinirliMi()) {
            this.gerisayim = new GeriSayim(ayar.getSureLimiti());
            this.gerisayim.baslat();
        } else {
            this.gerisayim = null;
        }
    }

    public Deneme tahminEt(int tahmin) {

        if (bitti) return yeniDeneme(tahmin, "BITTI");

        if (gerisayim != null && gerisayim.bittiMi()) {
            bitti = true;
            kazandi = false;
            return yeniDeneme(tahmin, "SURE_BITTI");
        }

        if (tahmin < ayar.getMin() || tahmin > ayar.getMax()) {
            return yeniDeneme(tahmin, "ARALIK_DISI");
        }

        String sonuc;
        if (tahmin == gizliSayi) {
            sonuc = "DOGRU";
            kazandi = true;
            bitti = true;
        } else if (tahmin > gizliSayi) {
            kalanDeneme--;
            sonuc = "YUKSEK";
        } else {
            kalanDeneme--;
            sonuc = "DUSUK";
        }

        if (!bitti && kalanDeneme <= 0) {
            bitti = true;
            kazandi = false;
        }

        return yeniDeneme(tahmin, sonuc);
    }

    private Deneme yeniDeneme(int tahmin, String sonuc) {
        Deneme denek = new Deneme(tahmin, sonuc, denemeler.size() + 1);
        denemeler.add(denek);
        return denek;
    }

    public boolean bittiMi() { return bitti; }
    public boolean kazandiMi() { return kazandi; }
    public int getGizliSayi() { return gizliSayi; }
    public List<Deneme> getDenemeler() { return denemeler; }

    public int getKalanSure() {
        if (gerisayim == null) return Integer.MAX_VALUE;
        return gerisayim.kalanSaniye();
    }
}
