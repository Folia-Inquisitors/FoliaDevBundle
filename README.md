# FoliaDevBundle

A Maven Repository for supplying the Folia `dev-bundle`, mostly used for constructing Folia dependencies for some specialized plugins that rely on its internal APIs.

## Why?

Although PaperMC has a similar Maven repository exactly for this, they are slow on providing us with the necessary `dev-bundle` when a new MC version is released. After research on their publish workflow, we decided to make our own repository so that we can update our plugins faster for the new MC versions. Personally, this is for [MoreFoWorld](https://github.com/Folia-Inquisitors/MoreFoWorld), but this can also be useful for our future projects.

## What is published

Versions look like `26.3.fibuild.57.4e39ccd` (`<mcVersion>.fibuild.<workflow run>.<Folia commit>`), so every build is addressable by the Folia commit it came from. `gh-pages` is force-pushed as a single commit on every build and keeps only the newest build of the last 3 MC versions, so the repo does not grow with every Folia update.

```
dev/folia/dev-bundle/<version>/
dev/folia/folia-api/<version>/
dev/folia/dev-bundle/maven-metadata.xml   # makes 26.3.fibuild.+ resolvable
dev/folia/folia-api/maven-metadata.xml
```

## Usage

```kts
repositories {
    maven {
        name = "folia-inquistors-repo"
        url = "https://folia-inquisitors.github.io/FoliaDevBundle/"
    }
    // Your other repositories
}

dependencies {
    compileOnly("dev.folia:dev-bundle:26.3.fibuild.+") // newest 26.3 build
    // or pin the exact build: 26.3.fibuild.57.4e39ccd
}
```

Dynamic versions are cached for 24h by Gradle; pass `--refresh-dependencies` (or set `cacheDynamicVersionsFor 0, "seconds"`) when you need the very latest build.
