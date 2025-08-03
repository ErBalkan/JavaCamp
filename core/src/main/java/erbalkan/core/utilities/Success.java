package erbalkan.core.utilities;

/**
 * Başarılı bir operasyon sonucunu temsil eder.
 * İçerisinde operasyonun ürettiği veriyi ve bir başarı mesajı barındırır.
 * Bu sınıf bir 'record' olduğu için veriler değiştirilemez (immutable).
 * @param data Operasyonun sonucu olan veri.
 * @param message Başarı mesajı.
 * @param <T> Taşınan verinin tipi.
 */
public record Success<T>(T data, String message) implements Result<T> {

    // Sadece data ile kolay bir constructor oluşturalım.
    public Success(T data) {
        this(data, "İşlem Başarılı.");
    }

    @Override
    public boolean isSuccess() {
        return true;
    }

    @Override
    public String getMessage() {
        return message;
    }


}