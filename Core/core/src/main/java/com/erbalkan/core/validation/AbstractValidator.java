package com.erbalkan.core.validation;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Fluent kuralları bir araya getireceğimiz temel sınıf.
 * T: Doğrulayacağımız model tipi (User, ProductDto vb.)
 */
public abstract class AbstractValidator<T> {

    private final List<ValidationFailure> failures = new ArrayList<>(); // Toplam hatalar
    private T currentTarget; // Şu an doğrulanan hedef nesne

    public ValidationResult validate(T target){
        failures.clear();
        this.currentTarget = target;
        
        defineRules(); // Alt sınıfların kuralları burada yazılır.

        this.currentTarget = null; // temizlik
        return failures.isEmpty() ? ValidationResult.ok() : ValidationResult.fail(new ArrayList<>(failures));
    }

    // Alt sınıf bu metotta kuralları yazar
    protected abstract void defineRules();

    // === Fluent API giriş noktaları ===

    // 1) Değer doğrudan verilirse (örn: ruleFor("name", user.getName()))
    protected RuleBuilder ruleFor(String fieldName, Object value) {
        return new RuleBuilder(fieldName, value, failures);
    }

    // 2) Method reference ile: ruleFor(User::getName, "name")
    protected <P> RuleBuilder ruleFor(Function<T, P> extractor, String fieldName) {
        P value = extractor.apply(currentTarget);
        return new RuleBuilder(fieldName, value, failures);
    }
}

/*
Açıklama:

validate(T target) kuralları çalıştırır, tüm hataları toplayıp ValidationResult üretir.

defineRules() soyut metot: her alt sınıf kendi kurallarını burada yazar.

ruleFor(...) iki tür:

Doğrudan değerle

veya User::getName gibi method reference ile (daha temiz).
*/


/*
        User user = new User("Al", "wrong@domain", 16);

        UserValidator validator = new UserValidator();
        ValidationResult result = validator.validate(user);

        if (!result.isValid()) {
            System.out.println("Doğrulama Hataları:");
            result.getErrors().forEach(err ->
                System.out.println("- " + err.getField() + ": " + err.getMessage())
            );
        } else {
            System.out.println("Doğrulama başarılı!");
        }
    }
*/