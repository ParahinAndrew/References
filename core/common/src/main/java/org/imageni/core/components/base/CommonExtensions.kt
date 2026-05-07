package org.imageni.core.components.base

import android.util.Patterns

fun String.isValidEmail(): Boolean = Patterns.EMAIL_ADDRESS.matcher(this).matches()

fun String.isValidPassword(): Boolean =
    length >= 6 && any { it.isLetter() } && any { it.isDigit() }