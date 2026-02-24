package numberGuess;

/**
 * Geri sayım:
 * - süre kotrollü oyunlarda kalan süre hesaplanır
 * - oyun akışını bomadan sadece zaman bilgisi yönetilir
 */

public class GeriSayim {
	
	private final int toplamSaniye; // oyun süresi (0=> süre kapalı)
	private long baslangicZamani;
	
	//CONSTRUCTOR
	public GeriSayim(int toplamSaniye) {

		if(toplamSaniye < 0) throw new IllegalArgumentException("süre negatif olamaz!!!");
		
		this.toplamSaniye = toplamSaniye;		
	}
	
	// Süre başlatılır
	public void baslat() {baslangicZamani = System.currentTimeMillis();}
	
	
	// Kalan süre ( süre yoksa sonsuz kabulu)
	public int kalanSaniye() {
		
		if(toplamSaniye == 0 || baslangicZamani == 0) {
			return Integer.MAX_VALUE; // süresiz oyun için max tam sayı
		}
		
		long gecenSn = (System.currentTimeMillis() - baslangicZamani) / 1000; // milisaniye /1000=saniye
		long kalan = toplamSaniye - gecenSn;
		
		return (int) Math.max(0, kalan);
	}
	
	// Süre bitti mi?
	public boolean bittiMi() {
		return kalanSaniye() <= 0;
	}
	
	
	
	
	
}
