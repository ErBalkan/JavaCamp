# 🎓 DERS 1.1 – Java Nedir? Neden Java?

## 📌 Java Nedir?

Java, Nesne Yönelimli (OOP), yüksek seviyeli, platformdan bağımsız, güvenli ve çok iş parçacıklı (multithreaded) bir programlama dilidir.

## 🛠 Java’nın Temelleri:

* Sun Microsystems tarafından 1995’te yayınlandı, daha sonra Oracle satın aldı.

* Java ile yazılan kodlar, JVM (Java Virtual Machine) üzerinde çalışır.

* "Write Once, Run Anywhere" felsefesiyle yazılmıştır.

## 🧩 Java Nerelerde Kullanılır?

| Alan                  | Açıklama                                            |
| --------------------- | --------------------------------------------------- |
| Web Uygulamaları      | Spring Framework ile REST API ve backend servisler  |
| Mobil Uygulamalar     | Android uygulamaları (Android Studio & Kotlin/Java) |
| Masaüstü Uygulamaları | Swing, JavaFX                                       |
| Gömülü Sistemler      | Raspberry Pi, IoT                                   |
| Kurumsal Uygulamalar  | Bankacılık, ERP sistemleri                          |
| Büyük Veri            | Apache Hadoop, Kafka gibi sistemlerle entegrasyon   |
| Oyun Geliştirme       | LibGDX gibi framework'lerle                         |

## ⚙️ Java'nın Temel Özellikleri

| Özellik                           | Açıklama                                                                    |
| --------------------------------- | --------------------------------------------------------------------------- |
| **Platformdan Bağımsız**          | JVM sayesinde farklı işletim sistemlerinde çalışabilir                      |
| **OOP Tabanlı**                   | Her şey nesne mantığına dayanır                                             |
| **Güvenli**                       | Bellek yönetimi ve erişim kontrolü çok sıkıdır                              |
| **Multi-threading**               | Aynı anda birden fazla iş parçası çalıştırabilirsin                         |
| **Otomatik Bellek Yönetimi (GC)** | Garbage Collector sayesinde manuel bellek yönetimi yok                      |
| **Zengin API**                    | Dosya, ağ, veri tabanı, koleksiyonlar gibi çok kapsamlı kütüphaneler içerir |

## 🛠️ Kurumsal Perspektiften Java

| Başlık          | Açıklama                                          |
| --------------- | ------------------------------------------------- |
| Modülerlik      | Kodlar package’lar halinde düzenlenir             |
| Maintainability | Kod okunabilirliği ve yönetilebilirliği çok güçlü |
| Scalability     | Büyük sistemlerde bile performanslı çalışır       |
| Ekosistem       | Spring, Maven, Gradle, Jenkins, Docker...         |

# 🎓 DERS 1.2 – JVM, JRE, JDK Nedir? Aralarındaki Farklar Nelerdir?

## 🧠 Ön Bilgi: Java’nın Çalışma Mantığı

Java’da yazdığın kod önce derlenir `(.java → .class)`, sonra JVM tarafından yorumlanarak çalıştırılır. Bu sayede aynı kod, Windows, macOS, Linux gibi tüm sistemlerde çalışabilir. Bu işin kalbinde üç yapı var:

## ☕ 1. JVM (Java Virtual Machine)

__JVM = Java'nın Beyni__

| Özellik         | Açıklama                                                    |
| --------------- | ----------------------------------------------------------- |
| Görevi          | `.class` dosyasındaki **bytecode**’u alır ve **çalıştırır** |
| Platforma özel  | Her işletim sistemine göre ayrı JVM sürümü vardır           |
| Çalışma Mantığı | "Write once, run anywhere" mantığının temeli burasıdır      |
| Bellek Yönetimi | Stack – Heap ayrımı, Garbage Collection işlemlerini yapar   |
| Güvenlik        | ClassLoader ve SecurityManager ile kodu izole eder          |

`📌 JVM sadece çalıştırma yapar, kod yazmak veya derlemek için kullanılmaz.`

## 📦 2. JRE (Java Runtime Environment)

__JRE = JVM + Java Kütüphaneleri__

| Özellik  | Açıklama                                                            |
| -------- | ------------------------------------------------------------------- |
| İçerik   | JVM + Core Java API’ler (Collections, IO, Math, vb.)                |
| Görevi   | Java uygulamasını çalıştırmak için gereken ortamı sağlar            |
| Kullanım | Java programlarını **çalıştırmak isteyen son kullanıcılar** içindir |

`📌 JRE = JVM + Kütüphaneler. Derleme yeteneği yoktur. Yani yazılım geliştirmek için tek başına yeterli değildir.`

## 🛠️ 3. JDK (Java Development Kit)

`JDK = JVM + JRE + Derleyici + Araçlar`

| Özellik           | Açıklama                                                                   |
| ----------------- | -------------------------------------------------------------------------- |
| Geliştirici Aracı | Java programları geliştirmek için **zorunlu** pakettir                     |
| İçeriği           | JRE + `javac` (derleyici) + `javadoc`, `jdb`, `jar`, `jshell` gibi araçlar |
| Sürüm Seçimi      | Java 8, 11, 17, 21 gibi LTS sürümler tercih edilir                         |
| Entegre IDE       | IntelliJ IDEA, Eclipse gibi IDE’ler JDK’yı kullanır                        |


`📌 Java ile kod yazmak istiyorsan mutlaka JDK kurmalısın. Sadece çalıştırmak için değil, oluşturmak için de.`

## 🧱 Özet Tablo

| Yapı    | İçerik                    | Kullanım Amacı                            |
| ------- | ------------------------- | ----------------------------------------- |
| **JVM** | Bytecode çalıştırma       | Tüm Java uygulamaları için zorunlu        |
| **JRE** | JVM + API                 | Uygulamaları çalıştırmak için             |
| **JDK** | JRE + Derleyici + Araçlar | Java yazmak, derlemek ve çalıştırmak için |


# 🎓 DERS 1.4 – İlk Java Programı: Hello World

## ✅ Hedef
Java'da ilk çalışan programı yazmak. Derleme, çalıştırma ve temel yapı taşlarını anlamak.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

## 🔍 Satır Satır Açıklama

| Satır                                    | Açıklama                                                           |
| ---------------------------------------- | ------------------------------------------------------------------ |
| `public class Main`                      | Java'da her şey bir **class** içinde tanımlanır. Sınıf adı `Main`. |
| `public static void main(String[] args)` | Java'nın **başlangıç noktası**. Uygulama buradan çalışmaya başlar. |
| `System.out.println(...)`                | Konsola çıktı basar. `println` her çağrıda alt satıra geçer.       |

## 📦 Derleme ve Çalıştırma (Terminal Üzerinden)

__Not:__ `.java` = kaynak dosya | `.class` = derlenmiş bytecode


## ❗ Anahtar Notlar

| Terim                      | Açıklama                                                  |
| -------------------------- | --------------------------------------------------------- |
| `main` metodu              | Java'nın giriş noktası, zorunludur                        |
| `System.out`               | Konsola yazdırma nesnesi                                  |
| `println vs print`         | Biri alt satıra geçer, diğeri geçmez                      |
| `;` (noktalı virgül)       | Java’da her komut bu işaretle biter                       |
| `public`, `static`, `void` | İleride detaylı öğreneceğiz, şimdilik yapı gereği gerekli |

