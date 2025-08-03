# Java Concurrency & Multithreading

## 1️⃣ Neden Concurrency?

- Modern uygulamalar hız ve performans odaklı.
- CPU’lar artık çok çekirdekli.
- Tek iş parçacığında (thread) sırayla işlem yapmak yavaş.
- Aynı anda birden fazla işi yapabilmek için concurrency şart.

## 2️⃣ Thread Nedir?
- İş parçacığı (thread), bir işlem içinde çalışan bağımsız yürütme birimidir.
- Her thread kendi call stack’ine sahiptir.
- Thread’ler aynı process’in hafızasını paylaşır.

## 3️⃣ Thread Oluşturmanın 2 Temel Yolu

### A- Thread Sınıfını Extend Etmek

```java
public class MyThread extends Thread {
    @Override
    public void run() {
        for(int i=0; i<5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();  // run() ayrı threadde çalışır
        t2.start();
    }
}
```

- `start()` çağrılır, `run()` metodu ayrı threadde çalışır.
- `run()` direkt çağrılırsa, aynı threadde çalışır, concurrency olmaz.

### B- Runnable Arayüzünü Implement Etmek

```java
public class MyRunnable implements Runnable {
    @Override
    public void run() {
        for(int i=0; i<5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        Thread t2 = new Thread(new MyRunnable());

        t1.start();
        t2.start();
    }
}
```

Daha esnek, çünkü Java çoklu kalıtımı desteklemez, bu şekilde farklı sınıflar ile beraber kullanılabilir.

## 4️⃣ Thread Lifecycle (Yaşam Döngüsü)

| Durum           | Açıklama                                               |
| --------------- | ------------------------------------------------------ |
| New             | Thread nesnesi oluşturuldu, henüz `start()` çağrılmadı |
| Runnable        | `start()` ile çalışmaya hazır, CPU zamanı bekliyor     |
| Running         | CPU tarafından yürütülüyor                             |
| Blocked/Waiting | Bekleme durumunda (örneğin, I/O işlemi veya `sleep()`) |
| Terminated      | İş bitti, thread öldü                                  |


