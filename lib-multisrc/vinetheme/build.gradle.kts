plugins {
    alias(kei.plugins.multisrc)
}

dependencies {
    implementation(project(":lib:imagesize"))
}

keiyoushi {
    baseVersionCode = 13

    deeplink {
        path("/series/comic/..*")
    }
}
