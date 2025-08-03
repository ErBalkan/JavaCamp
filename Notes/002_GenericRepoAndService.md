# Generic Repository And Service

Sıradaki konumuz, ilk derste oluşturduğumuz `Result` yapısını kullanarak `Core` Altyapımızın en güçlü parçalarından birini inşa etmek: `Ders 2: Generic (Jenerik) Repository ve Service Katmanları.`

## Peki bu derste ne yapacağız ve neden bu kadar önemli?
`Problem:` Bir e-ticaret sitesi yaptığımızı düşünelim. `Product` (Ürün), `Category` (Kategori), `User` (Kullanıcı), `Order` (Sipariş) gibi birçok varlığımız (entity) olacak.

Her biri için ayrı ayrı şunları yazmamız gerekecek:

- `ProductService içinde:` getAllProducts, getProductById, addProduct, deleteProduct...

- `CategoryService içinde:` getAllCategories, getCategoryById, addCategory, deleteCategory...

- `UserService içinde:` getAllUsers, getUserById, addUser, deleteUser...

Gördüğün gibi, yaptığımız iş temelde aynı: Ekle, Sil, Güncelle, Getir. Bu kadar çok kod tekrarı yapmak, hem zaman kaybıdır hem de hata yapma olasılığını artırır. Bir mantığı değiştirmek istediğimizde, 10 farklı serviste aynı değişikliği yapmamız gerekir. Bu, sürdürülebilir bir yaklaşım değildir.

`Çözüm:` Java'nın Generics (Jenerik Yapılar) özelliğini kullanarak, bu temel CRUD (Create, Read, Update, Delete) operasyonlarını sadece bir kez yapacak bir temel servis __(BaseManager)__ yazacağız. Bu servis, hangi varlık (Product, User vb.) ile çalışması gerektiğini dışarıdan bir parametre olarak alacak ve tüm temel işlemleri o varlık için otomatik olarak yapabilecek.

Bu derste öğreneceğimiz anahtar kavramlar şunlar olacak:

1. `Spring Data JPA:` Spring'in veritabanı işlemlerini ne kadar kolaylaştırdığını ve kendi jenerik repository altyapısını nasıl sağladığını göreceğiz.

2. `Jenerik Interface'ler (IBaseService<T>):` Her servis için ortak bir sözleşme (contract) tanımlayacağız.

3. `Jenerik Sınıflar (BaseManager<T>):` Asıl işi yapan, yeniden kullanılabilir temel servis sınıfımızı kodlayacağız.

4. `Kalıtım (Inheritance):` ProductManager gibi özel servislerimizin, bu temel BaseManager'dan tüm yetenekleri nasıl miras alacağını göreceğiz.

Bu dersin sonunda, projemize yeni bir varlık eklediğimizde, o varlık için tüm temel veritabanı işlemlerini ve API cevaplarını dakikalar içinde, neredeyse hiç kod yazmadan hazır hale getirebileceğiz.

