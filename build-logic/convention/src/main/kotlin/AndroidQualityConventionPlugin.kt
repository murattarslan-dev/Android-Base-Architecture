import com.android.build.gradle.AppExtension
import com.android.build.gradle.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

/**
 * Üçüncü parti eklenti kullanmadan, native Android Lint
 * ve Kotlin Compiler argümanları ile kalite kontrolü sağlar.
 * Kotlin 2.0+ standartlarına uygun 'compilerOptions' kullanır.
 */
class AndroidQualityConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            // 1. Hilt Plugin Uygulaması ve Versiyon Uyumluluk Ayarları
            val hiltPluginId = "com.google.dagger.hilt.android"

            pluginManager.withPlugin("com.android.application") {
                if (!pluginManager.hasPlugin(hiltPluginId)) {
                    pluginManager.apply(hiltPluginId)
                }
            }
            pluginManager.withPlugin("com.android.library") {
                if (!pluginManager.hasPlugin(hiltPluginId)) {
                    pluginManager.apply(hiltPluginId)
                }
            }

            // Hilt & KSP Metadata Hatalarını Önleme
            target.extensions.extraProperties.set("hilt.enableTransformForLocalTests", true)
            target.extensions.extraProperties.set("hilt.enableAggregatingTask", true)

            // 2. Android Lint Yapılandırması
            val configureLint: (Any) -> Unit = { extension ->
                when (extension) {
                    is AppExtension -> extension.lintOptions.apply {
                        isWarningsAsErrors = true
                        isAbortOnError = true
                        isCheckDependencies = true
                        isCheckReleaseBuilds = true
                        htmlReport = true
                        xmlReport = true
                        fatal(
                            "StopShip",
                            "NewApi",
                            "HandlerLeak",
                            "HardcodedText",
                            "UnusedResources"
                        )
                    }

                    is LibraryExtension -> extension.lint.apply {
                        warningsAsErrors = true
                        abortOnError = true
                        checkDependencies = true
                        checkReleaseBuilds = true
                        htmlReport = true
                        xmlReport = true
                        fatal += listOf(
                            "StopShip",
                            "NewApi",
                            "HandlerLeak",
                            "HardcodedText",
                            "UnusedResources"
                        )
                    }

                    else -> null
                }
            }

            pluginManager.withPlugin("com.android.application") {
                extensions.configure<AppExtension> { configureLint(this) }
            }
            pluginManager.withPlugin("com.android.library") {
                extensions.configure<LibraryExtension> { configureLint(this) }
            }

            // 3. Kotlin Compiler Configuration (Modern CompilerOptions API)
            // Kotlin 2.0+ ile 'kotlinOptions' yerine 'compilerOptions' kullanılmalıdır.
            tasks.withType<KotlinJvmCompile>().configureEach {
                compilerOptions {
                    allWarningsAsErrors.set(true)

                    // Metadata versiyon hatasını bypass etmek için (Kotlin 2.3.0 uyuşmazlığı için kritik)
                    freeCompilerArgs.addAll(
                        "-opt-in=kotlin.RequiresOptIn",
                        "-Xcontext-parameters",
                        "-Xskip-metadata-version-check"
                    )
                }
            }

            // 4. Java Derleyici Sertleştirmesi
            tasks.withType<JavaCompile>().configureEach {
                options.compilerArgs.addAll(
                    listOf(
                        "-Xlint:all",
                        "-Werror",
                        "-Xlint:-processing",
                        "-Xlint:-deprecation"
                    )
                )
            }
        }
    }
}