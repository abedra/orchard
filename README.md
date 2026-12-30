# Orchard [![CI](https://github.com/abedra/orchard/actions/workflows/ci.yml/badge.svg?branch=master)](https://github.com/abedra/orchard/actions/workflows/ci.yml) [![License](http://img.shields.io/:license-apache-blue.svg)](http://www.apache.org/licenses/LICENSE-2.0.html) 

A CIDR processing library for Java. Supports IPv4 and IPv6 Addresses.

Building the current source requires Java 21 or later. New builds target Java 21.

## Installation

Orchard 2.0.0 requires Java 21 or later. The earlier 1.0.0 release targets Java 11.

```xml
<dependency>
    <groupId>com.aaronbedra</groupId>
    <artifactId>orchard</artifactId>
    <version>2.0.0</version>
</dependency>
```

## Usage

```java
import com.aaronbedra.orchard.CIDR;

if (CIDR.valueOf("1.1.1.0/24").contains("1.1.1.2")) {
  // do stuff
} else {
  // do other stuff
}
```

```java
import com.aaronbedra.orchard.CIDR;

int mask = CIDR.valueOf("1.1.1.0/24").getMask();
```

## Development

Run the tests and build checks with Java 21 or later and Maven 3.9 or later:

```bash
mvn -B verify
```

## Releasing

The [Release workflow](https://github.com/abedra/orchard/actions/workflows/release.yml)
publishes to Maven Central and creates the GitHub Release.

### One-time setup

Ensure the `com.aaronbedra` namespace is available in your
[Central Portal](https://central.sonatype.com/) account, and
[generate a publishing token](https://central.sonatype.org/publish/generate-portal-token/).

In the repository's Settings > Environments, create the `maven-central`
environment. Create or use a GPG signing key and
[publish its public key](https://central.sonatype.org/publish/requirements/gpg/)
to a keyserver supported by Central. Export the ASCII-armored private key
securely into the GitHub Actions secret without displaying it:

```bash
gpg --armor --export-secret-keys YOUR_KEY_FINGERPRINT | gh secret set MAVEN_GPG_PRIVATE_KEY --repo abedra/orchard --env maven-central
```

Configure the environment with these secrets:

| Secret | Value |
| --- | --- |
| `CENTRAL_USERNAME` | Central Portal token username |
| `CENTRAL_PASSWORD` | Central Portal token password |
| `MAVEN_GPG_PRIVATE_KEY` | ASCII-armored GPG private key |
| `MAVEN_GPG_PASSPHRASE` | Passphrase for the signing key |

Keep the token and signing key in GitHub's secret store.

### Publish a release

Set the project version and SCM tag in `pom.xml` to the release version. Update
the README dependency example and Java compatibility information as appropriate.
Commit and push the release preparation on master, and confirm the CI build
passes. Then create and push the matching tag, for example:

```bash
git tag -a 2.0.0 -m "Orchard 2.0.0"
git push origin 2.0.0
```

The tag must match the Maven version exactly. The workflow verifies the
project on Java 21, signs the JAR, sources, Javadoc and POM, waits for Maven
Central publication, and creates a GitHub Release with generated release notes
and a link to the published artifacts. The release workflow receives signing
and Central credentials only in the publishing job.

Maven Central releases are immutable. If Maven Central publication succeeds but
the GitHub Release creation fails, rerun only the failed GitHub job. After
publication, advance the POM to the next development snapshot and restore
the SCM tag to `HEAD` on master.

For a verification-only run, launch the Release workflow manually with
`publish` unchecked (the default). A manual publishing run requires selecting
an existing release tag and enabling `publish`.
