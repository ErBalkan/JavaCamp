# Optional

## Optional Nedir?

Java’da bir değişkenin __null__ olması, yani __“değer yok”__ durumu, çoğu zaman programın çökmesine __(NullPointerException)__ sebep olur.

`Optional<T>` ise `“Bu T türünde bir değer olabilir ya da olmayabilir”` diyen bir __sarmalayıcı (wrapper)__ sınıf.

Null kontrolünü zorunlu ve temiz hale getirir.

## Nasıl Çalışır?

### Örnek 1: Optional oluşturma

```java
Optional<String> bosIsim = Optional.empty();  // boş Optional, içinde değer yok
Optional<String> doluIsim = Optional.of("Erhan");  // içinde “Erhan” var
Optional<String> nullOlabilecekIsim = Optional.ofNullable(null); // değer olabilir ya da null olabilir
```

- `empty()` → içi boş Optional
- `of()` → kesinlikle null olmayan değer ile
- `ofNullable()` → null olabilir ya da olmayabilir

### Değere Erişim

#### 1. get() — tehlikeli, değer yoksa hata verir

```java
String isim = doluIsim.get();  // "Erhan"
```

Ama eğer boş Optional’da `get()` çağrılırsa `NoSuchElementException` fırlatır.

#### 2. orElse() — eğer değer yoksa alternatif döner

```java
String isim = bosIsim.orElse("Varsayılan İsim");  // boşsa “Varsayılan İsim” döner
```

#### ifPresent() — değer varsa işlem yapar

```java
doluIsim.ifPresent(i -> System.out.println("İsim: " + i));  // "İsim: Erhan" yazdırır
bosIsim.ifPresent(i -> System.out.println("İsim: " + i));  // hiçbir şey yapmaz
```

## Özetle

`Optional<String> isim` dediğimizde, elimizde ya var olan bir String ya da hiçbir şey (null yerine) var.

- `get()` ile doğrudan alabiliriz ama tehlikeli.
- `orElse()` ile alternatif değer veririz.
- `ifPresent()` ile sadece değer varsa işlem yaparız.


Optional ile null kontrolünü manuel if’lerle değil, daha temiz ve fonksiyonel biçimde yapıyoruz. Böylece NullPointerException riskini minimize ediyoruz.