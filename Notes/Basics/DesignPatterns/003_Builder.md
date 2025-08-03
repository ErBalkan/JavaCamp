# Builder Pattern

## 1️⃣ Nedir?
- Karmaşık nesneleri adım adım, kontrollü bir şekilde oluşturmayı sağlar.
- Nesne yaratma sürecini kapsüller (encapsulate) ve esnek yapı sunar.
- Immutable objeler için çok kullanışlıdır.

## 2️⃣ Örnek:

```java
public class Computer {
    private String CPU;
    private String RAM;
    private String storage;

    private Computer(Builder builder) {
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
    }

    public static class Builder {
        private String CPU;
        private String RAM;
        private String storage;

        public Builder setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public Builder setRAM(String RAM) {
            this.RAM = RAM;
            return this;
        }

        public Builder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }

    @Override
    public String toString() {
        return "Computer [CPU=" + CPU + ", RAM=" + RAM + ", Storage=" + storage + "]";
    }
}
```

## 3️⃣ Kullanımı:

```java
public class Main {
    public static void main(String[] args) {
        Computer pc = new Computer.Builder()
                            .setCPU("Intel i7")
                            .setRAM("16GB")
                            .setStorage("512GB SSD")
                            .build();

        System.out.println(pc);
    }
}
```

```
Burada her set çağrısı Builder döner, zincir devam eder, sonunda build() çağrılır ve Computer nesnesi oluşur.
```

## Computer sınıfı ve Builder Pattern detaylı açıklaması

### 1️⃣ private Computer(Builder builder)
- Bu constructor sadece Builder iç sınıfı tarafından çağrılır.
- Builder tarafından set edilen değerleri (CPU, RAM, storage) ana nesneye aktarır.
- Dışarıdan doğrudan new Computer() yapılamaz çünkü constructor private.
- Böylece nesne oluşturma süreci kontrollü ve kapsüllenmiş olur.

### 2️⃣ public static class Builder
- Builder iç sınıfı, Computer nesnesini adım adım kurmak için kullanılır.
- static olduğu için Computer.Builder şeklinde dışarıdan erişilebilir, ana Computer nesnesine bağlı değildir.
- Builder, Computer’ın “inşaat ustası” gibi düşünülebilir.

### 3️⃣ private String CPU; private String RAM; private String storage; (Builder içinde)
- Builder kendi içinde Computer nesnesi için gerekli özellikleri tutar.
- Bu değişkenler, istenen değerleri geçici olarak depolar.

### 4️⃣ public Builder setCPU(String CPU) { this.CPU = CPU; return this; }
- __Setter metodu:__ Builder’da CPU değeri atanır.
- `this.CPU = CPU;` → Bu satır, parametre olarak gelen CPU değerini Builder’ın `CPU` alanına atar.
- `return this;` → İşte kritik nokta:
- Bu satır, şu anki Builder nesnesini geri döner.
- Böylece method chaining denilen zincirleme çağrı mümkün olur.

* Örnek:

```java
Builder b = new Builder();
b.setCPU("i7").setRAM("16GB").setStorage("1TB");
```

- Her set çağrısı sonrası Builder objesi geri döndüğü için, art arda çağrılar kolay ve temiz yapılabilir.

### 5️⃣ public Computer build() { return new Computer(this); }
- Builder’daki en önemli metod: `build()`
- Bu metot, Builder'da ayarlanmış özelliklerle Computer nesnesini yaratır.
- `new Computer(this)` → this şu anki Builder nesnesini temsil eder.
- Böylece Computer constructor’ı, builder içindeki değerleri kullanarak nesneyi oluşturur.
- `build()` metodu çağrıldığında artık Computer nesnesi hazır ve immutable (değiştirilemez) olur.

## Özet
- Builder Pattern, karmaşık veya çok parametreli nesne oluşturma süreçlerinde
- Zincirleme (chaining) metotlarla okunabilir, temiz ve güvenli yapı sağlar.
- `return this` ile Builder nesnesini döndürüp, set metodlarının zincirlenmesini sağlar.
- Sonunda `build()` ile ana nesne yaratılır, bu da immutable ve tam yapılandırılmış olur.