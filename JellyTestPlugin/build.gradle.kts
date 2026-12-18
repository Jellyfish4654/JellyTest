val pluginNamespace = "com.jellyfishbbhs.jellytestplugin"
val pluginVersion = "0.0.1"




plugins {
    id("dev.frozenmilk.android-library") version "12.0.0-1.2.2"
    id("com.bylazar.svelte-assets")
    id("dev.frozenmilk.publish") version "0.1.0"
    id("dev.frozenmilk.doc") version "0.1.0"
    id("dev.frozenmilk.build-meta-data") version "0.1.0"
    signing
}

android.namespace = pluginNamespace

svelteAssets {
    assetsPath = assetPathForPlugin(pluginNamespace)
}

afterEvaluate {
    version = pluginVersion
}

meta {
    packagePath = pluginNamespace
    name = "JellyTestPlugin"
    registerField("name", "String", "\"$pluginNamespace\"")
    registerField("clean", "Boolean") { "${dairyPublishing.clean}" }
    registerField("gitRef", "String") { "\"${dairyPublishing.gitRef}\"" }
    registerField("snapshot", "Boolean") { "${dairyPublishing.snapshot}" }
    registerField("version", "String") { "\"$version\"" }
}

ftc {
    kotlin()
    sdk {
        compileOnly(RobotCore)
        compileOnly(FtcCommon)
        compileOnly(RobotServer)
    }
    dairy {
        implementation(Sloth)
    }
}

dependencies {
    implementation("com.bylazar:panels:1.0.9")
    implementation(project(":JellyTest"))
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])

                groupId = pluginNamespace.substringBeforeLast('.')
                version = pluginVersion
                artifactId = pluginNamespace.substringAfterLast('.')

                artifact(dairyDoc.dokkaHtmlJar)
                artifact(dairyDoc.dokkaJavadocJar)

                pom {
                    description.set("Panels Jelly Test Plugin")
                    name.set("Panels Jelly Test")
                    url.set("https://jellyfishbbhs.com/")

                    developers {
                        developer {
                            id.set("jellyfish")
                            name.set("Jellileo")
                            email.set("bbhsrobotics4654@gmail.com")
                        }
                    }
                }
            }
        }
        repositories {
                if(System.getenv("JELLYTEST_GITHUB_PUBLISH") == "TRUE"){
                    maven(){
                        //this is stupid, but it's how it'll publish to github on my machine
                        url = uri(layout.buildDirectory.dir("../../../jellyfish-maven/releases"))
                    }
                }
                mavenLocal()
            }
        }


    signing {
        sign(publishing.publications["release"])
    }
}