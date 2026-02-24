package numberGuess;

public class OyunAyar {
	/**Config
	 * oyun kurallrı:
	 * alt ve üst sınırlar
	 * toplam deneme hakkı toplam süre
	 */
	
	private final int min;
	private final int max;
	private final int maxDeneme;
	private final int sureLimiti;
	
	
	// CONSTRUCTOR
	public OyunAyar(int min, int max, int maxDeneme, int sureLimiti) {
		// HATALARI ERKEN YAKALA
		if(min > max) throw new IllegalArgumentException("min < max olmalı!");
		if(min < 1) throw new IllegalArgumentException("min en az 1 olmalı!");
		if(maxDeneme <= 0) throw new IllegalArgumentException("maximum deneme > 0 olmalı!");
		if(sureLimiti < 0) throw new IllegalArgumentException("süre limiti negatif olamaz!");
		//----------------------------------------------------------------------------------
		
		this.min = min;
		this.max = max;
		this.maxDeneme = maxDeneme;
		this.sureLimiti = sureLimiti;
	}


	// GET & SET METOTLARI
	public int getMin() {return min;}

	public int getMax() {return max;}

	public int getMaxDeneme() {return maxDeneme;}

	public int getSureLimiti() {return sureLimiti;}
	
	// SÜRE SINIR METOTU
	public boolean sureSinirliMi() {return sureLimiti > 0;}
	
	
	public String message() {
		String sure = sureSinirliMi() ? (sureLimiti + "sn") : "Kronometre Kapalı"; //ternary operatör
		
		return "Aralık: (" + min + " - " + max +
			   ") | Maximum Deneme: " + maxDeneme + 
			   " | Süre: " + sure;
	}
	
}
