plugins {
    java
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.jax.assistant"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

val langchain4jVersion = "1.8.0"
val langchain4jCommunityVersion = "1.8.0-beta15"
val openApiVersion = "2.8.13"
val jsoupVersion = "1.21.2"

dependencyManagement {
    imports {
        mavenBom("dev.langchain4j:langchain4j-bom:$langchain4jVersion")
        mavenBom("dev.langchain4j:langchain4j-community-bom:$langchain4jCommunityVersion")
    }
}

dependencies {
    implementation("com.mysql:mysql-connector-j")
    implementation("dev.langchain4j:langchain4j-open-ai-spring-boot-starter")
    implementation("dev.langchain4j:langchain4j-community-dashscope-spring-boot-starter")
    implementation("dev.langchain4j:langchain4j-document-parser-apache-pdfbox")
    implementation("dev.langchain4j:langchain4j-easy-rag")
    implementation("dev.langchain4j:langchain4j-mcp")
    implementation("dev.langchain4j:langchain4j-pinecone")
    implementation("dev.langchain4j:langchain4j-reactor")
    implementation("dev.langchain4j:langchain4j-spring-boot-starter")
    implementation("org.jsoup:jsoup")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:$openApiVersion")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")
    implementation("org.springframework.boot:spring-boot-starter-web")
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}