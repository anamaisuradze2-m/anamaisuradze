package com.example.anamaisuradze

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.anamaisuradze.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {

    lateinit var binding: ActivityProductBinding
    private val productPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.addToCartBtn.setOnClickListener {
            val intent = Intent(this@ProductActivity, MyCartActivity::class.java)
            intent.putExtra("product_price", productPrice)
            startActivity(intent)
        }
    }}