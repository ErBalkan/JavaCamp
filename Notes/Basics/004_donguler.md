# Döngüler: for, while, do-while

## 🧠 Döngü Nedir?
Bir işlemi tekrar tekrar yapmamızı sağlar. Kodda tekrar eden işleri kolaylaştırır.

## 🔄 1. for Döngüsü
Belirli sayıda tekrar gerektiren işlerde kullanılır.

```java
for (int i = 0; i < 5; i++) {
    System.out.println("Sayı: " + i);
}
```

- `int i = 0` __→__ Başlangıç
- `i < 5` __→__ Koşul (5’ten küçük olduğu sürece devam)
- `i++` __→__ Her seferinde i’yi 1 artır

## 🔁 2. while Döngüsü
Koşul sağlandığı sürece döner. Döngü başta koşulu kontrol eder.

```java
int i = 0;
while (i < 5) {
    System.out.println("Sayı: " + i);
    i++;
}
```

## 🔂 3. do-while Döngüsü
Koşul döngünün sonunda kontrol edilir, en az bir kere döner.

```java
int i = 0;
do {
    System.out.println("Sayı: " + i);
    i++;
} while (i < 5);
```

__⚠️ Farklar__

| Döngü Türü | Koşul Kontrolü | En Az Çalışma Sayısı |
| ---------- | -------------- | -------------------- |
| `for`      | Başta          | 0 veya daha fazla    |
| `while`    | Başta          | 0 veya daha fazla    |
| `do-while` | Sonda          | En az 1              |


__💡 Kullanım İpuçları__

- for genellikle sayaçla kontrol gereken yerlerde.
- while koşula bağlı devam eden durumlarda.
- do-while en az 1 kere çalışması gereken durumlarda.

## 📌 Sonsuz Döngüye Dikkat!

```java
while(true) {
    // break ile çıkış olmazsa sonsuz döngü
}
```

