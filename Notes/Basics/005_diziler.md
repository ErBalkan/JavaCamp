# Diziler (Arrays)

## 🧠 Nedir?
Birden çok aynı türdeki veriyi tek değişken altında toplar. Bellekte ardışık yer kaplar.

```java
int[] sayilar = new int[5]; // 5 elemanlık boş dizi
```

## 📌 Diziyi Tanımlamanın 2 Yolu
1. Boyut belirterek:

```java
int[] sayilar = new int[3];
sayilar[0] = 10;
sayilar[1] = 20;
sayilar[2] = 30;
```

2. Direkt atama yapılarak:

```java
int[] sayilar = {10, 20, 30};
```

## 🔢 Dizilerde Indexleme
- İlk eleman 0’dan başlar.
- Son eleman `dizi.length - 1` indeksindedir.

```java
System.out.println(sayilar[0]); // 10
System.out.println(sayilar.length); // 3
```

## 🔁 Döngü ile Dizi Elemanlarına Erişim

```java
for (int i = 0; i < sayilar.length; i++) {
    System.out.println(sayilar[i]);
}
```

## 📌 Dizi Sınırlamaları

- Boyutu sabittir, sonradan değiştirilemez.
- Daha esnek koleksiyonlar için `ArrayList` kullanılır.

