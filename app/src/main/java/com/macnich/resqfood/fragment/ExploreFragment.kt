package com.macnich.resqfood.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.R
import com.macnich.resqfood.adapter.FoodAdapter
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import com.macnich.resqfood.model.Food
import android.widget.RadioGroup
import android.widget.CheckBox

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

/**
 * A simple [Fragment] subclass.
 * Use the [ExploreFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ExploreFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private lateinit var foodList: ArrayList<Food>
    private lateinit var foodAdapter: FoodAdapter
    private var selectedCategory = "Semua"
    private var stokTersediaOnly = false
    private var allFoods = ArrayList<Food>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_explore, container, false)
    }
    override fun onResume() {
        super.onResume()
        loadFoods()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerFood = view.findViewById<RecyclerView>(R.id.recViewFoods)

        foodList = arrayListOf()
        foodAdapter = FoodAdapter(foodList, requireActivity())

        recyclerFood.layoutManager = LinearLayoutManager(requireContext())
        recyclerFood.adapter = foodAdapter

        val radioGroup = view.findViewById<RadioGroup>(R.id.radioGroupCategory)
        val cbCekStok = view.findViewById<CheckBox>(R.id.cbCekStok)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->

            selectedCategory = when (checkedId) {
                R.id.rdoAll -> "Semua"
                R.id.rdoFood -> "Makanan"
                R.id.rdoDrink -> "Minuman"
                else -> "Semua"
            }

            filterFoods()
        }

        cbCekStok.setOnCheckedChangeListener { _, isChecked ->
            stokTersediaOnly = isChecked
            filterFoods()
        }
    }
    private fun filterFoods() {
        val filteredFoods = allFoods.filter { food ->

            val categoryMatch = when (selectedCategory) {
                "Makanan" -> food.category == "Makanan"

                "Minuman" -> food.category == "Minuman"

                else -> true
            }

            val stokMatch = !stokTersediaOnly || food.quantity > 0

            categoryMatch && stokMatch
        }

        foodList.clear()
        foodList.addAll(filteredFoods)
        foodAdapter.notifyDataSetChanged()
    }

    private fun loadFoods() {
        val url = "http://10.0.2.2/resqfood-api/get_foods.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)

                    if (jsonObject.getString("result") == "SUCCESS") {
                        val data = jsonObject.getJSONArray("data")
                        val foods = ArrayList<Food>()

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

                            foods.add(food)
                        }

                        allFoods.clear()
                        allFoods.addAll(foods)

                        filterFoods()

                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Gagal mengambil data makanan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal membaca data: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            { error ->
                Toast.makeText(
                    requireContext(),
                    "Error: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        queue.add(stringRequest)
    }


    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ExploreFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ExploreFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }
}