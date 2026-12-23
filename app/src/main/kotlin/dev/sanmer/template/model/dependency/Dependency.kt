package dev.sanmer.template.model.dependency

import kotlinx.serialization.Serializable

@Serializable
data class Dependency(
    val groupId: String,
    val artifactId: String,
    val version: String,
    val name: String = "",
    val spdxLicenses: Set<Spdx> = emptySet(),
    val unknownLicenses: Set<Unknown> = emptySet(),
    val scm: Scm = Scm()
) {
    @Serializable
    data class Spdx(
        val identifier: String,
        val name: String,
        val url: String
    )

    @Serializable
    data class Unknown(
        val name: String,
        val url: String
    )

    @Serializable
    data class Scm(
        val url: String = ""
    )
}