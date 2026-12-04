import net.labymod.labygradle.common.extension.LabyModAnnotationProcessorExtension.ReferenceType

plugins {
    id("io.freefair.lombok") version "9.2.0"
}

dependencies {
    labyProcessor()
    labyApi("api")

    addonMavenDependency("org.mcpk.protocol:client-common:0.1.0")

    api("org.jspecify:jspecify:1.0.0")
}

labyModAnnotationProcessor {
    referenceType = ReferenceType.DEFAULT
}
