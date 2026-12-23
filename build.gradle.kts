plugins {
    kotlin("jvm") version "2.3.0"
    id("com.vanniktech.maven.publish") version "0.37.0"
}

group = "io.github.staside"
version = "0.1.0"

kotlin {
    explicitApi()
    jvmToolchain(17)
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    coordinates(group.toString(), "card-kit", version.toString())

    pom {
        name.set("card-kit")
        description.set("Small Kotlin library for validating and masking bank card numbers.")
        inceptionYear.set("2026")
        url.set("https://github.com/staside/card-kit")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("staside")
                name.set("Stas")
                url.set("https://github.com/staside")
            }
        }
        scm {
            url.set("https://github.com/staside/card-kit")
            connection.set("scm:git:https://github.com/staside/card-kit.git")
            developerConnection.set("scm:git:ssh://git@github.com/staside/card-kit.git")
        }
    }
}