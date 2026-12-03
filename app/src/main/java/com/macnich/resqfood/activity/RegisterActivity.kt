package com.macnich.resqfood.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.macnich.resqfood.databinding.ActivityRegisterBinding
import android.content.Intent
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.txtGoLogin.setOnClickListener {
            finish()
        }

        binding.btnRegister.setOnClickListener {
            val name = binding.inputName.text.toString().trim()
            val email = binding.inputEmail.text.toString().trim()
            val phone = binding.inputPhone.text.toString().trim()
            val password = binding.inputPassword.text.toString()
            val confirmPassword = binding.inputConfirmPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Nama, email, dan password wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (password != confirmPassword) {
                Toast.makeText(
                    this,
                    "Konfirmasi password tidak cocok",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val url = "http://10.0.2.2/resqfood-api/register.php"
                val queue = Volley.newRequestQueue(this)

                val stringRequest = object : StringRequest(
                    Request.Method.POST,
                    url,
                    Response.Listener { response ->
                        try {
                            val jsonResponse = JSONObject(response)

                            if (jsonResponse.getString("result") == "SUCCESS") {
                                Toast.makeText(
                                    this,
                                    "Registrasi berhasil!",
                                    Toast.LENGTH_SHORT
                                ).show()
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

                        params["name"] = name
                        params["email"] = email
                        params["password"] = password
                        params["phone"] = phone

                        return params
                    }
                }

                queue.add(stringRequest)
            }
        }
    }
}
