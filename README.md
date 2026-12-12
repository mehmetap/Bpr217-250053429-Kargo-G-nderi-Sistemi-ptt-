# Kargo Gönderi Sistemi (PTT)

Alanya Üniversitesi · Bilgisayar Programcılığı · BPR217 Nesne Yönelimli Programlama · Ödev 2

**MehmetCan Sütsatan · 250053429**

Bu Java konsol uygulaması dört kargo türü için ücret ve teslim süresi hesaplar. Sekiz örnek gönderinin etiketini yazdırır ve toplam ciro, en yüksek ücret, ortalama teslim süresi, aynı gün teslimat sayısı ve örnek indirim tutarını gösterir.

## Çalıştırma

JDK 11 veya üzeri gerekir. Depoyu klonladıktan sonra aşağıdaki komutları proje kökünden çalıştırın. Bu örnek Bash içindir.

```sh
git clone https://github.com/mehmetap/Bpr217-250053429-Kargo-G-nderi-Sistemi-ptt-.git
cd Bpr217-250053429-Kargo-G-nderi-Sistemi-ptt-
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

PowerShell kullanıyorsanız derleme satırını şu komutla değiştirin.

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Filter '*.java' -File).FullName
```

`out` klasörü zaten varsa `mkdir out` adımını atlayabilirsiniz.

## Gönderi türleri

| Tür | Ücret (TL) | Teslim (gün) |
| --- | --- | --- |
| Standart | 40 + 8 × ağırlık (kg) | 3 |
| Ekspres | 70 + 12 × ağırlık (kg) + aynı gün için 50 | Aynı gün 0, ertesi gün 1 |
| Soğuk zincir | 90 + 15 × ağırlık (kg) | 2 |
| Uluslararası | 150 + 25 × ağırlık (kg) + gümrük bedeli | 7 |

## Kod yapısı

- `Gonderi.java` ortak alanları kapsüller, gönderi verilerini doğrular ve etiket yazdırır. `ucretHesapla(double)` metodu %0–50 aralığında indirim uygular.
- `StandartGonderi.java`, `EkspresGonderi.java`, `SogukZincirGonderi.java` ve `UluslararasıGonderi.java` sınıfları `Gonderi` sınıfından türetilir. Her sınıf ücret ve teslim süresi metotlarını kendi kurallarına göre uygular.
- `Main.java` farklı türleri tek bir `Gonderi[]` dizisinde işler ve sonuçları konsola yazar.

## Örnek konsol çıktısı

```text
BPR217 Ödev 2 | MehmetCan Sütsatan | 250053429
...
Toplam ciro: 1013.5 TL
En Pahali: 230.0 TL
Ortalama: 3.125
Aynı gün teslim edilecek ekspres gönderi sayısı: 1
İlk gönderinin %15 indirimli ücreti: 47.6 TL
```

`Ortalama` satırı, gönderilerin ortalama teslim süresini gün cinsinden gösterir.
