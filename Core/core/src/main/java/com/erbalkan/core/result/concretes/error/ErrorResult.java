package com.erbalkan.core.result.concretes.error;

import com.erbalkan.core.result.concretes.Result;

public class ErrorResult extends Result {

    // Başarısız sonuç ve mesaj
    public ErrorResult(String message){
        super(false, message);
    }
    // Sadece başarısız sonuç, mesaj yok.
    public ErrorResult(){
        super(false,null);
    }
}
