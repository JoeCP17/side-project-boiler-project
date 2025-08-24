plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "side-project-boiler-project"
include("side-project-application")
include("side-project-api")
include("side-project-infrastructure")
include("side-project-domain")
include("side-project-infrastructure:project-social")
findProject(":side-project-infrastructure:project-social")?.name = "project-social"
include("side-project-infrastructure:project-jpa")
findProject(":side-project-infrastructure:project-jpa")?.name = "project-jpa"
