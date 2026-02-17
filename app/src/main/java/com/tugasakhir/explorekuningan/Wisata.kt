package com.tugasakhir.explorekuningan

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Wisata(
    val name: String,
    val category: String,
    val shortDescription: String,
    val fullDescription: String,
    val imageRes: Int,
    val secondaryImageRes: Int = 0,
    val secondaryDescription: String = ""
) : Parcelable