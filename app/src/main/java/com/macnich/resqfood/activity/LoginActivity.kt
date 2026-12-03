package com.macnich.resqfood.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.macnich.resqfood.databinding.ActivityLoginBinding
import android.content.Intent
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPreferences = getSharedPreferences("ResQFoodSession", MODE_PRIVATE)

        if (sharedPreferences.getBoolean("is_login", false)) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        binding.txtGoRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.inputEmail.text.toString().trim()
            val password = binding.inputPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan password wajib diisi", Toast.LENGTH_SHORT).show()
            } else {
                val url = "http://10.0.2.2/resqfood-api/login.php"
                val queue = Volley.newRequestQueue(this)

                val stringRequest = object : StringRequest(
                    Request.Method.POST,
                    url,
                    Response.Listener { response ->
                        try {
                            val jsonResponse = JSONObject(response)

                            if (jsonResponse.getString("result") == "SUCCESS") {
                                val data = jsonResponse.getJSONObject("data")

                                val sharedPreferences = getSharedPreferences(
                                    "ResQFoodSession",
                                    MODE_PRIVATE
                                )

                                sharedPreferences.edit()
                                    .putInt("user_id", data.getInt("id"))
                                    .putString("user_name", data.getString("name"))
                                    .putString("user_email", data.getString("email"))
                                    .putBoolean("is_login", true)
                                    .apply()

                                val intent = Intent(this, MainActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                Toast.makeText(
                                    this,
                                    jsonResponse.getString("message"),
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
                    Response.ErrorListener { error ->
                        Toast.makeText(
                            this,
                            "Error: ${error.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                ) {
                    override fun getParams(): MutableMap<String, String> {
                        val params = HashMap<String, String>()

                        params["email"] = email
                        params["password"] = password

                        return params
                    }
                }

                queue.add(stringRequest)
            }
        }
    }
}
