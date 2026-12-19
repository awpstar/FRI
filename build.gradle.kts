plugins {
    id("java")
    id("com.gradleup.shadow") version "8.3.0"
}

group = "su.freaktime.rustdesk"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.formdev:flatlaf:3.2.5")
    implementation("com.formdev:flatlaf-extras:3.2.5")
    implementation("com.github.jiconfont:jiconfont-swing:1.0.1")
    implementation("com.github.jiconfont:jiconfont-google_material_design_icons:2.2.0.2")

    implementation("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "su.freaktime.rustdesk.RustDeskInstaller",
            "Implementation-Title" to project.name
        )
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    shadowJar {
        archiveBaseName.set("FreakRustDesk")
        archiveVersion.set("")
        archiveClassifier.set("")
    }
}
