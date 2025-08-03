# Abstract Class ve Interface

## 1️⃣ Abstract Class (Soyut Sınıf) Nedir?

- Kendisi tam olarak nesne olarak kullanılamaz. (new ile örneklenemez)
- İçinde hem tam metotlar hem de soyut (abstract) metotlar barındırabilir.
- Alt sınıflar, abstract metotları zorunlu olarak override etmek zorundadır.

### 🔥 Örnek Abstract Class

```java
public abstract class Calisan {
    String isim;

    public void bilgileriYazdir() {
        System.out.println("İsim: " + isim);
    }

    public abstract void calis();  // soyut metot, gövdesiz
}
```

### 🛠 Abstract Class’ı Extend Eden Sınıf

```java
public class Yazilimci extends Calisan {
    @Override
    public void calis() {
        System.out.println("Kod yazıyor...");
    }
}
```

## 2️⃣ Interface Nedir?

- Tamamen soyut metotlar ve sabitler (constant) içerir.
- Sadece metot imzaları vardır, gövdeleri yoktur (Java 8+ default ve static metotları hariç).
- Bir sınıf, birden fazla interface’i implements edebilir.

 ### 🔥 Örnek Interface

```java
public interface Calisma {
    void calis();  // soyut metot
}
```

### 🛠 Interface Implement Eden Sınıf

```java
public class Yonetici implements Calisma {
    @Override
    public void calis() {
        System.out.println("Toplantı yönetiyor...");
    }
}
```

## 🆚 Abstract Class vs Interface

| Özellik                     | Abstract Class                            | Interface                                                       |
| --------------------------- | ----------------------------------------- | --------------------------------------------------------------- |
| Nesne örneği alınabilir mi? | Hayır                                     | Hayır                                                           |
| Metot gövdesi olabilir mi?  | Evet                                      | Genellikle hayır (Java 8’den sonra default/static metotlar var) |
| Çoklu kalıtım mümkün mü?    | Hayır (Java’da sadece single inheritance) | Evet (birden fazla interface implement edilebilir)              |
| Alan (field) içerebilir mi? | Evet                                      | Sadece static final sabitler                                    |

## Özet

| Soyutlama Avantajları                                |
| ---------------------------------------------------- |
| Kodun modüler ve genişletilebilir olmasını sağlar    |
| Esnek mimari oluşturur                               |
| Çoklu kalıtım ihtiyaçlarını karşılar (interface ile) |
