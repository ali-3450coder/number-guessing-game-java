package numberGuess;
import java.util.Random;

public class RandomUret {
	/**
	 * random sayı üretici
	 * verilen aralıkta random sayı üretilir
	 */
	
	private final int min;
	private final int max;
	private final Random ran;
	
	// CONSTRUCTOR
	public RandomUret(int min, int max) {
		this.min = min;
		this.max = max;
		this.ran = new Random(); // random sayı üret
	}
	
	// METOTLAR
	public int uret() {
		return ran.nextInt(max - min + 1) + min; 
	}
	
	
}
