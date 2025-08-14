package com.erbalkan.core.result.abstracts;

public interface IResult {
    // İşlem başarılı mı?
    boolean isSuccess();
    // İşlem sonucu ile ilgili mesaj
    String getMessage();
}

/*
Açıklama:

- interface demek, sözleşme demek. 
Burada yazılan metodları, bu interface’i 
uygulayan her sınıf yazmak zorunda.

- isSuccess() → İşlemin başarılı olup olmadığını döner.

- getMessage() → İşlemle ilgili bilgilendirici 
mesaj verir (ör. “Kullanıcı eklendi” veya “Hata: veri eksik”).
*/
