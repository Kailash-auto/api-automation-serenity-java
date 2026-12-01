# api-automation-serenity-java
api automation using serenity java
# Skipping & Filtering JUnit 5 Tags in Serenity BDD (Maven)

## 1. Skip Specific Tags During Test Execution
Use Maven Surefire/Failsafe's `-DexcludedGroups` flag to prevent tests with specific `@Tag` annotations from running (and from appearing in the generated Serenity report).

> **Note:** Tag names in `-DexcludedGroups` are **case-sensitive** and must match the exact casing in `@Tag("...")`.

### Common CLI Commands

* **Skip a single tag:**
  ```bash
  mvn clean verify -DexcludedGroups="Login"
  mvn clean test serenity:aggregate
  mvn clean verify -DexcludedGroups="Login,regression"
  mvn clean verify -Dgroups="smoke" -DexcludedGroups="Login"
  mvn clean verify -Dgroups="smoke"
  
### Make Tag Exclusion Permanent in pom.xml
To skip a tag by default without passing CLI flags, configure <excludedGroups> inside maven-failsafe-plugin (or maven-surefire-plugin):
<plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-failsafe-plugin</artifactId>
          <configuration>
              <excludedGroups>Login</excludedGroups>
          </configuration>
</plugin>