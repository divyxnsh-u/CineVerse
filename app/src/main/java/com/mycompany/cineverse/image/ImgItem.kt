package com.mycompany.cineverse.image

data class ImgItem(
    val id: Int,
    val main: Boolean,
    val resolutions: Resolutions,
    val type: String
)