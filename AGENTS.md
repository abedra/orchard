# Orchard agent guidelines

## Project context

- Orchard is a small Java library for testing whether an IP address belongs to
  an IPv4 or IPv6 CIDR block.
- The public API is in `src/main/java/com/aaronbedra/orchard/`.
  `CIDR.valueOf(String)`, `contains(String)`, `getAddress()`, `getMask()`,
  `toString()`, and the checked `OrchardException` are used by library callers.
- `pom.xml` defines the Maven build, dependencies, and Java baseline.
  Build with Java 21 or later and target Java 21 as specified by the
  compiler release and Maven Enforcer. The CI matrix covers Java 21–27.
- Tests use JUnit Jupiter in `src/test/java/com/aaronbedra/orchard/`.
  Checkstyle runs during Maven's verify phase.
- The library is published to Maven Central as
  `com.aaronbedra:orchard`. Preserve the coordinates and distinguish published
  release versions from development snapshots.

## Development workflow

- Read the relevant implementation and tests before changing behavior.
  Keep the library small and prefer Java's standard library where appropriate.
- Use Maven to manage dependencies and plugin versions. Keep the Java baseline
  consistent in the POM, CI configuration, and README.
- Follow existing Java conventions and use readable names, clear types, and
  focused methods. Keep changes within the requested scope.
- Preserve public signatures, exception behavior, and compatibility for
  existing callers unless the requested change requires a deliberate change.
  Update relevant documentation and tests when behavior changes.
- Add focused regression tests for correctness changes. Treat existing tests
  as a record of behavior and update expectations deliberately when fixing bugs.
- Keep generated files, build outputs, credentials, and local Maven settings
  out of commits.

## CIDR handling

- CIDR containment is a network-prefix comparison. Pay attention to inclusive
  range boundaries, unsigned address arithmetic, and masking of host bits.
- When changing address handling, test both IPv4 and IPv6, minimum and maximum
  prefix lengths, adjacent networks, host-bit inputs, and mixed address families.
  Use RFC 4632 and RFC 4291 as references for IPv4 and IPv6 prefix semantics.
- Preserve the documented distinction between the parsed input address returned
  by `getAddress()` and the prefix length returned by `getMask()`.
- Validate parsing and error cases explicitly, including malformed CIDR strings,
  invalid prefix lengths, and null inputs. Consider how changes to
  `InetAddress` parsing affect hostname resolution and address families.

## Verification

Use a Java 21 or later JDK and Maven 3.9 or later to validate changes:

```bash
mvn -B verify
```

For focused iteration, run the CIDR test class:

```bash
mvn -B -Dtest=CIDRTest test
```

- Verify tests, compilation, Checkstyle, and packaging before completing
  changes. Run the full verification command after targeted checks.
- CI executes Maven verification across the supported Java matrix on pushes
  to master and pull requests. Keep the matrix consistent with the minimum
  Java version.
- Review the relevant diff and `git diff --check`. Report verification results
  and any limitations.
- The Release workflow verifies version tags, signs artifacts, publishes to
  Maven Central and creates GitHub Releases. Follow the README release
  instructions, use the `maven-central` environment for credentials, and
  keep the POM version and release tag identical.
- Publish artifacts, sign releases, create tags, commit, or push only when
  requested.

## Maintaining agent instructions

This file is the shared repository guidance. Keep tool-specific instruction
files focused on loading or referring to these guidelines so that assistants
receive consistent instructions.
