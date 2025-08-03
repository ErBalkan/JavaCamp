# Design Patterns’e Giriş ve Neden Önemli?

## 1️⃣ Design Patterns Nedir?

- Yazılım geliştirme sırasında karşılaşılan tekrar eden problemler için kanıtlanmış çözümler.
- Kendi başına kod değil, tasarım şablonlarıdır.
- Kodun bakımı, genişletilmesi ve anlaşılması kolaylaşır.
- Kod standartlaşır, takım uyumu artar.

## 2️⃣ Design Patterns Sınıflandırması

| Kategori   | Açıklama                                      | Örnekler                      |
| ---------- | --------------------------------------------- | ----------------------------- |
| Creational | Nesne yaratma süreçlerini yönetir             | Singleton, Factory, Builder   |
| Structural | Sınıfların ve objelerin yapısını düzenler     | Adapter, Decorator, Composite |
| Behavioral | Nesneler arası iletişim ve davranışı tanımlar | Observer, Strategy, Command   |


## 3️⃣ Neden Design Pattern Kullanmalıyız

- Proje büyüdükçe karmaşıklık artar, kontrol zorlaşır.
- Kalıplaşmış çözümlerle hızlı ve hatasız çözüm üretebiliriz.
- Kodun yeniden kullanılabilirliği artar.
- Takım içinde ortak dil sağlar.

## 4️⃣ İlk Örnek: Singleton Pattern

### Nedir?

- Bir sınıfın tek bir örneği olmasını garanti eder.
- Bu örneğe global erişim sağlar.
- Genellikle konfigürasyon, logging gibi durumlarda kullanılır.

### Nasıl Yapılır?

```java
public class Singleton {
    private static Singleton instance;

    private Singleton() {
        // private constructor dışarıdan nesne oluşturulmasını engeller
    }

    public static Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### Kullanımı

```java
public class Main {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        System.out.println(s1 == s2);  // true, aynı nesne
    }
}
```

## Alternatif Yaklaşım: Initialization-on-demand Holder Idiom

```java
public class Singleton {
    private Singleton() {}

    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```
- JVM’in class yükleme mekanizmasına dayanır.
- İlk `getInstance()` çağrısında Holder sınıfı yüklenir ve nesne yaratılır.
- Thread-safe, performanslı ve temiz.

### Neden İç Sınıf (Holder) Kullanılıyor?

- Holder sınıfı dış sınıftan bağımsızdır, dolayısıyla Singleton sınıfı yüklenirken değil, Holder sınıfına ilk erişimde yüklenir.
- Yani, Singleton sınıfı yüklendiğinde INSTANCE yaratılmaz.
- Bu sayede gereksiz bellek kullanımının önüne geçilir ve performans artar.

## Logger Sınıfı – Thread-Safe Singleton Örneği (Initialization-on-demand Holder Idiom)

```java
public class Logger {

    // 1. Private constructor: dışarıdan nesne oluşturulmasını engeller
    private Logger() {}

    // 2. Static inner class: Singleton nesnesini tutar
    private static class LoggerHolder {
        private static final Logger INSTANCE = new Logger();
    }

    // 3. Public erişim metodu: Singleton nesnesini döner
    public static Logger getInstance() {
        return LoggerHolder.INSTANCE;
    }

    // 4. Logger metodumuz: konsola mesaj yazdırır
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
```

### Adım Adım Açıklama:

1. `private Logger()`
Sınıf dışından `new Logger()` ile nesne yaratılmaz. Tek yerden kontrol sağlanır.

2. `LoggerHolder inner class`
- Bu sınıf sadece `getInstance()` çağrıldığında yüklenir.
- JVM sınıf yükleme mekanizması sayesinde thread-safe ve tek seferlik nesne oluşturur.
- `INSTANCE` burada tek ve final olarak tanımlanır.

3. `getInstance() metodu`
- Bu metot çağrıldığında JVM `LoggerHolder` sınıfını yükler, `INSTANCE` yaratılır.
- Sonra `INSTANCE` geri döner.

4. `log(String message) metodu`
- Konsola `log` mesajı yazdırır. Basit ama işlevsel.

### Kullanım Örneği:

```java
public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("İlk mesaj");
        logger2.log("İkinci mesaj");

        System.out.println(logger1 == logger2); // true, aynı nesne
    }
}
```

#### Çıktı:

```
[LOG] İlk mesaj
[LOG] İkinci mesaj
true
```

## Özet
- Logger sınıfı sadece bir kere oluşturulur, tüm uygulamada tek nesne kullanılır.
- Çoklu thread ortamında bile güvenlidir, ekstra kilit, synchronized yok.
- Lazy olarak, sadece ihtiyaç halinde yaratılır.
- Kod sade, temiz ve anlaşılır.