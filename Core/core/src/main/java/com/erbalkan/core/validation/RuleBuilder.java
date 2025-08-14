package com.erbalkan.core.validation;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

// Tek bir alan(field) için zincirleme (fluent) kurallar yazarız.
// Örn: ruleFor("email", user.getEmail()).notNull().isEmail().maxLength(50);
public class RuleBuilder {

    private final String fieldName;                 // Hangi alan doğrulanıyor?
    private final Object value;                     // O alanın değeri nedir?
    private final List<ValidationFailure> sink;     // Hataları dışarıya bırakacağımız ortak liste
    private final List<ValidationFailure> local;    // Bu RuleBuilder sırasında oluşan hataların yerel kopyası. 
    private boolean stopOnFirstFailure = false;     // İlk hata oluştuğunda zinciri durdurmak istiyor muyuz?

    // Dışarıdan alan adı, değer ve ortak hata havuzu verilir.
    public RuleBuilder(String fieldName, Object value, List<ValidationFailure> sink) {
        this.fieldName = fieldName;
        this.value = value;
        this.sink = sink;
        this.local = new ArrayList<>();
    }

    // İlk hatada durma modunu açar
    public RuleBuilder stopOnFirtsFailure(){
        this.stopOnFirstFailure = true;
        return this;
    }

    // --- TEMEL KURALLAR ---

    // Eğer değer null ise hata fırlatır
    public RuleBuilder notNull(){
        if(value == null){
            fail(fieldName + "Cannot be null");
        }
        return this;
    }

    // Eğer değer boş ise hata fırlatır
    // null ise burada hata fırlatılmaz
    // çünkü notnull ayrı kural. 
    public RuleBuilder notBlank(){
        if(value instanceof CharSequence cs){
            // value eğer CharSequence ise (String, StringBuilder, StringBuffer vs.)
            if(cs.toString().trim().isEmpty()){
                // Eğer boş ise hata fırlatır
                fail(fieldName + "Cannot be blank");
            }
        }
        return this;
    }

    // Eğer değer boş ise hata fırlatır
    // Notblank ile farkı 
    // notEmpty sadece CharSequence için geçerlidir.
    // Diğer tipler için hata fırlatmaz.
    // Örn: Integer, Long, Double vs. için hata fırlatmaz.
    // notBlank ise tüm tipler için geçerlidir.
    // Örn: Integer, Long, Double vs. için hata fırlatır.
    public RuleBuilder notEmpty(){
        if(value instanceof CharSequence cs){
            if(cs.length() == 0){
                fail(fieldName + "Cannot be empty");
            }
        }
        return this;
    }

    // Eğer değer maksimum uzunluktan fazlaysa hata fırlatır
    public RuleBuilder maxLength(int max){
        if(value instanceof CharSequence cs){
            if(cs.length() > max){
                fail(fieldName + "Must be at most " + max + " characters.");
            }
        }
        return this;
    }

    // Matches regex ile verilen düzenli ifadeye uymuyorsa hata fırlatır
    // Örn: ruleFor("email", user.getEmail()).matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    // Bu örnek, e-posta adresinin geçerli bir formatta olup olmadığını
    // kontrol eder. Eğer e-posta adresi bu formata uymuyorsa hata fırlatır.
    public RuleBuilder matches(String regex) {
        if (value instanceof CharSequence cs) {
            if (!cs.toString().matches(regex)) {
                fail(fieldName + " is in invalid format");
            }
        }
        return this;
    }

    public RuleBuilder email() {
        // Basit bir e-posta regex'i (gerekirse özelleştir)
        String simpleEmail = "^[A-Za-z0-9+_.-]+@(.+)$";
        return matches(simpleEmail);
    }

    // === Sayısal Karşılaştırmalar ===

    public RuleBuilder min(Number min){
        if(value instanceof Number number){
            if(toBigDecimal(number).compareTo(toBigDecimal(min)) < 0){
                fail(fieldName + " must be <= " + min);
            }
        }
        return this;
    }

    public RuleBuilder max(Number max) {
        if (value instanceof Number number) {
            if (toBigDecimal(number).compareTo(toBigDecimal(max)) > 0) {
                fail(fieldName + " must be <= " + max);
            }
        }
        return this;
    }


    // === Custom (özelleştirilebilir) kural ===

    public RuleBuilder custom(Predicate<Object> predicate, String message) {
        // predicate false dönerse kural ihlal edilmiştir
        boolean ok;
        try {
            ok = predicate.test(value);
        } catch (Exception e) {
            ok = false; // predicate içi patlarsa kuralı başarısız sayıyoruz
        }
        if (!ok) {
            fail(message);
        }
        return this;
    }

    /*
    // custom: e-posta şirket uzantılı olsun (örnek)
    ruleFor(User::getEmail, "email")
        .custom(v -> v != null && v.toString().endsWith("@mycompany.com"),
            "email must end with @mycompany.com");
    */


    // === Yardımcılar ===

    private void fail(String message) {
        ValidationFailure vf = new ValidationFailure(fieldName, message);
        local.add(vf); // Bu builder'a özel listeye ekle
        sink.add(vf);  // Ortak hata havuzuna (validator seviyesine) ekle
        if (stopOnFirstFailure) {
            // zinciri kullanan taraf continue etse bile yeni kurallar eklenmesin diye bir şey yapmıyoruz;
            // sadece "hata oluştu" ve kullanıcı isterse zinciri burada bırakır
        }
    }

    // Sayısal değerleri BigDecimal'e dönüştürür
    // Bu, karşılaştırmaların doğru şekilde yapılabilmesi için önemlidir.
    private static BigDecimal toBigDecimal(Number n) {
        if (n instanceof BigDecimal bd) return bd;
        return new BigDecimal(n.toString());
    }

/*
Açıklama (özet):

RuleBuilder tek bir alan için art arda kurallar yazmanı sağlar.

Her kural başarısız olursa, fail(...) ile bir ValidationFailure üretir ve ortak hata listesine koyar.

stopOnFirstFailure() istersen ilk hatada durma davranışını kolayca kurmana yarar.

custom(...) ile tamamen kendi kuralını yazabilirsin.
 */












}
