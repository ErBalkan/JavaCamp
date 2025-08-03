# Java Collections Framework (Koleksiyonlar)

## 🧠 Nedir?
Birden fazla veriyi saklamak, düzenlemek ve yönetmek için tasarlanmış yapıların genel adı.

## 🔥 Koleksiyon Türleri ve Arayüzleri

| Arayüz (Interface) | Açıklama                                 | Örnek Sınıflar            |
| ------------------ | ---------------------------------------- | ------------------------- |
| **List**           | Sıralı, indeksli, tekrar eleman olabilir | ArrayList, LinkedList     |
| **Set**            | Sıra yok, tekrar eleman yok              | HashSet, TreeSet          |
| **Queue**          | FIFO (ilk giren ilk çıkar) yapısı        | LinkedList, PriorityQueue |
| **Map**            | Anahtar-Değer (key-value) çiftleri       | HashMap, TreeMap          |


## 📦 List Örneği (ArrayList)

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> meyveler = new ArrayList<>();

        meyveler.add("Elma");
        meyveler.add("Muz");
        meyveler.add("Çilek");

        for (String meyve : meyveler) {
            System.out.println(meyve);
        }
    }
}
```

## 🔑 Önemli Metodlar (List, Set, Queue)

- `add(element)` – Ekle
- `remove(element)` – Sil
- `contains(element)` – Var mı?
- `size()` – Eleman sayısı
- `isEmpty()` – Boş mu?

## 📦 Map Örneği (HashMap)

```java
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> telefonRehberi = new HashMap<>();

        telefonRehberi.put(1, "Erhan");
        telefonRehberi.put(2, "Ayşe");

        System.out.println(telefonRehberi.get(1)); // Erhan
    }
}
```

## Özet

| Koleksiyonun Gücü                           |
| ------------------------------------------- |
| Veri yönetimini kolaylaştırır               |
| Performanslı ve esnek yapılar               |
| Geniş API sayesinde hızlı geliştirme sağlar |

