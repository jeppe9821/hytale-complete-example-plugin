# hytale-complete-example-plugin

Complete example plugin for Hytale with a properly configured Maven setup and practical usage examples.

## Prerequisites

Before you begin, make sure you have:

- JDK 24
- Apache Maven
- The Hytale server JAR (downloaded using your Hytale server downloader)

Verify installations:

    java -version
    mvn -version

---

## Getting Started

Clone the repository:

    git clone https://github.com/jeppe9821/hytale-complete-example-plugin
    cd hytale-complete-example-plugin

---

## Installing the Hytale Server JAR into Maven

The dependency

    com.hypixel.hytale:hytale-server:1.0-SNAPSHOT

is not available in Maven Central and must be installed manually into your local Maven repository.

Step 1 — Locate the JAR

Make sure you have:

    hytale-server-1.0-SNAPSHOT.jar

Step 2 — Install it to local maven directory

Windows (PowerShell):

    mvn install:install-file `
      -Dfile=C:\path\to\hytale-server-1.0-SNAPSHOT.jar `
      -DgroupId=com.hypixel.hytale `
      -DartifactId=hytale-server `
      -Dversion=1.0-SNAPSHOT `
      -Dpackaging=jar

This will install the artifact into:

    ~/.m2/repository/com/hypixel/hytale/hytale-server/1.0-SNAPSHOT/

---

## Building the Project

After installing the dependency, build the project:

    mvn clean install

If you are using an IDE:

- Reload or refresh Maven dependencies via pom.xml
- Reimport the project if necessary

The project should now build successfully.

