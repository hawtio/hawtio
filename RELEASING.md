## Release Guide

The following walks through how we make a release.

- [Before releasing](#before-releasing)
- [Releasing](#releasing)
- [After releasing](#after-releasing)

### Before releasing

Get in touch with the [community](https://hawt.io/community/) and let folks know you are about to cut a release.

Also, pull the main branch and make sure things build locally fine first.

#### Sonatype OSSRH Account

Hawtio relies on [Sonatype Maven Central Repository Hosting](https://central.sonatype.org/) for releasing, so you need to have an account and be given the access right to the project.

If you haven't got it yet, follow this guide to acquire it:
<https://central.sonatype.org/register/central-portal/>

Once you get the account, set up your default Maven settings (`$HOME/.m2/settings.xml`) with the Sonatype credentials and GPG passphrase to use for releasing:

```xml
    <servers>
        <server>
            <id>central</id>
            <username>myuser</username>
            <password>mypassword</password>
        </server>
    </servers>

    <profiles>
        <profile>
            <id>release</id>
            <properties>
                <gpg.passphrase>mypassphrase</gpg.passphrase>
            </properties>
        </profile>
    </profiles>
```

### Releasing

Prepare release:

```console
mvn release:prepare -Prelease
```

Then perform release:

```console
mvn release:perform -Prelease
```

### After releasing

#### Bump versions of the modules outside the release

`mvn release:prepare` only updates the modules included in the release build. The modules in the `examples` and `e2e` profiles (`examples/**` and `tests/**`) are not included, and neither are the versions hard-coded in non-POM files (e.g. READMEs, a Dockerfile and the Quarkus deployment tests). They still refer to the old development version (e.g. `5.4-SNAPSHOT`), so update them to the next development version (e.g. `5.5-SNAPSHOT`):

```console
grep -rIl "5\.4-SNAPSHOT" examples tests platforms/quarkus/deployment/src/test \
  --exclude-dir=node_modules --exclude-dir=target \
  | xargs sed -i 's/5\.4-SNAPSHOT/5.5-SNAPSHOT/g'
```

On macOS with BSD `sed`, use `sed -i ''` instead of `sed -i`.

Then verify that all the modules are resolved, and commit the change:

```console
mvn -o -q -Pexamples,e2e validate
git commit -am "fix(e2e): update tests and examples to 5.5-SNAPSHOT"
```

#### Update the released version in the docs and JBang

Once the release is available on Maven Central, update the references to the latest released version (e.g. `5.3.0` to `5.4.0`) in the following files and commit the change:

- `README.md`: the Maven dependency examples and the links to the examples (`tree/hawtio-5.4.0/examples/...`)
- `hawtio-jbang/src/main/jbang/main/HawtioJBang.java` and `hawtio-jbang/dist/HawtioJBang.java`: the default `hawtio.jbang.version` in `//DEPS`

```console
grep -n "5\.3\.0" README.md
grep -n "hawtio.jbang.version" hawtio-jbang/src/main/jbang/main/HawtioJBang.java hawtio-jbang/dist/HawtioJBang.java
```

#### GitHub release

Go to [GitHub releases page](https://github.com/hawtio/hawtio/releases) and draft a new release based on the tag you have just released (e.g. `hawtio-4.5.0`) with release notes. Upload and attach the following artifacts to the release notes:

- **hawtio-war**
  - hawtio-war-4.x.x.war
  - hawtio-war-4.x.x.war.asc
  - hawtio-war-4.x.x.war.md5
  - hawtio-war-4.x.x.war.sha1
  - hawtio-war-4.x.x.war.sha256
  - hawtio-war-4.x.x.war.sha512
- **hawtio-war-minimal**
  - hawtio-war-minimal-4.x.x.war
  - hawtio-war-minimal-4.x.x.war.asc
  - hawtio-war-minimal-4.x.x.war.md5
  - hawtio-war-minimal-4.x.x.war.sha1
  - hawtio-war-minimal-4.x.x.war.sha256
  - hawtio-war-minimal-4.x.x.war.sha512
- **hawtio-default**
  - hawtio-default-4.x.x.war
  - hawtio-default-4.x.x.war.asc
  - hawtio-default-4.x.x.war.md5
  - hawtio-default-4.x.x.war.sha1
  - hawtio-default-4.x.x.war.sha256
  - hawtio-default-4.x.x.war.sha512

Then publish it.

Finally, let the community know the release!
