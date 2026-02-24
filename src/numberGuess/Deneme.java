package numberGuess;

/**DENEMELER:
 * HER OYUNCU TAHMİNİ İÇİN AYRI NESNE OLUŞTURULUR
 * Her tahmin kayıt altına alınır
 * Sonuçları saklar	
 * Zaman bilgisi
 * List<Deneme> ile geçmiş tutulur
 * OYUN İSTATİSTİKLERİ İNCLENEBİLİR 
 */

public class Deneme {
	
	private final int tahminDegeri; // oyuncunun giridği
	private final String sonuc;     // Too High(tahmin > hedef) veya Too Low(hedef > tahmin)
	private final int denemeNo;
	private final long zamanMs;
	
	// CONSTRUCTOR
	public Deneme(int tahminDegeri, String sonuc, int denemeNo) {
		this.tahminDegeri = tahminDegeri;
		this.sonuc = sonuc;
		this.denemeNo = denemeNo;
		this.zamanMs = System.currentTimeMillis();
	}

	// GETTER METOTLARI
	public int getTahminDegeri() {
		return tahminDegeri;
	}

	public String getSonuc() {
		return sonuc;
	}

	public int getDenemeNo() {
		return denemeNo;
	}

	public long getZamanMs() {
		return zamanMs;
	}
	
	// özet rapor
	public String bilgiSatiri() {
		return denemeNo + ". Deneme -> "
				+ tahminDegeri + " (" + sonuc + ")";
	}
	
	
	
}
