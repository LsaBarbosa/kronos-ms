plugins {
    java
    jacoco
}

group = providers.gradleProperty("projectGroup").get()
version = providers.gradleProperty("projectVersion").get()

java {
    toolchain {
        languageVersion.set(
            JavaLanguageVersion.of(
                providers.gradleProperty("javaVersion").get().toInt()
            )
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(providers.gradleProperty("javaVersion").get().toInt())
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
