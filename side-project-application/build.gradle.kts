import org.springframework.boot.gradle.tasks.bundling.BootJar

val jar: Jar by tasks
val bootJar: BootJar by tasks

bootJar.enabled = true
jar.enabled = false

dependencies {
    implementation(project(":side-project-domain"))
    implementation("jakarta.transaction:jakarta.transaction-api:2.0.1")
    implementation("org.springframework.boot:spring-boot-starter-aop")
    implementation("org.springframework:spring-context")
}