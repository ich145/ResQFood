package com.macnich.resqfood.activity

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.macnich.resqfood.databinding.ActivityReservationBinding
import com.macnich.resqfood.helper.ApiHelper
import org.json.JSONObject
import java.text.NumberFormat
import java.util.Locale

class ReservationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReservationBinding

    private var foodId = -1
    private var unitPrice = 0
    private var stock = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityReservationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Baca data dari FoodDetailActivity
        foodId = intent.getIntExtra("foodId", -1)
        if (foodId == -1) {
            Toast.makeText(this, "Data makanan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        unitPrice = intent.getIntExtra("foodPrice", 0)
        stock = intent.getIntExtra("foodStock", 0)
        val pickupStart = intent.getStringExtra("pickupStart") ?: "19:00"
        val pickupEnd = intent.getStringExtra("pickupEnd") ?: "21:00"

        // 2. Ringkasan
        binding.txtFoodName.text = intent.getStringExtra("foodName")
        binding.txtMerchant.text = intent.getStringExtra("merchantName")
        binding.txtUnitPrice.text = "${formatRupiah(unitPrice)} / porsi"

        // 3. Spinner jam pengambilan
        val slots = buildPickupSlots(pickupStart, pickupEnd)
        binding.spinPickupTime.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, slots)

        // 4. Total berubah saat jumlah diketik
        updateTotal()
        binding.inputQuantity.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateTotal()
            }
        })

        // 5. Tombol
        binding.btnCancel.setOnClickListener { finish() }
        binding.btnConfirm.setOnClickListener {
            if (validateQuantity()) {
                submitOrder()
            }
        }
    }

    private fun getQuantity(): Int {
        return binding.inputQuantity.text.toString().toIntOrNull() ?: 0
    }

    private fun updateTotal() {
        val total = unitPrice * getQuantity()
        binding.txtTotal.text = "Total: ${formatRupiah(total)}"
    }

    private fun validateQuantity(): Boolean {
        val quantity = getQuantity()
        return when {
            quantity <= 0 -> {
                binding.layoutQuantity.error = "Jumlah minimal 1"
                false
            }
            quantity > stock -> {
                binding.layoutQuantity.error = "Stok hanya tersisa $stock"
                false
            }
            else -> {
                binding.layoutQuantity.error = null
                true
            }
        }
    }

    // "20:00" sampai "21:30" -> ["20:00 - 20:30", "20:30 - 21:00", "21:00 - 21:30"]
    private fun buildPickupSlots(start: String, end: String): ArrayList<String> {
        val slots = ArrayList<String>()
        val startMinutes = toMinutes(start)
        val endMinutes = toMinutes(end)

        var current = startMinutes
        while (current + 30 <= endMinutes) {
            slots.add("${toTimeText(current)} - ${toTimeText(current + 30)}")
            current += 30
        }
        if (slots.isEmpty()) {
            slots.add("$start - $end")
        }
        return slots
    }

    private fun toMinutes(time: String): Int {
        val parts = time.split(":")
        return parts[0].toInt() * 60 + parts[1].toInt()
    }

    private fun toTimeText(minutes: Int): String {
        return String.format("%02d:%02d", minutes / 60, minutes % 60)
    }

    private fun submitOrder() {
        val quantity = getQuantity()
        val pickupTime = binding.spinPickupTime.selectedItem.toString()
        val sharedPreferences = getSharedPreferences("ResQFoodSession", MODE_PRIVATE)
        val userId = sharedPreferences.getInt("user_id", -1)

        binding.btnConfirm.isEnabled = false  // cegah klik ganda

        val q = Volley.newRequestQueue(this)
        val url = ApiHelper.BASE_URL + "create_order.php"

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            Response.Listener { response ->
                val json = JSONObject(response)
                if (json.getString("result") == "SUCCESS") {
                    Toast.makeText(this, "Reservasi berhasil!", Toast.LENGTH_LONG).show()
                    finish()
                } else {
                    Toast.makeText(this, json.getString("message"), Toast.LENGTH_LONG).show()
                    binding.btnConfirm.isEnabled = true
                }
            },
            Response.ErrorListener { error ->
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                binding.btnConfirm.isEnabled = true
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf(
                    "food_id" to foodId.toString(),
                    "quantity" to quantity.toString(),
                    "pickup_time" to pickupTime,
                    "user_id" to userId.toString()
                )
            }
        }
        q.add(stringRequest)
    }

    private fun formatRupiah(number: Int): String {
        val format = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        format.maximumFractionDigits = 0
        return format.format(number)
    }
}