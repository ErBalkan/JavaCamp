package com.erbalkan.core.result.concretes.success;

import com.erbalkan.core.result.concretes.Result;

public class SuccessResult extends Result {

    // Başarılı sonuç ve mesaj
    public SuccessResult(String message){
        super(true, message);
    }
    // Sadece başarılı sonuç, mesaj yok.
    public SuccessResult(){
        super(true,null);
    }
}
