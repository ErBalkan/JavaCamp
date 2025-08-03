# Koşul Yapıları: if, else, else if, switch

## 🧠 Nedir?
Koşul yapıları, belirli bir şartın sağlanıp sağlanmadığına göre farklı kodların çalışmasını sağlar. Kodun akışını kontrol ederiz.

## 🧱 if – Temel Yapı

```java
if (kosul) {
    // koşul doğruysa çalışır
}
```

### ✅ Örnek:

```java
int yas = 18;

if (yas >= 18) {
    System.out.println("Reşitsiniz.");
}
```

## 🔀 if - else

```java
if (kosul) {
    // doğruysa
} else {
    // yanlışsa
}
```

### ✅ Örnek:

```java
boolean mezunMu = false;

if (mezunMu) {
    System.out.println("Diplomanız var.");
} else {
    System.out.println("Hâlâ öğrencisiniz.");
}
```

## 🔄 if - else if - else

```java
if (kosul1) {
    // ...
} else if (kosul2) {
    // ...
} else {
    // ...
}
```

### ✅ Örnek:

```java
int not = 75;

if (not >= 90) {
    System.out.println("AA");
} else if (not >= 80) {
    System.out.println("BA");
} else if (not >= 70) {
    System.out.println("BB");
} else {
    System.out.println("Kaldınız.");
}
```

## 🔁 switch – Çoklu Durumlar İçin Temiz Yol

```java
switch (deger) {
    case durum1:
        // kod
        break;
    case durum2:
        // kod
        break;
    default:
        // hiçbiri değilse
}
```

### ✅ Örnek:

```java
int gun = 3;

switch (gun) {
    case 1:
        System.out.println("Pazartesi");
        break;
    case 2:
        System.out.println("Salı");
        break;
    case 3:
        System.out.println("Çarşamba");
        break;
    default:
        System.out.println("Geçersiz gün");
}
```

`⚠️ break yazmazsan, alttaki case'ler de çalışır.`

## 📌 Karşılaştırma Tablosu

| Yapı      | Kullanım                                                    |
| --------- | ----------------------------------------------------------- |
| `if-else` | Mantıksal, aralıklarla çalışan kontroller                   |
| `switch`  | Sabit değer kontrolleri (int, char, enum, String – Java 7+) |

## 🧠 Geliştirici Notları (Best Practices)

1. `==` yerine __string__ karşılaştırmada `equals()` kullan:

```java
if(ad.equals("Erhan")) {...}
```


