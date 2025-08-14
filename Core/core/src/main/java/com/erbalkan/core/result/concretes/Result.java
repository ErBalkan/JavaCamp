package com.erbalkan.core.result.concretes;

import com.erbalkan.core.result.abstracts.IResult;

public class Result implements IResult {

    private final boolean success;
    private final String message;

    public Result(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    @Override
    public boolean isSuccess() {return success;}

    @Override
    public String getMessage() {return message;}
}

/*
Açıklama:
- final kullanımı: Bu değişkenler bir kez atanır, 
sonra değiştirilemez.

- Constructor: Sınıfın nesnesi oluşturulurken 
başarılı olup olmadığı ve mesaj mutlaka verilir.

- @Override: Interface’deki metodları burada yazıyoruz, 
sözleşmeyi yerine getiriyoruz.
*/