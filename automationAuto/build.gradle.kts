plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("io.qameta.allure:allure-junit5:2.29.1")

    implementation("io.qameta.allure:allure-selenide:2.29.1")
    implementation("io.qameta.allure:allure-rest-assured:2.29.1")

    implementation("org.assertj:assertj-core:3.27.7")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.22.3")
    implementation("io.rest-assured:rest-assured:6.2.0")
    implementation("org.seleniumhq.selenium:selenium-java:4.51.0")
    implementation("com.codeborne:selenide:7.19.3")
    implementation("org.aeonbits.owner:owner:1.0.12")
}

allure {
    version.set("2.29.0")
    adapter {
        autoconfigure.set(true)
        aspectjWeaver.set(true)
    }
}


tasks.test {
    useJUnitPlatform {
        providers.gradleProperty("testTags").orNull?.let { tags ->
            includeTags(*tags.split(",").map(String::trim).toTypedArray())
        }
    }
    finalizedBy("printAfterTests")
}

tasks.register("runAllTests") {
    group = "verification"
    dependsOn(tasks.test)
}

tasks.register("printAfterTests") {
    group = "verification"
    doLast {
        println("Test run is over")
    }
}