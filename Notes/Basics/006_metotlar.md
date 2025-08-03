# Metotlar (Fonksiyonlar)

## 🧠 Metot Nedir?

`Metot` __=__ Belirli bir işlemi gerçekleştiren, tekrar tekrar çağrılabilen kod bloğudur.

Karmaşık uygulamaları küçük parçalara ayırmanı sağlar.

## 🔧 Metot Yapısı

```java
erişimTipi geriDonusTipi metotAdi(parametreler) {
    // çalışacak kodlar
    return ...;
}
```

## ✅ Örnek: Parametresiz ve Geri Dönüşsüz

```java
public static void selamla() {
    System.out.println("Merhaba, Java!");
}
```

`Kullanımı:`

```java
selamla();
```

## ✅ Parametreli ve Geri Dönüşlü

```java
public static int topla(int a, int b) {
    return a + b;
}
```

`Kullanımı:`

```java
int sonuc = topla(3, 5); // 8
```

## 🧱 Neden Metot Kullanılır?
- Tekrarı önler
- Kod okunabilirliğini artırır
- Test etmeyi kolaylaştırır
- Modüler yapı kurar

## 📌 Geri Dönüş Tipleri

| Tip                                       | Açıklama                           |
| ----------------------------------------- | ---------------------------------- |
| `void`                                    | Geriye değer döndürmez             |
| `int`, `double`, `String`, `boolean`, vb. | Geriye ilgili türde değer döndürür |

## 💡 Overloading (Aşırı Yükleme)
Aynı isimli ama farklı parametreli metotlar tanımlayabilirsin:

```java
public static int topla(int a, int b) {
    return a + b;
}

public static double topla(double a, double b) {
    return a + b;
}
```

## 🧠 Ekstra Bilgi: Anahtar Kelimeler


| Keyword   | Anlamı                                  |
| --------- | --------------------------------------- |
| `return`  | Metottan dışarı değer göndermek         |
| `static`  | Nesne oluşturmadan çağrılabilen metot   |
| `public`  | Her yerden erişilebilirlik              |
| `private` | Sadece tanımlandığı sınıf içinde erişim |


