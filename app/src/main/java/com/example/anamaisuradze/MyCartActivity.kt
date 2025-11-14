package com.example.anamaisuradze



import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.anamaisuradze.databinding.ActivityMyCartBinding

class MyCartActivity : AppCompatActivity() {

    lateinit var binding: ActivityMyCartBinding
    private var quantity = 1
    private var price = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        price = intent.getIntExtra("product_price", 0)
        updateTotal()

        binding.plusBtn.setOnClickListener {
            quantity++
            updateTotal()
        }

        binding.minusBtn.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateTotal()
            }
        }

        binding.placeOrderBtn.setOnClickListener {
            val intent = Intent(this@MyCartActivity, SuccessActivity::class.java)
            startActivity(intent)
        }

        binding.back.setOnClickListener {
            finish() // უკან ProductActivity‑ზე
        }
    }

    private fun updateTotal() {
        binding.quantityText.text = quantity.toString()
        binding.productPrice.text = "$$price"
        val total = price * quantity
        binding.dollar.text = "Total: $${total}"
    }
}
