package com.macnich.resqfood.helper
import android.content.Context
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.android.volley.Response
import com.macnich.resqfood.model.Food
import org.json.JSONObject
import com.android.volley.toolbox.StringRequest

class ApiHelper(context: Context) {

    companion object {
        const val BASE_URL = "http://10.0.2.2/resqfood-api/"
        const val GET_FOODS = BASE_URL + "get_foods.php"
        const val GET_FOOD_DETAIL = BASE_URL + "get_food_detail.php"
        const val REGISTER = BASE_URL + "register.php"

        const val LOGIN = BASE_URL + "login.php"
    }

    private val requestQueue: RequestQueue =
        Volley.newRequestQueue(context)

    fun getFoods(
        onSuccess: (org.json.JSONObject) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = JsonObjectRequest(
            Request.Method.GET,
            GET_FOODS,
            null,
            { response ->
                onSuccess(response)
            },
            { error ->
                onError(error.message ?: "Terjadi kesalahan")
            }
        )

        requestQueue.add(request)
    }


    fun parseFoods(response: JSONObject): ArrayList<Food> {
        val foodList = ArrayList<Food>()
        val data = response.getJSONArray("data")

        for (i in 0 until data.length()) {
            val item = data.getJSONObject(i)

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

            foodList.add(food)
        }

        return foodList
    }



    fun parseFoodDetail(response: JSONObject): Food {
        val item = response.getJSONObject("data")

        return Food(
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
    }


    fun getFoodDetail(
        foodId: Int,
        onSuccess: (JSONObject) -> Unit,
        onError: (String) -> Unit
    ) {
        val url = "$GET_FOOD_DETAIL?id=$foodId"

        val request = JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                onSuccess(response)
            },
            { error ->
                onError(error.message ?: "Terjadi kesalahan")
            }
        )

        requestQueue.add(request)
    }

    fun register(
        name: String,
        email: String,
        password: String,
        phone: String,
        onSuccess: (JSONObject) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            REGISTER,
            { response ->
                val jsonResponse = JSONObject(response)
                onSuccess(jsonResponse)
            },
            { error ->
                onError(error.message ?: "Terjadi kesalahan")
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

        requestQueue.add(request)
    }
    fun login(
        email: String,
        password: String,
        onSuccess: (JSONObject) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            LOGIN,
            { response ->
                val jsonResponse = JSONObject(response)
                onSuccess(jsonResponse)
            },
            { error ->
                onError(error.message ?: "Terjadi kesalahan")
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()

                params["email"] = email
                params["password"] = password

                return params
            }
        }

        requestQueue.add(request)
    }

}