package com.erbalkan.core.result.concretes.error;

import com.erbalkan.core.result.concretes.DataResult;

public class ErrorDataResult<T> extends DataResult<T> {

    // Başarısız sonuç, veri ve mesaj
    public ErrorDataResult(T data, String message) {
        super(data, false, message);
    }
    
    // Başarısız sonuç ve veri, mesaj yok.
    public ErrorDataResult(T data) {
        super(data, false, null);
    }
}
