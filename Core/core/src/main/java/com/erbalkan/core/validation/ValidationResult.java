package com.erbalkan.core.validation;

import java.util.Collections;
import java.util.List;

// Doğrulama işleminin sonucunu ve varsa hataları tutar.
public class ValidationResult {
    
    private final boolean valid; // Doğrulama başarılı mı?
    private final List<ValidationFailure> errors; // Hata mesajı (boş olabilir)

    // constructor private: static oluşturucularla (factory) kullanacağız.
    private ValidationResult(boolean valid, List<ValidationFailure> errors) {
        this.valid = valid;
        this.errors = errors == null ? List.of() : List.copyOf(errors);
        // Hatalar null ise boş liste olarak ayarlanır.
        // Boş değil ise kopyası alınır. 
    }

    // Doğrulama başarılı, hata yok.
    public static ValidationResult ok(){
        return new ValidationResult(true, null);  
    }

    // Doğrulama başarısız, hata listesi ile.
    public static ValidationResult fail(List<ValidationFailure> errors) {
        return new ValidationResult(false, errors);
        // Hatalar listesi ile yeni bir ValidationResult oluşturur.
    }


    public boolean isValid() {
        return valid; // Doğrulama başarılı mı?
    }

    public List<ValidationFailure> getErrors() {
        return Collections.unmodifiableList(errors);
        // Hatalar listesini değiştirilemez olarak döndürür.
    }

    public boolean hasErrors() {
        return !errors.isEmpty(); // Hatalar var mı?
        // Eğer hata listesi boş değilse true, boş ise false döner.
    }
}
