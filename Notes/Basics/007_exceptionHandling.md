# Exception Handling (Hata Yönetimi)

## 🧠 Nedir?
Program çalışırken oluşan beklenmedik durumları (hataları) yakalayıp kontrol altına alma mekanizması.

## 🔥 Temel Yapılar
- __try:__ Hata çıkma ihtimali olan kod bloğu

- __catch:__ Hata yakalandığında yapılacak işlemler

- __finally:__ Hata olsun veya olmasın çalışan blok

- __throw:__ Manuel hata fırlatma

- __throws:__ Metot imzasında hata bildirimi

## 📦 Örnek

```java
public class Main {
    public static void main(String[] args) {
        try {
            int sayi = 10 / 0;  // ArithmeticException
            System.out.println(sayi);
        } catch (ArithmeticException e) {
            System.out.println("Sıfıra bölme hatası yakalandı!");
        } finally {
            System.out.println("Bu blok her durumda çalışır.");
        }
    }
}
```

## 🔑 Önemli

- try içinde hata olursa, direkt catch bloğuna atlar.
- finally her koşulda çalışır, genellikle kaynak temizleme için kullanılır.

## 💡 throw ve throws
- `throw` ile kendin hata fırlatabilirsin.

```java
if (yas < 0) {
    throw new IllegalArgumentException("Yaş negatif olamaz!");
}
```
- `throws` ile metot imzasında hata fırlatacağını belirtirsin.

```java
public void dosyaOku() throws IOException {
    // dosya okuma işlemi
}
```

## Özet

| Exception Handling Avantajları |
| ------------------------------ |
| Programın çökmesini engeller   |
| Hataları kontrol altına alır   |
| Kodun güvenilirliğini artırır  |

