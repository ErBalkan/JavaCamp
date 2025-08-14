package com.erbalkan.core.result.concretes;

import com.erbalkan.core.result.abstracts.IDataResult;

public class DataResult<T> extends Result implements IDataResult<T> {

    private final T data;

    public DataResult(T data, boolean success, String message) {
        super(success, message);
        this.data = data;
    }

    @Override
    public T getData() {return data;}
}

/*
Açıklama:

- extends Result: Result sınıfının 
tüm özelliklerini alır, üzerine data ekler.

- super(success, message) → Üst sınıfın constructor’ını 
çağırır, böylece success ve message otomatik ayarlanır.

- getData() → Dönüş verisini verir.
*/
