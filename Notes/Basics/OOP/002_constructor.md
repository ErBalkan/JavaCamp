# Constructor (Yapıcı Metot) Kullanımı

## 🧠 Constructor Nedir?

- Bir sınıftan nesne oluşturulduğunda otomatik çalışan özel metottur.
- Nesnenin başlangıç değerlerini atamak için kullanılır.
- Metot gibi görünür ama geri dönüş tipi yoktur, ismi sınıfla aynı olmak zorundadır.

## 🔥 Örnek Constructor

```java
public class Araba {
    String marka;
    int hiz;

    // Constructor
    public Araba(String marka, int hiz) {
        this.marka = marka;
        this.hiz = hiz;
    }

    public void bilgileriYazdir() {
        System.out.println("Marka: " + marka + ", Hız: " + hiz);
    }
}
```

## 🛠 Nesne Oluştururken Constructor Kullanımı

```java
public class Main {
    public static void main(String[] args) {
        Araba araba1 = new Araba("Tesla", 100);
        araba1.bilgileriYazdir(); // Marka: Tesla, Hız: 100
    }
}
```

## 📌 Parametresiz Constructor (Default Constructor)
Eğer bir constructor yazmazsan Java otomatik olarak parametresiz bir constructor koyar.

```java
public class Kitap {
    String ad;
    int sayfa;

    // Parametresiz constructor otomatik gelir
}
```

Ama kendi constructor yazarsan, parametresiz olan gitmiş olur. İstersen sen kendin yazmalısın.

## 💡 Birden Fazla Constructor — Overloading
Aynı sınıfta farklı parametrelerle birden fazla constructor olabilir.

```java
public class Araba {
    String marka;
    int hiz;

    public Araba() {
        this.marka = "Bilinmiyor";
        this.hiz = 0;
    }

    public Araba(String marka) {
        this.marka = marka;
        this.hiz = 0;
    }

    public Araba(String marka, int hiz) {
        this.marka = marka;
        this.hiz = hiz;
    }
}
```

## 🚀 this() ile Constructor Zinciri
Bir constructor’dan diğerine çağrı yapabilirsin:

```java
public Araba() {
    this("Bilinmiyor", 0);
}
```

## Özet

| Özellik               | Açıklama                            |
| --------------------- | ----------------------------------- |
| Constructor adı       | Sınıf adı ile aynı olmalı           |
| Geri dönüş tipi       | Yok (`void` bile yazılmaz)          |
| Amaç                  | Nesneyi başlatmak, ilk değer atamak |
| Overloading destekler | Evet, farklı parametreler olabilir  |

