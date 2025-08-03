# Encapsulation (Kapsülleme)

## 🧠 Nedir?
Nesnenin verilerini koruma altına almak, dışarıdan doğrudan erişimi engelleyip kontrollü erişim sağlamak.

## 🔒 Neden?
- Veri bütünlüğü için
- Güvenlik için
- Kod okunabilirliği ve bakımı kolaylaştırmak için

## 📦 Uygulama

```java
public class Ogrenci {
    private String isim;  // private: sadece sınıf içinde erişilir
    private int yas;

    // Getter (değeri okuma)
    public String getIsim() {
        return isim;
    }

    // Setter (değeri değiştirme)
    public void setIsim(String isim) {
        if(isim != null && !isim.isEmpty()) {
            this.isim = isim;
        } else {
            System.out.println("Geçersiz isim!");
        }
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        if(yas > 0) {
            this.yas = yas;
        } else {
            System.out.println("Geçersiz yaş!");
        }
    }
}
```

## 🔑 Önemli Noktalar
- private erişim belirleyici veriyi dışarıdan kapatır.
- public getter ve setter ile kontrollü erişim sağlanır.
- Setlerde validasyon yaparak veriyi güvence altına al.

## 💡 Kullanımı

```java
public class Main {
    public static void main(String[] args) {
        Ogrenci ogr = new Ogrenci();
        ogr.setIsim("Erhan");
        ogr.setYas(25);

        System.out.println("Öğrenci: " + ogr.getIsim() + ", Yaş: " + ogr.getYas());
    }
}
```

## Özet

| Kapsülleme Faydaları           |
| ------------------------------ |
| Veri gizliliği sağlar          |
| Hatalı veri girişini engeller  |
| Kod bakımı kolaylaşır          |
| Yazılımın sağlamlığını artırır |

