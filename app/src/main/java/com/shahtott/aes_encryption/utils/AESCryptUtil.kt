package com.shahtott.aes_encryption.utils

import android.util.Base64.DEFAULT
import android.util.Base64.decode
import android.util.Base64.encodeToString
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

object AESCryptUtil {

    private const val AES_MODE = "AES/CBC/PKCS7Padding"
    private const val CHARSET_NAME = "UTF-8"

    private const val SECRET_KEY = "0123456789abcdef0123456789abcdef"
    private const val IV = "0123456789abcdef"

    fun encrypt(textToEncrypt: String): String {
        return try {
            val keySpec = SecretKeySpec(SECRET_KEY.toByteArray(), "AES")
            val ivSpec = IvParameterSpec(IV.toByteArray())

            val cipher = Cipher.getInstance(AES_MODE)
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec)

            val encryptedBytes = cipher.doFinal(textToEncrypt.toByteArray())
            encodeToString(encryptedBytes, DEFAULT)
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    fun decrypt(textToDecrypt: String): String {
        return try {
            val keySpec = SecretKeySpec(SECRET_KEY.toByteArray(), "AES")
            val ivSpec = IvParameterSpec(IV.toByteArray())

            val cipher = Cipher.getInstance(AES_MODE)
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec)

            val decryptedBytes = cipher.doFinal(decode(textToDecrypt, DEFAULT))
            String(decryptedBytes, charset(CHARSET_NAME))
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }
}