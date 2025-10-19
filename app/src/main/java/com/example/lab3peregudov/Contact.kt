package com.example.lab3peregudov

import android.graphics.Bitmap

data class Contact(
    val id: Long,
    val name: String,
    val email: String,
    val phone: String,
    val photo: Bitmap?
)
