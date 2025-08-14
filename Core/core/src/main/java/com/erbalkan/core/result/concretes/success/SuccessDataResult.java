package com.erbalkan.core.result.concretes.success;

import com.erbalkan.core.result.concretes.DataResult;

public class SuccessDataResult<T> extends DataResult<T> {
    
    // Başarılı sonuç, veri ve mesaj
    public SuccessDataResult(T data, String message) {
        super(data, true, message);
    }

    // Başarılı sonuç ve veri, mesaj yok.
    public SuccessDataResult(T data) {
        super(data, true, null);
    }   
}
