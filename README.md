# path-filter-demo

A small multi-module Kotlin/Gradle project that exercises
[path-filter](https://github.com/jharter1/path-filter) in real GitHub Actions runs.

The `changes` job runs path-filter on each push's diff with
[`.github/path-filters.yaml`](.github/path-filters.yaml) (path-filter's
`examples/gradle-filters.yaml` plus a `ci` filter). The other jobs run only when their
filters match:

| Job | Runs when |
|---|---|
| Gradle build (`./gradlew assemble`) | `kotlin_sources`, `build` or `ci` |
| Gradle test (`./gradlew test`) | `kotlin_sources`, `tests`, `build` or `ci` |
| Docs | `documentation` |

```sh
./gradlew build      # needs JDK 17
./gradlew :app:run
```

Run the tests with `./gradlew test`.
