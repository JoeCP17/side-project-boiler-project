import org.springframework.boot.gradle.tasks.bundling.BootJar
import org.gradle.api.tasks.Delete
import org.gradle.api.tasks.compile.JavaCompile

val jar: Jar by tasks
val bootJar: BootJar by tasks

bootJar.enabled = true
jar.enabled = false

val generated = "src/main/generated"

tasks.withType<JavaCompile>().configureEach {
    options.generatedSourceOutputDirectory.set(file(generated))
}

sourceSets {
    getByName("main") {
        java.srcDir(generated)
    }
}

tasks.named<Delete>("clean") {
    delete(file(generated))
}

tasks.named("bootJar") {
    enabled = false
}
tasks.named("jar") {
    enabled = true
}

dependencies {
    implementation(project(":side-project-domain"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("com.querydsl:querydsl-jpa:5.0.0:jakarta")
    annotationProcessor("com.querydsl:querydsl-apt:5.0.0:jakarta")
    annotationProcessor("jakarta.annotation:jakarta.annotation-api")
    annotationProcessor("jakarta.persistence:jakarta.persistence-api")
    runtimeOnly("com.h2database:h2")
}
