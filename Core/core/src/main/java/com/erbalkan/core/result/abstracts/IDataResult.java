package com.erbalkan.core.result.abstracts;

public interface IDataResult<T> extends IResult {
    // İşlem sonucunun verisini döner
    T getData();
}

/*
Açıklama:
- IDataResult<T> IResult’i genişletiyor. 
Yani hem başarılı mı, mesaj var mı diye kontrol ediyoruz, 
hem de T tipinde veri taşıyoruz.
- T dediğimiz şey generic yani ne tür veri istersen
 o olabilir: User, List<Product>, String vs.
 */