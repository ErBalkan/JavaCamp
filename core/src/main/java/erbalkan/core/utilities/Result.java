package erbalkan.core.utilities;

/**
 * Operasyonların sonucunu sarmalayan mühürlenmiş (sealed) bir arayüz.
 * Bu arayüz, bir işlemin başarılı mı yoksa hatalı mı olduğunu belirtir.
 * Sadece 'Success' ve 'Error' sınıflarının bu arayüzü uygulamasına izin verir.
 * @param <T> Başarılı durumda taşınacak veri tipi.
 */
public sealed interface Result<T> permits Success, Error {
    boolean isSuccess();
    String getMessage();
}
