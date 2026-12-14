# README

## Main

Programin baslangic sinifidir. `main` metodu tarayici gecmisi ve indirme kuyruğu senaryolarini sirayla calistirir.

Ilk olarak `https://home.example.com` ile `BrowserHistory` nesnesi olusturulur. Ardından farkli adresler ziyaret edilerek her gecis sonrasinda yiginin durumu ekrana yazdirilir.

Sonra gecmis gecisleri icin `back` ve `forward` metodlari kullanilir. Daha sonra yeni bir sayfa ziyaret edilince ileri yigininin temizlendigi gorulur.

Kuyruk kismi icin `DownloadManager` olusturulur. Dosya nesneleri eklenir, indirilecek dosya sifasi sira ile islenir ve her islemden sonra kuyruk durumu yazdirilir.

## LinkedStack

Bu sinif Java'daki bagli liste kullanilarak yigin veri yapisini uygular.

Her dugumde bir veri ve sonraki dugumu gosteren bir referans bulunur. Ustteki dugum `top` degiskeniyle tutulur.

- `push`: Yeni elemani en uste ekler.
- `pop`: En ustteki elemani cikarir.
- `peek`: Cikarmadan en ustteki elemani gosterir.
- `isEmpty`: Yiginda eleman olup olmadigini kontrol eder.
- `size`: Eleman sayisini verir.
- `clear`: Tum elemanlari siler.
- `toString`: Yigin elemanlarini ustten alta dogru ekrana uygun biçimde yazdirir.

Yigin bosken `pop` veya `peek` kullanilirsa `NoSuchElementException` hatasi olusur.

## BrowserHistory

Tarayici gecmisini yonetir.

Sinifta iki yigin kullanilir:

- `backStack`: Onceki adresleri tutar.
- `forwardStack`: Geri gidildikten sonra ileri gidilebilecek adresleri tutar.

Constructor, baslangic adresini kontrol eder ve adresin `https://` ile baslamasini saglar. Adres gecersizse `IllegalArgumentException` olusur.

`visit` metodu yeni adresi ziyaret eder. Guncel adresi `backStack` yiginina ekler, yeni adresi guncel adres yapar ve ileri yiginini temizler.

`back` metodu geri gidebildiginde guncel adresi ileri yiginina ekler, geri yiginindan adres cikarir ve guncel adres olarak kullanir.

`forward` metodu ileri yiginini kontrol eder. Ileri gidilebiliyorsa guncel adresi geri yiginina ekler ve ileri yiginindan bir adres alir.

`printState` metodu guncel sayfa ile geri ve ileri yiginlarini ekrana yazdirir.

## SimpleQueue

Kuyruk veri yapisinin temel islemlerini tanimlayan generik arayuzdur.

- `enqueue`: Kuyrugun sonuna eleman ekler.
- `dequeue`: Kuyrugun basindaki elemani cikarir.
- `peek`: Kuyrugun basindaki elemani cikarmadan verir.
- `isEmpty`: Kuyrugun bos olup olmadigini kontrol eder.
- `size`: Kuyrukta bulunan eleman sayisini verir.

Bos kuyruktan eleman cikarilirsa `CircularArrayQueue` sinifi `NoSuchElementException` olusturur.

## CircularArrayQueue

`SimpleQueue` arayuzunu uygulayan dairesel dizi kuyrugudur.

Dizi indekslerinde dogrusal sonu oldugu icin mod alma islemi kullanilir:

```java
tail = (tail + 1) % elements.length;
head = (head + 1) % elements.length;
```

Bu sayede kuyruk dolunca veya elemanlar cikarinca dizinin basina geri donulebilir.

Dizide eleman olmadiginda `head` ve `tail` sifira ayarlanir. Kuyruk doldugunda `resize` metodu yeni diziyi olusturur ve eski elemanlari mevcut siralarini koruyarak yeni diziye tasir.

Yeni dizinin kapasitesi eski kapasitenin iki katidir.

`toString` metodu kuyruktaki elemanlari bastan sona dogru tek sirada yazdirir.

## Download

Indirilecek dosyanin bilgilerini tutar.

Dosya adi bos veya `null` ise `IllegalArgumentException` olusur.

Dosya boyutu sifir veya negatif olamaz. Gecerli dosyalar `fileName` ve `sizeMb` alanlarini saklar.

`toString` metodu dosya adini ve boyutunu ornegin `Alpha.pdf (12 MB)` biçiminde verir.

## DownloadManager

Bekleyen indirmeleri kuyruk yardimi ile yonetir.

- `add`: Yeni indirmeyi kuyruga ekler ve toplam bekleyen MB miktarina dosya boyutunu ekler.
- `processNext`: Kuyrugun basindaki dosyayi cikarir, dosya boyutunu toplamdan dusur ve indirme bilgisini yazdirir.
- `getPendingMb`: Henuz indirilmeyen toplam boyutu verir.
- `printState`: Kuyruktaki dosyalarin listesini, eleman sayisini, kapasiteyi ve bekleyen MB miktarini yazdirir.

Kuyruk bosken `processNext` cagirilirsa "Bekleyen indirme yok." mesajini yazdirir.
