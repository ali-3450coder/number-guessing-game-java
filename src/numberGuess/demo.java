package numberGuess;

import java.util.ArrayList;
import java.util.List;

public class demo {

	public static void main(String[] args)  throws InterruptedException{
		
		OyunAyar ayar = new OyunAyar(1, 100, 7, 0);
		System.out.println("oyun ayarları hazır: " + ayar.message());
		
		//**********************************************************
		System.out.println("*******************************************");
		
		RandomUret r = new RandomUret(1,20); // 1-500 dahil random sayı 
		for(int i = 0; i < 20; i++) {
			int hedef = r.uret(); // random üretildi
			System.out.println("random sayı: " + hedef);
			
			// aralık kontrolü
			if(hedef < 1 ||  hedef > 20) {
				System.out.println("HATA!!! aralık dışında üretildi");
				break;
			}
		}
		
		//*************************************************************
		System.out.println("*******************************************");
		
		List<Deneme> gecmis = new ArrayList<>();
		
		gecmis.add(new Deneme(50, "DUSUK", 1));
		gecmis.add(new Deneme(75, "yuksek", 2));
		gecmis.add(new Deneme(65, "doğru", 3));
		
		for(Deneme d: gecmis) System.out.println(d.bilgiSatiri());
		
		
		//*************************************************************
		System.out.println("*******************************************");
		
		GeriSayim sayac = new GeriSayim(5); // 5 saniyelik test
		sayac.baslat();
		
		while(!sayac.bittiMi()) {
			System.out.println("Kalan: " + sayac.kalanSaniye() + "sn");
			Thread.sleep(1000); // program 1 sn'lik aralar ile uyur
			//Thread.sleep bir kesilme hatası verebilir. üst metoda throws ile bildirdim
		}
		System.out.println("süre doldu");
		
		//****************************************************************
		System.out.println("*******************************************");
		
		
		// ayar:1-10 arası, 3 deneme , süre yok
		OyunAyar ayar2 = new OyunAyar(1,10,3, 0);
		RandomUret uretici = new RandomUret(1,10);
		
		Motor oyun = new Motor(ayar2, uretici);
		
		System.out.println("\n\nmotor teste başladı...");
		
		// TEST:1 aralık dışı giriş---------
		System.out.println("Test: aralık Dışı");
		Deneme d1 = oyun.tahminEt(100);
		System.out.println("sonuc: " + d1.getSonuc());
		
		// TEST:2 yanlış tahmin (yüksek)--------------
		System.out.println("\nTEST: Yüksek tahmin");
		Deneme d2 = oyun.tahminEt(10);
		System.out.println("sonuç: " + d2.getSonuc());
		System.out.println("kalan deneme: " + oyun.getKalanDeneme());
		
		
		// TEST:3 yanlış tahmin (düşük)-------------
		System.out.println("\nTest: Düşük tahmiin");
		Deneme d3 = oyun.tahminEt(1);
		System.out.println("sonuç: " + d3.getSonuc());
		System.out.println("kalan deneme: " + oyun.getKalanDeneme());
		
		// TEST:4 oyun bitti mi?
		System.out.println("\nMotor durdu mu?  " + oyun.bittiMi());
		System.out.println("\nTüm denemeler:\n");
		for(Deneme d: oyun.getDenemeler()) System.out.println(d.bilgiSatiri());
		
		
		//****************************************************************
		System.out.println("*******************************************");
		
		
		
		
		
		

	}

}
