# Kuyruk ve Yigin Uygulamasi

Bu proje Java ile tarayici gecmisini bagli bir yigin, indirme kuyruğunu ise dinamik kapasiteli dairesel dizi ile uygular.

## Siniflar

- `LinkedStack<T>`: `push`, `pop`, `peek`, `isEmpty`, `size` ve `clear` islemlerini sunan bagli yigin.
- `BrowserHistory`: Gecerli `https://` adresleriyle ileri/geri gezinti yapar.
- `SimpleQueue<T>`: Kuyruk islemlerini tanimlayan arayuz.
- `CircularArrayQueue<T>`: Dairesel diziyi kullanarak eleman ekleme ve cikarma yapar; dizi doldugunda kapasiteyi iki katina cikarir.
- `Download`: Dosya adi ve boyutunu tutar.
- `DownloadManager`: Bekleyen indirmeleri kuyrukta saklar ve sira ile isler.
- `Main`: Tarayici gecmisi ve indirme yonetimi senaryosunu calistirir.

## Calistirma

IntelliJ IDEA'da `src/Main.java` dosyasini acip `Run` secenegini calistirin.

Komut satirindan calistirmak icin:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Beklenen Konsol Ciktisi

Kucuk bir ornek ciktisi:

```text
Current page: https://home.example.com | backStack: [] | forwardStack: []
Current page: https://search.example.com | backStack: [https://home.example.com] | forwardStack: []
Current page: https://news.example.com | backStack: [https://search.example.com, https://home.example.com] | forwardStack: []
```

Indirme kuyrugunun ornek durumu:

```text
Kuyruk: [Alpha.pdf (12 MB), Beta.png (8 MB)] | size: 2 | capacity: 4 | pendingMb: 20
Alpha.pdf indirildi (12 MB).
Bekleyen indirme yok.
```

## Ornek Hata Ciktisi

`h ttp://invalid.example.com` adresi `https://` ile baslamadigi icin program yakalanan bir `IllegalArgumentException` olusturur:

```text
URL must not be null and must start with https://
```

Bos kuyruktan indirme calisilmaya calisilirsa:

```text
Bekleyen indirme yok.
```
