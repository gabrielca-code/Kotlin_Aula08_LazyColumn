package com.example.aula08

data class UserProfile(
    val nome: String,
    val status: Boolean,
    val drawableId: Int
)

val userProfileList = arrayListOf(
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = false, drawableId = R.drawable.profile_picture2),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture),
    UserProfile(nome = "John", status = true, drawableId = R.drawable.profile_picture)
)
