plugins {
    alias(kei.plugins.multisrc)
}

dependencies {
    implementation(project(":lib:imagesize"))
}

keiyoushi {
    // TACH -->
    baseVersionCode = 14
    // <-- TACH

    deeplink {
        path("/series/comic/..*")
    }
}
