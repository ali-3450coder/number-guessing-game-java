# numberGuess

Konsol tabanlı bir sayı tahmin oyunu. Uygulama, kullanıcıya farklı zorluk aralıkları sunar, deneme hakkı ve isteğe bağlı süre limiti ile oyunu yönetir, her tahmini geçmişe kaydeder ve oyun sonunda özet rapor verir.

## Proje Özeti
- Oyuncu 1-100 veya 1-1000 aralığını seçebilir.
- Deneme hakkı kullanıcı tarafından belirlenebilir (boş bırakılırsa varsayılan değer kullanılır).
- İsteğe bağlı geri sayım (süre limiti) açılabilir.
- Her tahmin için sonuç üretilir: doğru, düşük, yüksek, aralık dışı.
- Oyun sonunda deneme geçmişi ve gizli sayı bilgisi gösterilir.

## Teknik Yapı
- `Main`: kullanıcı etkileşimi, doğrulama, oyun döngüsü ve çıktı yönetimi.
- `Motor`: oyun kuralları ve tahmin değerlendirme mantığı.
- `OyunAyar`: aralık, deneme sayısı ve süre gibi konfigürasyonlar.
- `RandomUret`: hedef sayının güvenli aralıkta üretilmesi.
- `Deneme`: tek tahmin kaydı (değer, sonuç, sıra/zaman bilgisi).
- `GeriSayim`: süreli modda kalan zamanın takibi.

## Gereksinimler
- Java JDK 17+ (genellikle 11+ sürümlerde de çalışır)

## Derleme
Proje klasöründe:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out src/numberGuess/*.java
```

## Çalıştırma
```powershell
java -cp out numberGuess.Main
```

## Test Amaçlı Ek Giriş Noktası
Geliştirme sırasında modülleri hızlı doğrulamak için:

```powershell
java -cp out numberGuess.demo
```

## Klasör Yapısı
- `src/numberGuess`: kaynak kodlar
- `out`: derleme çıktısı (git tarafından izlenmez)

## Notlar
- Kullanıcı girdileri hatalara karşı doğrulanır.
- Aralık dışı/hatalı girişlerde oyun akışı korunur.
- Proje eğitim amaçlıdır; OOP prensipleri ve temel oyun döngüsü yaklaşımını gösterir.
