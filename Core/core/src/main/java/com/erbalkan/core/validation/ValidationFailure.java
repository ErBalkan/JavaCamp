package com.erbalkan.core.validation;

// Bu sınıf bir alandaki doğrulama hatasını temsil eder.
// Örn: field="email", message="Geçersiz e-posta adresi"
public class ValidationFailure {
    private final String field;   // Hatanın hangi alanda(field) olduğunu tutar.
    private final String message; // Hata mesajını tutar.

    // İki alanı dolduran kurucu(constructor) metot.
    public ValidationFailure(String field, String message) {
        this.field = field;
        this.message = message;
    }

    // Sadece okunabilir getter'lar: dışarıya alanları verir, değiştirilemez.
    public String getField() {return field;}
    public String getMessage() {return message;}


    // Log için okunaklı String çıktısı.
    @Override
    public String toString() {
        return "ValidationFailure{field='" + field + "', message='" + message + "'}";
    }

}
