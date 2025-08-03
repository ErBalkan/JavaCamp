# Inheritance (Kalıtım)

## 🧠 Nedir?
Bir sınıfın özelliklerini ve davranışlarını başka bir sınıfa aktarmasıdır.
Böylece kod tekrarı engellenir, yeniden kullanılabilirlik artar.

## 📦 Temel Kavram
- `Superclass (Base Class / Parent):` Özellik ve metotları veren sınıf
- `Subclass (Derived Class / Child):` Özellik ve metotları miras alan sınıf

## 🔥 Java’da Kalıtım

```java
public class Hayvan {
    public void sesCikar() {
        System.out.println("Hayvan ses çıkarıyor.");
    }
}

public class Kedi extends Hayvan {
    public void sesCikar() {
        System.out.println("Miyav");
    }
}

public class Main {
    public static void main(String[] args) {
        Kedi kedi = new Kedi();
        kedi.sesCikar(); // Miyav
    }
}
```

## 📌 extends Anahtar Kelimesi
Bir sınıf başka sınıftan kalıtım almak için extends kullanılır.

## 🧱 Override (Ezme)
Alt sınıf, üst sınıftan gelen metodu aynı isimde yeniden tanımlayabilir.

Bu, davranışların değiştirilmesini sağlar.

```java
@Override
public void sesCikar() {
    System.out.println("Miyav");
}
```

## 💡 super Anahtar Kelimesi
Üst sınıfın metot ve constructorlarına erişim sağlar.

```java
public class Kedi extends Hayvan {
    @Override
    public void sesCikar() {
        super.sesCikar(); // Hayvan ses çıkarıyor.
        System.out.println("Miyav");
    }
}
```

## Özet

| Kalıtım Avantajları                    |
| -------------------------------------- |
| Kod tekrarını önler                    |
| Hiyerarşik ilişkiler kurar             |
| Yazılımın sürdürülebilirliğini artırır |

