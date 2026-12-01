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
import com.macnich.resqfood.helper.ApiHelper
import com.macnich.resqfood.model.Food
import android.widget.RadioGroup
import android.widget.CheckBox

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ExploreFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ExploreFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var foodList: ArrayList<Food>
    private lateinit var foodAdapter: FoodAdapter
    private var selectedCategory = "Semua"
    private var stokTersediaOnly = false
    private var allFoods = ArrayList<Food>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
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
        val apiHelper = ApiHelper(requireContext())

        apiHelper.getFoods(
            { response ->
                if (response.getString("result") == "SUCCESS") {
                    val foods = apiHelper.parseFoods(response)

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
            },
            { error ->
                Toast.makeText(
                    requireContext(),
                    "Error: $error",
                    Toast.LENGTH_LONG
                ).show()
            }
        )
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
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}