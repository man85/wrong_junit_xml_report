plugins {
    kotlin("jvm")
}

group = "org.bug.kotlin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

tasks.withType<Test> {
    systemProperty("baseDir", project.projectDir.absolutePath)
    systemProperty("buildDir", project.layout.buildDirectory.get().asFile.absolutePath)
    systemProperty("junit.platform.reporting.open.xml.enabled", true)
    systemProperty(
        "junit.platform.reporting.output.dir",
        reports.junitXml.outputLocation.get().asFile.absolutePath
    )
    useJUnitPlatform()
    reports {
        junitXml.isOutputPerTestCase = true
        junitXml.includeSystemOutLog = false
        junitXml.includeSystemErrLog = false
        junitXml.required = true
        html.required = false
    }
    maxHeapSize = "438M"
    maxParallelForks = 9
    systemProperty(
        "junit.jupiter.execution.parallel.config.fixed.parallelism",
        9
    )
    systemProperty(
        "junit.jupiter.execution.parallel.enabled",
        "true"
    )
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.12.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
    testImplementation("org.junit.platform:junit-platform-launcher")
    testImplementation("org.junit.platform:junit-platform-reporting")
    implementation(kotlin("stdlib-jdk8"))
}



kotlin {
    jvmToolchain(21)
}