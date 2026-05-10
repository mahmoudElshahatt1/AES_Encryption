package com.shahtott.aes_encryption

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shahtott.aes_encryption.databinding.ActivityMainBinding
import com.shahtott.aes_encryption.utils.AESCryptUtil

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnEncrypt.setOnClickListener {
            binding.txResult.text = AESCryptUtil.encrypt(binding.edInput.text.toString())
        }

        binding.btnDecrypt.setOnClickListener {
            binding.txResult.text = AESCryptUtil.decrypt(binding.edInput.text.toString())
        }
    }
}