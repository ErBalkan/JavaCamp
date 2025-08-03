# Java Stream API & Lambda Expressions

## 🧠 Nedir?
- `Stream API:` Koleksiyon ve diziler üzerinde fonksiyonel programlama tarzında işlem yapmayı sağlar.

- `Lambda Expressions:` Kısa ve öz anonim fonksiyonlar, kodu minimalist ve okunabilir yapar.

## 🔥 Lambda Temeli

```java
(x, y) -> x + y
```

- Parametre listesi
- Ok operatörü ->
- Fonksiyon gövdesi

## 📦 Stream Örneği: Filtreleme ve Yazdırma

```java
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> isimler = Arrays.asList("Ali", "Ayşe", "Ahmet", "Zeynep");

        isimler.stream()
              .filter(s -> s.startsWith("A"))
              .forEach(s -> System.out.println(s));
    }
}
```



