# Sınıflar (Classes) ve Nesneler (Objects)

## 🧠 OOP (Nesne Yönelimli Programlama) Nedir?
Gerçek dünyadaki varlıkları (insan, araba, kitap vb.) nesne olarak tanımlarız.
Her nesne, özellikler (fields) ve davranışlar (methods) barındırır.

## 📦 Sınıf (Class) Nedir?
Sınıf, şablondur.
Nesneler bu şablondan üretilir.

```java
public class Araba {
    // Özellikler (fields)
    String marka;
    int hiz;

    // Davranışlar (metotlar)
    public void hizlan() {
        hiz += 10;
        System.out.println("Hız: " + hiz);
    }
}
```

## 🔧 Nesne (Object) Nedir?

Sınıftan üretilen bir varlıktır.

```java
public class Main {
    public static void main(String[] args) {
        Araba benimArabam = new Araba(); // Nesne oluşturuldu
        benimArabam.marka = "BMW";
        benimArabam.hiz = 50;

        benimArabam.hizlan(); // Hız: 60
    }
}
```

## 🎯 Temel Kavramlar

| Kavram | Açıklama                                            |
| ------ | --------------------------------------------------- |
| Class  | Şablon, tasarım                                     |
| Object | Gerçek varlık                                       |
| Field  | Özellik (değişken)                                  |
| Method | Davranış (fonksiyon)                                |
| new    | Bellekte yeni nesne oluşturur                       |
| this   | Bulunduğun sınıftaki nesnenin kendisini temsil eder |

## 📌 this Anahtar Kelimesi
Aynı isimli parametreler ile nesne değişkenlerini ayırır:

```java
public void ayarlaHiz(int hiz) {
    this.hiz = hiz; // sol: nesnenin hiz'ı, sağ: parametre
}
```

