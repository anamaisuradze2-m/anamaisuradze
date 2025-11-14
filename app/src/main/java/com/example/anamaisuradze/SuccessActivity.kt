package com.example.anamaisuradze


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.anamaisuradze.databinding.ActivitySuccessBinding

class SuccessActivity : AppCompatActivity() {

    lateinit var binding: ActivitySuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.paymentText.text = "Payment Successful!"
    }
}
