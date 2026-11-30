// Folia hardcodes "<mcVersion>.local-SNAPSHOT" in settings.gradle.kts.
// Override it from the outside so every published build is addressable by the
// Folia commit it was built from, e.g. 26.3.fibuild.57.4e39ccd.
// Uses providers so the value is tracked as a configuration-cache input.
gradle.settingsEvaluated {
    gradle.lifecycle.beforeProject {
        providers.environmentVariable("FOLIA_VERSION").orNull
            ?.takeIf { it.isNotBlank() }
            ?.let { version = it }
    }
}
