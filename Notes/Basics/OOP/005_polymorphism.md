# Polymorphism (Çok Biçimlilik)

## 🧠 Nedir?
Aynı metot isminin, farklı nesnelerde farklı davranışlar sergilemesi.
Bir nesnenin farklı türlerde davranabilmesi.

## 🛠 Polymorphism Türleri
- `Compile-Time Polymorphism (Method Overloading):` Aynı isim, farklı parametreler. (Zaten gördük.)

- `Run-Time Polymorphism (Method Overriding):` Kalıtımla beraber alt sınıfın üst sınıftan gelen metodu yeniden tanımlaması.

## 🔥 Örnek: Method Overriding (Çalışma Zamanı)

```java
public class Hayvan {
    public void sesCikar() {
        System.out.println("Hayvan ses çıkarıyor.");
    }
}

public class Kedi extends Hayvan {
    @Override
    public void sesCikar() {
        System.out.println("Miyav");
    }
}

public class Kopek extends Hayvan {
    @Override
    public void sesCikar() {
        System.out.println("Hav Hav");
    }
}
```

## 📌 Polymorphism Kullanımı

```java
public class Main {
    public static void main(String[] args) {
        Hayvan hayvan1 = new Kedi();
        Hayvan hayvan2 = new Kopek();

        hayvan1.sesCikar(); // Miyav
        hayvan2.sesCikar(); // Hav Hav
    }
}
```

## 🔑 Önemli: Referans Tipi ve Nesne Tipi

- __Referans tipi:__ değişkenin tipi (burada Hayvan)

- __Nesne tipi:__ new ile oluşturulan gerçek nesne (Kedi ya da Kopek)

Çalışma zamanı (runtime) nesne tipine göre metot çalışır.

## 💡 Abstract Class & Interface
Polymorphism’te abstract class ve interface çok önemli.
Soyut yapılar üzerinden esnek tasarım yapılır.

# Özet

| Polymorphism Faydaları              |
| ----------------------------------- |
| Esnek ve genişleyebilir yapı sağlar |
| Kod tekrarını azaltır               |
| Dinamik davranış sergiler           |
