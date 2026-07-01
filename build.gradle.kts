plugins {
    id("java")
}

group = "ar.edu.utn.programacion3"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.38")
    annotationProcessor("org.projectlombok:lombok:1.18.38")

    testCompileOnly("org.projectlombok:lombok:1.18.38")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.38")

    // JPA
    implementation("jakarta.persistence:jakarta.persistence-api:3.1.0")

    // Hibernate
    implementation("org.hibernate.orm:hibernate-core:6.4.4.Final")

    // H2 Database
    implementation("com.h2database:h2:2.2.224")
}