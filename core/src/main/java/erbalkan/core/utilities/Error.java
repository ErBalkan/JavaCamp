package erbalkan.core.utilities;

/**
 * Hatalı bir operasyon sonucunu temsil eder.
 * Sadece nedenini açıklayan bir hata mesajı içerir.
 * Başarısız durumda veri taşınmadığı için generic değildir.
 * @param message Hata mesajı.
 */
public record Error(String message) implements Result<Object> {
    // Error durumu veri taşımadığı için Result<Object> implementasyonu yeterlidir.

    @Override
    public boolean isSuccess() {return false;}
    @Override
    public String getMessage() {return message;}

    // getMessage metodu, hata mesajını döndürür.
    // Bu sınıf bir 'record' olduğu için veriler değiştirilemez (immutable).
}
