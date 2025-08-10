plugins {
    id("java")
}

group = "com.ukrohit"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}
val reactorVersion = "2024.0.1"
val logbackVersion = "1.5.12"
val fakerVersion = "1.0.2"
val junitVersion = "5.11.3"

dependencies {
    implementation(platform("io.projectreactor:reactor-bom:$reactorVersion"))
    implementation("net.datafaker:datafaker:2.4.4")
    implementation ("io.projectreactor:reactor-core")
    implementation ("io.projectreactor.netty:reactor-netty-core")
    implementation("io.projectreactor.netty:reactor-netty-http")

    implementation ("ch.qos.logback:logback-classic:$logbackVersion")


    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("io.projectreactor:reactor-test:3.8.0-M5")
}

tasks.test {
    useJUnitPlatform()
}