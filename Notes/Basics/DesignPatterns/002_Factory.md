# Factory Pattern

## 1️⃣ Nedir?
- Nesne yaratma sorumluluğunu bir fabrika metoduna (factory method) devreden pattern.
- Nesne oluşturma sürecini soyutlar, client kod bağımsız olur.
- Polimorfizm ve genişletilebilirlik sağlar.

## 2️⃣ Ne İşe Yarar?
- Hangi sınıfın instantiate edileceği çalışma zamanında belirleniyorsa.
- Nesne yaratma kodu tek yerde toplansın, değişiklik kolay olsun.
- Yeni tip eklemek kolay, mevcut kod etkilenmez.

## 3️⃣ Basit Örnek:

```java
// Product interface
interface Shape {
    void draw();
}

// Concrete Products
class Circle implements Shape {
    public void draw() {
        System.out.println("Circle çizildi.");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Square çizildi.");
    }
}

// Factory Class
class ShapeFactory {
    public Shape getShape(String shapeType) {
        if(shapeType == null) return null;
        if(shapeType.equalsIgnoreCase("CIRCLE")) return new Circle();
        if(shapeType.equalsIgnoreCase("SQUARE")) return new Square();
        return null;
    }
}
```

## 4️⃣ Kullanımı:

```java
public class Main {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("CIRCLE");
        shape1.draw();  // Circle çizildi.

        Shape shape2 = factory.getShape("SQUARE");
        shape2.draw();  // Square çizildi.
    }
}
```

## 5️⃣ Neden Kullanılır?
- Nesne yaratmayı client’tan ayırmak için.
- Kod daha temiz, esnek ve değişime açık olur.
- Open/Closed Principle (OCP) uygulanır.

