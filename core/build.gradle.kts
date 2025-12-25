plugins {
    id("java")
    id("idea")
}

group = "com.github.gguangnian.retry"
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = true
    }
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("com.google.guava:guava")
    compileOnly("org.slf4j:slf4j-api")

    testRuntimeOnly("com.google.guava:guava")
    testRuntimeOnly("org.apache.logging.log4j:log4j-core")
    testRuntimeOnly("org.apache.logging.log4j:log4j-slf4j-impl")

    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testImplementation("org.junit.jupiter:junit-jupiter-engine")

    constraints {
        compileOnly("com.google.guava:guava:33.5.0-jre")
        compileOnly("org.slf4j:slf4j-api:2.0.17")

        testRuntimeOnly("com.google.guava:guava:33.5.0-jre")
        testRuntimeOnly("org.apache.logging.log4j:log4j-core:2.25.2")
        testRuntimeOnly("org.apache.logging.log4j:log4j-slf4j-impl:2.25.2")

        testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
        testImplementation("org.junit.jupiter:junit-jupiter-engine:5.10.0")
    }
}

tasks.test {
    useJUnitPlatform()
}

tasks.compileJava {
    options.encoding = "UTF-8"
}

configurations {
    configurations.testCompileOnly.get().apply {
        extendsFrom(configurations.compileOnly.get())
    }
}