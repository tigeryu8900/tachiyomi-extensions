plugins {
    alias(kei.plugins.multisrc)
}

// TACH -->
dependencies {
    implementation(project(":lib:imagesize"))
}
// <-- TACH

keiyoushi {
    // TACH -->
    baseVersionCode = 23
    // <-- TACH
}
