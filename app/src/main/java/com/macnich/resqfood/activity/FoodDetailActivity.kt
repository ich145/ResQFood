package com.macnich.resqfood.activity

import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.macnich.resqfood.databinding.ActivityFoodDetailBinding
import com.macnich.resqfood.model.Food
import com.squareup.picasso.Picasso
import org.json.JSONObject
import java.text.NumberFormat
import java.util.Locale

class FoodDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailBinding
    private var foodId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFoodDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        foodId = intent.getIntExtra("foodId", -1)

        if (foodId == -1) {
            Toast.makeText(this, "ID makanan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
    }

    override fun onResume() {
        super.onResume()
        loadFoodDetail()
    }

    private fun loadFoodDetail() {
        val url = "http://10.0.2.2/resqfood-api/get_food_detail.php?id=$foodId"
        val queue = Volley.newRequestQueue(this)

        val stringRequest = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)

                    if (jsonObject.getString("result") == "SUCCESS") {

                        val item = jsonObject.getJSONObject("data")

                        val food = Food(
                            id = item.getInt("id"),
                            name = item.getString("name"),
                            description = item.getString("description"),
                            category = item.getString("category"),
                            price = item.getInt("discount_price"),
                            originalPrice = item.getInt("original_price"),
                            quantity = item.getInt("stock"),
                            pickupStart = item.getString("pickup_start"),
                            pickupEnd = item.getString("pickup_end"),
                            imageUrl = item.getString("image_url"),
                            merchantName = item.getString("merchant_name"),
                            location = item.getString("merchant_address")
                        )

                        val formattedPrice = formatRupiah(food.price)
                        val formattedOriginalPrice = formatRupiah(food.originalPrice)

                        binding.apply {
                            if (food.imageUrl.isNotEmpty()) {
                                Picasso.get()
                                    .load(food.imageUrl)
                                    .into(imgFoodDetail)
                            } else {
                                imgFoodDetail.setImageDrawable(null)
                            }

                            txtFoodName.text = food.name
                            txtFoodDescription.text = food.description
                            txtFoodCategory.text = food.category
                            txtMerchantName.text = food.merchantName
                            txtMerchantAddress.text = food.location
                            txtFoodPrice.text = formattedPrice
                            txtFoodOriginalPrice.text = formattedOriginalPrice
                            txtFoodQuantity.text = "${food.quantity} items available"
                            txtPickupTime.text =
                                "Pickup Time: ${food.pickupStart} - ${food.pickupEnd}"

                            txtFoodOriginalPrice.paintFlags =
                                txtFoodOriginalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

                            btnReserve.isEnabled = food.quantity > 0

                            btnReserve.setOnClickListener {
                                val reserveIntent = Intent(
                                    this@FoodDetailActivity,
                                    ReservationActivity::class.java
                                )
                                reserveIntent.putExtra("foodId", food.id)
                                reserveIntent.putExtra("foodName", food.name)
                                reserveIntent.putExtra("merchantName", food.merchantName)
                                reserveIntent.putExtra("foodPrice", food.price)
                                reserveIntent.putExtra("foodStock", food.quantity)
                                reserveIntent.putExtra("pickupStart", food.pickupStart)
                                reserveIntent.putExtra("pickupEnd", food.pickupEnd)
                                startActivity(reserveIntent)
                            }

                            btnShare.setOnClickListener {
                                val shareText = """
                                    Check out this food on ResQFood!

                                    ${food.name}
                                    ${food.description}
                                    Price: $formattedPrice
                                """.trimIndent()

                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, shareText)
                                }

                                startActivity(
                                    Intent.createChooser(shareIntent, "Share Food")
                                )
                            }

                            btnLocation.setOnClickListener {
                                if (food.location.isNotEmpty()) {
                                    val mapUri = Uri.parse(
                                        "geo:0,0?q=${Uri.encode(food.location)}"
                                    )

                                    val mapIntent = Intent(
                                        Intent.ACTION_VIEW,
                                        mapUri
                                    )

                                    startActivity(mapIntent)
                                }
                            }
                        }

                    } else {
                        Toast.makeText(
                            this,
                            "Gagal mengambil detail makanan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Gagal membaca data: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            { error ->
                Toast.makeText(
                    this,
                    "Error: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        queue.add(stringRequest)
    }

    private fun formatRupiah(number: Int): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        numberFormat.maximumFractionDigits = 0

        return numberFormat.format(number)
    }
}
