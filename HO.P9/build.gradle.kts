plugins {
    `java-library`
}

val targetHO = project.findProperty("ho")?.toString() ?: "handson1-latihan"

sourceSets {
    main {
        kotlin {
            setSrcDirs(listOf("\$targetHO/src/main/kotlin"))
        }
    }
    test {
        kotlin {
            setSrcDirs(listOf("\$targetHO/src/test/kotlin"))
        }
    }
}

tasks.test {
    useJUnitPlatform()

    // TAMBAHKAN BLOK INI agar output tes muncul di terminal
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true // Agar perintah println() di dalam kode test ikut tercetak
    }
}
