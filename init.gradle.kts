// Source - https://stackoverflow.com/a/76601194
// Posted by Benny Huo, modified by community. See post 'Timeline' for change history
// Retrieved 2026-05-28, License - CC BY-SA 4.0

fun RepositoryHandler.enableMirror() {
    all {
        if (this is MavenArtifactRepository) {
            val originalUrl = this.url.toString().removeSuffix("/")
            urlMappings[originalUrl]?.let {
                logger.lifecycle("Repository[$url] is mirrored to $it")
                this.setUrl(it)
            }
        }
    }
}

val urlMappings = mapOf(
     "https://repo.maven.apache.org/maven2" to "https://maven.devneeds.ir/",
     "https://dl.google.com/dl/android/maven2" to "https://maven.devneeds.ir/",
     "https://plugins.gradle.org/m2" to "https://maven.devneeds.ir/",
     "https://maven.google.com" to "https://maven.devneeds.ir/",
     "https://jitpack.io" to "https://maven.devneeds.ir/",
     "https://maven.fabric.io/public" to "https://maven.devneeds.ir/",
     "https://developer.huawei.com/repo" to "https://maven.devneeds.ir/",
     "https://jcenter.bintray.com" to "https://maven.devneeds.ir/",
     "https://mvnrepository.com" to "https://maven.devneeds.ir/",
     "https://services.gradle.com" to "https://maven.devneeds.ir/",
     "https://repo.gradle.org" to "https://maven.devneeds.ir/",
)

gradle.allprojects {
    buildscript {
        repositories.enableMirror()
    }
    repositories.enableMirror()
}

gradle.beforeSettings { 
    pluginManagement.repositories.enableMirror()
    dependencyResolutionManagement.repositories.enableMirror()
}
