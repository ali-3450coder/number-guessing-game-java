package numberGuess;

/**
 * ANA SINIF (kullanıcı arayüzü)
 * Kullanıcıdan veri alır
 * Motor'a iletir
 * Motordan gelen sonucu ekrana yazar
 * Tekrar oyna seçeneği sunulur
 */

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		while(true) {
			System.out.println("╔==========================╗");
			System.out.println("╠===   🎮Number Guess	===╣");
			System.out.println("╚==========================╝");

			// 1) ARALIK SEÇİMİ — sadece 1 veya 2
			String secim = okuMenu12(input, "Aralık seçin:\n" + "1 ⫸ 1 ↔ 100\n" + "2 ⫸ 1 ↔ 1000\n");
			int min = 1;
			int max = secim.equals("2") ? 1000 : 100;
			
			// 2) DENEME HAKKI — boşsa varsayılan, doluysa sadece rakam ve >0
			int varsayilanDeneme = (max == 100) ? 7 : 10;
			int maxDeneme = okuPozitifTamSayiVeyaVarsayilan( input, "maximum deneme hakkı giriniz (Enter = " + varsayilanDeneme + "): ", varsayilanDeneme);
			
			
			// 3) SÜRE KISITI — E/H zorunlu, E ise pozitif saniye
			String eh = okuEH(input, "Süre kısıtı olsun mu? (E/H): ");
            int sureSn = 0;
            if (eh.equals("E")) {
                sureSn = okuPozitifTamSayiVeyaVarsayilan(input, "Toplam saniye (Enter = 60): ", 60);
            }
			
            // Oyun kur ve başlat
			System.out.println("\n"
					+ "▓▒░▓▓▒░▓▓▒░▓ HAZIRSAN BAŞLIYORUZ ▓▒░▓▓▒░▓▓▒░▓");
			OyunAyar ayar = new OyunAyar(min,max, maxDeneme, sureSn);
			RandomUret uretici = new RandomUret(min,max);
			Motor motor = new Motor(ayar, uretici);
			System.out.println("\nBaşlıyoruz! " + min + " ile " + max + " arasında bir sayı tuttum.");
            
			// 4) OYUN İÇİ GİRİŞ — sadece rakam ve aralıkta (denemeye sayılmadan kontrol)
			while(!motor.bittiMi()) {
				
				if(ayar.sureSinirliMi()) {
					System.out.println("Kalan deneme: " + motor.getKalanDeneme() + 
									   " Kalan süre	: " + motor.getKalanSure() + "sn");
					if (motor.getKalanSure() <= 0) break;
				}else {
					System.out.println("Kalan deneme: " + motor.getKalanDeneme());
				}
				
				Integer tahmin = okuTahminRakamVeAralikZorunlu(input, min, max);
                if (tahmin == null) continue; // hatalı girişte denemeye sayma

                Deneme d = motor.tahminEt(tahmin);
                switch (d.getSonuc()) {
                    case "DOGRU"       -> System.out.println("✅ Doğru!");
                    case "YUKSEK"      -> System.out.println("Daha DÜŞÜK dene.");
                    case "DUSUK"       -> System.out.println("Daha YÜKSEK dene.");
                    case "ARALIK_DISI" -> System.out.println("Aralık dışı değer! (" + min + "-" + max + ")");
                    case "SURE BITTI"  -> System.out.println("⏳ Süre doldu!");
                    case "BITTI"       -> { /* yoksay */ }
                }
            }

            // Bitiş özet
            System.out.println("\n=== OYUN BİTTİ ===");
            if (motor.kazandiMi()) System.out.println("Tebrikler! Gizli sayı: " + motor.getGizliSayi());
            else                   System.out.println("Maalesef. Gizli sayı: " + motor.getGizliSayi());

            // Geçmiş
            System.out.println("\n— Denemeler —");
            for (Deneme d : motor.getDenemeler()) System.out.println(d.bilgiSatiri());

            // Tekrar?
            String again = okuEH(input, "\nTekrar oyna? (E/H): ");
            if (!again.equals("E")) {
                System.out.println("\nTeşekkürler, görüşürüz!");
                break;
            }
        }
		
		
        input.close();
    }
	// ---------------- Yardımcı metodlar ve hata denetleyicileri ----------------

    // Sadece "1" veya "2"
    private static String okuMenu12(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String in = sc.nextLine().trim();
            if (in.equals("1") || in.equals("2")) return in;
            System.out.println("Lütfen sadece 1 veya 2 giriniz.");
        }
    }

    // Sadece "E" veya "H"
    private static String okuEH(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String in = sc.nextLine().trim().toUpperCase();
            if (in.equals("E") || in.equals("H")) return in;
            System.out.println("Lütfen sadece E veya H giriniz.");
        }
    }

    // Pozitif tam sayı veya boşsa varsayılan
    private static int okuPozitifTamSayiVeyaVarsayilan(Scanner sc, String prompt, int varsayilan) {
        while (true) {
            System.out.print(prompt);
            String in = sc.nextLine().trim();
            if (in.isBlank()) return varsayilan;
            if (in.matches("\\d+")) {
                try {
                    int v = Integer.parseInt(in);
                    if (v > 0) return v;
                } catch (Exception ignored) { }
            }
            System.out.println("Lütfen pozitif bir tam sayı giriniz (veya Enter'a basın).");
        }
    }

    // Tahmin: yalnızca rakam ve aralık içinde (hatalıysa null döner, denemeye sayılmaz)
    private static Integer okuTahminRakamVeAralikZorunlu(Scanner sc, int min, int max) {
        System.out.print("Tahminin: ");
        String in = sc.nextLine().trim();
        if (!in.matches("\\d+")) {
            System.out.println("Lütfen sadece rakamlardan oluşan bir tam sayı girin.");
            return null;
        }
        try {
            int v = Integer.parseInt(in);
            if (v < min || v > max) {
                System.out.println("Aralık dışı değer! (" + min + "-" + max + ")");
                return null;
            }
            return v;
        } catch (Exception e) { System.out.println("Geçersiz giriş."); return null;}
    }
}