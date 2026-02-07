# My Template App

Bu proje, modern Android uygulama geliştirmesi için bir başlangıç şablonu olarak tasarlanmıştır. Modüler bir mimari, en son teknolojiler ve en iyi uygulamalar üzerine kurulmuştur.

## Proje Yapısı

Proje, üç ana katmandan oluşan modüler bir yapıya sahiptir:

*   **`app`:** Ana uygulama modülü. Bu modül, diğer tüm modülleri bir araya getirir ve son kullanıcıya sunulan uygulamayı oluşturur.
*   **`core`:** Projenin temel işlevselliğini barındıran modüller. Bu katman, ağ, veritabanı, kullanıcı arayüzü bileşenleri gibi projenin diğer kısımlarında yeniden kullanılabilen özellikleri içerir.
    *   `core:network`: Ağ istekleri ve veri aktarımı için kullanılır.
    *   `core:ui`: Ortak kullanıcı arayüzü bileşenlerini ve temalarını barındırır.
    *   `core:common`: Projenin tamamında kullanılan yardımcı sınıfları ve uzantıları içerir.
*   **`feature`:** Uygulamanın belirli özelliklerini içeren modüller. Her bir `feature` modülü, kendi kullanıcı arayüzü, iş mantığı ve veri kaynaklarına sahip olabilir.
    *   `feature:home`: Ana ekran özelliğini içerir.
    *   `feature:profile`: Kullanıcı profili özelliğini içerir.
    *   `feature:login`: Giriş ve kayıt işlemlerini yönetir.
    *   `feature:settings`: Uygulama ayarları özelliğini içerir.

## Teknoloji Yığını

Bu proje, aşağıdaki modern Android geliştirme teknolojilerini ve kütüphanelerini kullanmaktadır:

*   **Programlama Dili:** [Kotlin](https://kotlinlang.org/)
*   **Kullanıcı Arayüzü:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
*   **Mimari:** [MVVM (Model-View-ViewModel)](https://developer.android.com/jetpack/guide)
*   **Bağımlılık Enjeksiyonu:** [Hilt](https://dagger.dev/hilt/)
*   **Asenkron İşlemler:** [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
*   **Gezinme:** [Compose Navigation](https://developer.android.com/jetpack/compose/navigation)
*   **Görsel Yükleme:** [Coil](https://coil-kt.github.io/coil/)
*   **Bağımlılık Yönetimi:** [Gradle Version Catalog](https://docs.gradle.org/current/userguide/platforms.html)
*   **Test:**
    *   **Birim Testleri:** [JUnit](https://junit.org/junit5/), [MockK](https://mockk.io/), [Truth](https://truth.dev/), [Turbine](https://github.com/cashapp/turbine)
    *   **Enstrümantasyon Testleri:** [Espresso](https://developer.android.com/training/testing/espresso), [Compose UI Tests](https://developer.android.com/jetpack/compose/testing)

## Kod Kalitesi

Projede kod kalitesini sağlamak için aşağıdaki araçlar ve standartlar kullanılmaktadır:

*   **[Android Lint](https://developer.android.com/studio/write/lint):** Katı kurallarla yapılandırılmıştır. Hatalar derlemeyi durdurur.
*   **[Kotlin Compiler Options](https://kotlinlang.org/docs/compiler-reference.html):** Tüm uyarılar hata olarak kabul edilir.

## Derleme ve Çalıştırma

Projeyi derlemek ve çalıştırmak için Android Studio'yu kullanabilirsiniz. Proje, `demo` ve `prod` olmak üzere iki farklı "flavor"a sahiptir. Bu "flavor"lar, farklı ortamlar için farklı yapılandırmalar sağlar.

Projeyi komut satırından derlemek için aşağıdaki komutları kullanabilirsiniz:

```bash
# Uygulamayı derlemek için
./gradlew assemble

# Birim testlerini çalıştırmak için
./gradlew test

# Enstrümantasyon testlerini çalıştırmak için
./gradlew connectedAndroidTest
```

## Katkıda Bulunma

Bu proje bir başlangıç şablonu olduğu için katkıda bulunma süreci resmi olarak tanımlanmamıştır. Ancak, projeyi geliştirmek veya hataları düzeltmek isterseniz, bir "pull request" göndermekten çekinmeyin.
