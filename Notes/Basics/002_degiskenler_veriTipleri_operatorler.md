# Değişkenler, Veri Tipleri ve Operatörler

## 🧠 Değişken Nedir?

__Değişken__ = bellekte bir veri saklamak için isimlendirilmiş kutudur.

```java
int yas = 25;
String isim = "Erhan";
```

## 📌 Java’da Değişken Kuralları

- Harfle, _ veya $ ile başlamalı
- Türkçe karakter kullanma
- CamelCase önerilir: kullaniciAdi, maxSayi
- Anahtar kelimeler (int, if, class...) değişken adı olamaz

## 📦 Java'daki Temel Veri Tipleri

### 🎯 1. İlkel (Primitive) Veri Tipleri

| Veri Tipi | Açıklama         | Örnek                     |
| --------- | ---------------- | ------------------------- |
| `byte`    | 8 bit            | `byte a = 127;`           |
| `short`   | 16 bit           | `short s = 30000;`        |
| `int`     | 32 bit           | `int sayi = 100;`         |
| `long`    | 64 bit           | `long l = 9999999999L;`   |
| `float`   | 32 bit ondalıklı | `float f = 3.14f;`        |
| `double`  | 64 bit ondalıklı | `double d = 5.67;`        |
| `char`    | Tek karakter     | `char c = 'A';`           |
| `boolean` | true/false       | `boolean aktifMi = true;` |


### 🧱 2. Referans Tipleri

| Tip      | Açıklama        | Örnek                      |
| -------- | --------------- | -------------------------- |
| `String` | Karakter dizisi | `String isim = "Erhan";`   |
| `Arrays` | Diziler         | `int[] sayilar = {1,2,3};` |
| `Class`  | Nesneler        | `User user = new User();`  |


## 🔢 Operatörler

### ✅ Aritmetik Operatörler

| Operatör | Açıklama    | Örnek          |
| -------- | ----------- | -------------- |
| `+`      | Toplama     | `3 + 2` → `5`  |
| `-`      | Çıkarma     | `5 - 2` → `3`  |
| `*`      | Çarpma      | `4 * 2` → `8`  |
| `/`      | Bölme       | `10 / 3` → `3` |
| `%`      | Mod (kalan) | `10 % 3` → `1` |

### ✅ Karşılaştırma Operatörleri

| Operatör | Anlamı        | Örnek    |
| -------- | ------------- | -------- |
| `==`     | eşit mi       | `a == b` |
| `!=`     | eşit değil mi | `a != b` |
| `<`      | küçük mü      | `a < b`  |
| `>`      | büyük mü      | `a > b`  |
| `<=`     | küçük eşit mi | `a <= b` |
| `>=`     | büyük eşit mi | `a >= b` |

### ✅ Mantıksal Operatörler

| Operatör | Açıklama | Örnek                     |      |        |   |                |
| -------- | -------- | ------------------------- | ---- | ------ | - | -------------- |
| `&&`     | VE       | `true && false` → `false` |      |        |   |                |
| \`       |          | \`                        | VEYA | \`true |   | false`→`true\` |
| `!`      | DEĞİL    | `!true` → `false`         |      |        |   |                |

### 🔁 Atama ve Artırma Operatörleri

```java
int x = 5;
x += 3; // x = x + 3 → 8
x++;    // x = x + 1 → 9
x--;    // x = x - 1 → 8
```


