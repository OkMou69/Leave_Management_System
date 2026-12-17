package com.example.leavesystem.model

import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom

object PasswordHasher {

    private const val SALT_LENGTH = 16

    fun hashPassword(password: String, salt: ByteArray = generateSalt()): String {
        val md = MessageDigest.getInstance("SHA-256")
        md.update(salt)
        val hashedBytes = md.digest(password.toByteArray(Charsets.UTF_8))
        val saltBase64 = Base64.encodeToString(salt, Base64.NO_WRAP)
        val hashBase64 = Base64.encodeToString(hashedBytes, Base64.NO_WRAP)
        return "$saltBase64:$hashBase64"
    }

    fun verifyPassword(inputPassword: String, storedValue: String): Boolean {
        val parts = storedValue.split(":")
        if (parts.size != 2) return false
        val salt = Base64.decode(parts[0], Base64.NO_WRAP)
        val expectedHash = parts[1]
        val computedHash = hashPassword(inputPassword, salt).split(":")[1]
        return MessageDigest.isEqual(
            expectedHash.toByteArray(Charsets.UTF_8),
            computedHash.toByteArray(Charsets.UTF_8)
        )
    }

    private fun generateSalt(): ByteArray {
        val salt = ByteArray(SALT_LENGTH)
        SecureRandom().nextBytes(salt)
        return salt
    }
}
