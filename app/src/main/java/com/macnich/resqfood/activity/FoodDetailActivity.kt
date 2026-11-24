package com.macnich.resqfood.activity

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.macnich.resqfood.databinding.ActivityFoodDetailBinding
import java.text.NumberFormat
import java.util.Locale
import android.net.Uri

class FoodDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Berikan nilai default jika data null
        val foodName = intent.getStringExtra("foodName") ?: "Unknown Food"
        val foodDescription = intent.getStringExtra("foodDescription") ?: "No description available."
        val foodPrice = intent.getIntExtra("foodPrice", 0)
        val foodOriginalPrice = intent.getIntExtra("foodOriginalPrice", 0)
        val foodQuantity = intent.getIntExtra("foodQuantity", 0)
        val foodLocation = intent.getStringExtra("foodLocation")

        // 2. Format harga ke Rupiah yang rapi (contoh: Rp15.000)
        val formattedPrice = formatRupiah(foodPrice)
        val formattedOriginalPrice = formatRupiah(foodOriginalPrice)

        binding.apply {
            txtFoodName.text = foodName
            txtFoodDescription.text = foodDescription
            txtFoodPrice.text = formattedPrice

            // Tambahkan efek coret pada harga asli
            txtFoodOriginalPrice.text = formattedOriginalPrice
            txtFoodOriginalPrice.paintFlags = txtFoodOriginalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

            txtFoodQuantity.text = "$foodQuantity items available"

            btnBack.setOnClickListener {
                finish()
            }

            btnShare.setOnClickListener {
                val shareText = """
                    Check out this food on ResQFood!

                    $foodName
                    $foodDescription
                    Price: $formattedPrice
                """.trimIndent()

                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                startActivity(Intent.createChooser(shareIntent, "Share Food"))
            }

            binding.btnLocation.setOnClickListener {
                if (foodLocation != null && foodLocation.isNotEmpty()) {
                    val mapUri = Uri.parse("geo:0,0?q=${Uri.encode(foodLocation)}")
                    val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)

                    startActivity(mapIntent)
                }
            }
        }
    }

    private fun formatRupiah(number: Int): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        numberFormat.maximumFractionDigits = 0
        return numberFormat.format(number)
    }
}