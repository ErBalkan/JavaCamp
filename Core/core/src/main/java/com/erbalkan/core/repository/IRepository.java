package com.erbalkan.core.repository;

import java.util.List;
import java.util.Optional;

public interface IRepository<T, TID> {
    T save(T entity);               // Kaydet veya güncelle
    Optional<T> findById(TID id);   // Id'ye göre bul, bulamazsa boş döner.
    List<T> findAll();              // Tüm kayıtları listeler.
    void delete(T entity);          // Verilen varlığı siler.
    boolean existsById(TID id);     // Id'ye göre varlık var mı kontrol eder.
}

//-----------------------------------------------------------------------------------------------------------------------
/*
1. Neden save() hem ekleme hem güncelleme için kullanılır?

Veritabanlarında ekleme (insert) ve güncelleme (update) işlemleri teknik olarak farklıdır.
Ama birçok modern veri erişim kütüphanesi (örneğin Spring Data JPA) bunu bir metodun içinde halleder.
save() metodu çağrıldığında:
Eğer verilen nesnenin ID’si yoksa (yani yeni bir kayıtsa), yeni kayıt ekler.
Eğer ID varsa ve zaten veritabanında o ID’ye sahip kayıt varsa, mevcut kaydı günceller.
Böylece programcı sadece save() der, detaylarla uğraşmak zorunda kalmaz.
*/
//-----------------------------------------------------------------------------------------------------------------------
/*
2. Neden Optional<T> kullanılır, T değil?

Diyelim ki bir kaydı ID ile arıyoruz, ama o ID veritabanında yok.
Eğer dönüş tipi direkt T olursa ve kayıt yoksa, null döneriz.
null kullanımı programda NullPointerException hatalarına yol açabilir.
Optional<T> ise içinde ya bir değer vardır ya da boştur (empty).
Programcı, Optional'ın boş olup olmadığını kontrol etmek zorundadır, bu da hataları azaltır.
Kısacası, Optional daha güvenli ve temiz kod yazmaya yardımcı olur.
*/
//-----------------------------------------------------------------------------------------------------------------------
