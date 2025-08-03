# Result Pattern

## Ders 1: Result Deseni - Operasyon Sonuçları İçin Modern ve Güvenli Bir Standart

- __Amaç:__ Bu dersin sonunda, bir metodun başarılı mı yoksa hatalı mı sonuçlandığını, eğer başarılıysa hangi veriyi döndürdüğünü, hatalıysa hatanın ne olduğunu anlatan, null kontrollerinden ve beklenmedik Exception'lardan bizi kurtaran, son derece temiz ve standart bir yapıya sahip olacağız.

## Bölüm 1: Problemi Anlamak - Neden Buna İhtiyacımız Var?

Yazılımda bir işlevi yerine getiren metotlar yazarız. Örneğin, `"ID'si verilen ürünü veritabanından bul ve getir."` Bu basit isteğin birkaç olası sonucu vardır:

1. __Başarılı:__ Ürün bulunur ve metot bu ürünü döndürür.
2. __Başarısız (Veri Yok):__ O ID'ye sahip bir ürün veritabanında yoktur.
3. __Başarısız (Sistemsel Hata):__ Veritabanı bağlantısı kopmuştur.

Bu senaryoları yönetmek için yazılımcıların sıkça başvurduğu eski yöntemler ve problemleri şunlardır:

- __null Döndürmek:__ Ürün yoksa metot null döndürür.

__Problem:__ Bu metodu kullanan kişi, null kontrolü yapmayı unutursa programın herhangi bir yerinde o meşhur NullPointerException hatası patlar. Bu, öngörülemez ve tehlikelidir.

```java
// KÖTÜ YÖNTEM
Product product = productRepository.findById(1); // Belki de null dönecek
System.out.println(product.getName()); // Eğer product null ise burada program çöker!
```

- __Exception Fırlatmak:__ Ürün yoksa ProductNotFoundException gibi bir hata fırlatılır.

__Problem:__ Bu, try-catch blokları ile kodu şişirir. Ayrıca, bir verinin "bulunamaması" her zaman bir "istisnai durum" değildir; bu, iş akışının normal bir parçası olabilir. Exception'lar, genellikle programın beklenmedik, kurtarılamaz hataları için kullanılmalıdır.

```java
// KÖTÜ YÖNTEM
try {
    Product product = productService.getById(1);
    // ...
} catch (ProductNotFoundException e) {
    System.out.println("Ürün bulunamadı, lütfen başka bir işlem yapın.");
}
```

__Çözüm:__ Öyle bir yapı kuralım ki, metot her zaman aynı tipte bir nesne dönsün. Bu nesne, bir "zarf" gibi olsun. Zarfın üzerinde "Başarılı" veya "Hatalı" yazsın. Eğer "Başarılı" yazıyorsa, içinden veriyi (ürünü) alalım. Eğer "Hatalı" yazıyorsa, içinden hata mesajını okuyalım. Bu zarfa Result diyeceğiz.

## Bölüm 2: Modern Java ile Result Desenini Kodlamak (sealed interface ve record)
Java 17 (LTS) ve sonrası ile gelen `sealed (mühürlenmiş)` interface'ler ve `record`'lar bu desen için biçilmiş kaftandır. Kodumuzu inanılmaz derecede sade ve güvenli hale getirirler.

- `sealed interface:` "Bu arayüzü sadece benim izin verdiğim sınıflar implemente edebilir" demektir. Bu, derleyiciye Result tipinin sadece bizim belirlediğimiz Success ve Error olabileceğini söyler. Bu sayede switch gibi ifadelerde tüm olasılıkları kontrol etmediğimizde derleyici bizi uyarır.

- `record:` Sadece veri taşımak için kullanılan, değişmez (immutable) sınıflar oluşturmanın kısa yoludur. Bizim için otomatik olarak constructor, getter ( productName() gibi), equals(), hashCode() ve toString() metotlarını oluşturur.

Haydi kodlayalım.

## Adım 1: Proje Yapısını Oluşturmak

Projenizde `src/main/java/com/example/core/utilities/results` gibi bir paket yapısı oluşturalım. `core` paketi, projenin her yerinde kullanacağımız temel yapıları barındıracak.

## Adım 2: Result<T> Sealed Interface'ini Yazmak

Bu bizim temel "zarf" tanımımız olacak.

```java
// src/main/java/com/example/core/utilities/results/Result.java
package com.example.core.utilities.results;

/**
 * Operasyonların sonucunu sarmalayan mühürlenmiş (sealed) bir arayüz.
 * Bu arayüz, bir işlemin başarılı mı yoksa hatalı mı olduğunu belirtir.
 * Sadece 'Success' ve 'Error' sınıflarının bu arayüzü uygulamasına izin verir.
 * @param <T> Başarılı durumda taşınacak veri tipi.
 */
public sealed interface Result<T> permits Success, Error {
    boolean isSuccess();
    String getMessage();
}
```

- `public sealed interface Result<T>:` __T (Type)__ harfi, bu Result nesnesinin başarılı olduğunda ne tipte bir veri taşıyacağını belirtir. Buna `"generic type"` denir. `Result<Product>`, `Result<List<User>>` gibi.

- `permits Success, Error:` Bu sihirli anahtar kelime, "Bu Result arayüzünü sadece ve sadece Success ve Error isimli sınıflar kullanabilir, başka hiç kimse kullanamaz!" der.

## Adım 3: Success<T> Record'unu Yazmak

Bu, işlemin başarılı olduğu durumu temsil eden, içinde veriyi taşıyan sınıftır.

```java
// src/main/java/com/example/core/utilities/results/Success.java
package com.example.core.utilities.results;

/**
 * Başarılı bir operasyon sonucunu temsil eder.
 * İçerisinde operasyonun ürettiği veriyi ve bir başarı mesajı barındırır.
 * Bu sınıf bir 'record' olduğu için veriler değiştirilemez (immutable).
 * @param data Operasyonun sonucu olan veri.
 * @param message Başarı mesajı.
 * @param <T> Taşınan verinin tipi.
 */
public record Success<T>(T data, String message) implements Result<T> {

    // Sadece data ile kolay bir constructor oluşturalım.
    public Success(T data) {
        this(data, "İşlem Başarılı.");
    }

    @Override
    public boolean isSuccess() {
        return true;
    }
}
```

- `public record Success<T>(T data, String message):` Bu tek satır, data ve message isminde iki final alan, bu alanları alan bir constructor ve data() ve message() isminde getter'lar oluşturur.
- `implements Result<T>:` Result kontratına uyduğunu belirtir.
- `isSuccess()` metodunu true dönecek şekilde ezeriz.


## Adım 4: Error Record'unu Yazmak

Bu, işlemin başarısız olduğu durumu temsil eder. Genellikle içinde veri taşımaz, sadece bir hata mesajı taşır.

```java
// src/main/java/com/example/core/utilities/results/Error.java
package com.example.core.utilities.results;

/**
 * Hatalı bir operasyon sonucunu temsil eder.
 * Sadece nedenini açıklayan bir hata mesajı içerir.
 * Başarısız durumda veri taşınmadığı için generic değildir.
 * @param message Hata mesajı.
 */
public record Error(String message) implements Result<Object> {
    // Error durumu veri taşımadığı için Result<Object> implementasyonu yeterlidir.

    @Override
    public boolean isSuccess() {
        return false;
    }

    // `getMessage()` metodu record tarafından otomatik olarak oluşturulur.
}
```

- `public record Error(String message):` Sadece bir mesaj alanı olan bir record.
- `implements Result<Object>:` Hatalı durumda belirli bir tipte veri (T) taşımadığımız için, Result'ın generic tipini en temel tip olan Object olarak belirleyebiliriz. Bu, tip güvenliğini bozmaz.
- `isSuccess()` metodunu false dönecek şekilde ezeriz.

## Bölüm 3: Yeni Result Yapımızı Kullanmak
Artık bu harika yapıyı servislerimizde ve controller'larımızda kullanabiliriz.

### Örnek 1: Servis Katmanı (ProductService)

```java
// Bu bir Spring @Service sınıfı varsayımıdır.
public class ProductService {

    // Farazi bir ürün listesi
    private final List<Product> productDb = new ArrayList<>(List.of(
        new Product(1, "Laptop", 1500.0),
        new Product(2, "Mouse", 25.0)
    ));

    public Result<Product> getProductById(int id) {
        // Veritabanından ürünü bulmaya çalış
        Optional<Product> product = productDb.stream().filter(p -> p.id() == id).findFirst();

        if (product.isPresent()) {
            // Başarılı durum: Ürünü bulduk. Veri ile birlikte Success nesnesi döndür.
            return new Success<>(product.get());
        } else {
            // Hatalı durum: Ürün yok. Hata mesajı ile Error nesnesi döndür.
            return new Error("ID: " + id + " ile eşleşen bir ürün bulunamadı.");
        }
    }
}
```

Gördüğün gibi `getProductById` metodu artık asla null dönmüyor. Her zaman bir Result nesnesi döndürüyor.

### Örnek 2: Tüketici Katmanı (API Controller veya Başka Bir Servis)

Şimdi bu servisi kullanan bir kod bloğunun ne kadar temiz olduğuna bakalım.

```java
public class ProductApi {
    private final ProductService productService = new ProductService(); // Dependency Injection ile gelecek

    public void displayProduct(int id) {
        Result<Product> result = productService.getProductById(id);

        // YÖNTEM 1: Klasik if-else kontrolü
        if (result.isSuccess()) {
            // result'ın Success olduğunu bildiğimiz için güvenle cast edebiliriz.
            Success<Product> successResult = (Success<Product>) result;
            System.out.println("Başarılı! Ürün Adı: " + successResult.data().name());
        } else {
            System.out.println("Hata: " + result.getMessage());
        }

        // YÖNTEM 2: MODERN JAVA - Pattern Matching for instanceof
        if (result instanceof Success<Product> success) {
            // Eğer result bir Success ise, otomatik olarak 'success' değişkenine atanır.
            // Ekstra cast işlemine gerek kalmaz!
            System.out.println("Başarılı! Ürün Adı: " + success.data().name());
        } else if (result instanceof Error error) {
            System.out.println("Hata: " + error.message());
        }

        // YÖNTEM 3: EN TEMİZ YÖNTEM - switch ile Pattern Matching (Sealed Interface sayesinde)
        // Bu yapı, tüm olası Result tiplerini (Success, Error) kontrol etmemizi zorunlu kılar.
        // Unutma şansımız yok!
        switch (result) {
            case Success<Product> success -> System.out.println("Başarılı! Ürün Adı: " + success.data().name());
            case Error error -> System.out.println("Hata: " + error.message());
        }
    }
}
```

## Ders 1 Özeti

- `Ne Yaptık?` Bir işlemin sonucunu (başarı/hata, veri/mesaj) standart ve güvenli bir şekilde sarmalayan bir `Result` yapısı kurduk.

- `Hangi Problemi Çözdük?` `NullPointerException` riskini ortadan kaldırdık. İş akışının normal bir parçası olan "veri bulunamadı" gibi durumlar için `Exception` kullanma zorunluluğunu kaldırdık. Kodumuzu daha okunabilir ve öngörülebilir hale getirdik.

- `Hangi Modern Java Özelliklerini Kullandık?`

- `sealed interface:` `Result` tipinin alabileceği değerleri __Success ve Error__ ile sınırlayarak tip güvenliği sağladık.

- `record:` Değişmez veri taşıyıcı sınıflarımızı (Success, Error) tek satırda, hatasız ve temiz bir şekilde tanımladık.

- `Pattern Matching:` __instanceof__ ve __switch__ ifadelerinde ekstra cast işlemine gerek kalmadan, kodu çok daha akıcı bir şekilde yazmamızı sağladı.

Bu dersin sonuna geldik. Bu temel yapı, sonraki derslerde kuracağımız Generic Servisler, AOP ve Controller katmanları için bir mihenk taşı olacak.