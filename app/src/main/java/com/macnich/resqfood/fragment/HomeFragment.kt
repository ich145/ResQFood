package com.macnich.resqfood.fragment


import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.R
import com.macnich.resqfood.adapter.FoodAdapter
import android.widget.Toast
import com.macnich.resqfood.helper.ApiHelper
import com.macnich.resqfood.model.Food

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {
    private lateinit var foodList: ArrayList<Food>
    private lateinit var foodAdapter: FoodAdapter
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
    override fun onResume() {
        super.onResume()
        loadFoods()
    }
    private fun loadFoods() {
        val apiHelper = ApiHelper(requireContext())

        apiHelper.getFoods(
            { response ->
                if (response.getString("result") == "SUCCESS") {
                    val foods = apiHelper.parseFoods(response)

                    Log.d("ResQFood", "Jumlah makanan dari API: ${foods.size}")

                    foodList.clear()
                    foodList.addAll(foods.take(4))

                    foodAdapter.notifyDataSetChanged()

                    Log.d("ResQFood", "Jumlah item adapter: ${foodAdapter.itemCount}")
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

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerFood = view.findViewById<RecyclerView>(R.id.recyclerFood)

        foodList = arrayListOf()
        foodAdapter = FoodAdapter(foodList, requireActivity())

        recyclerFood.layoutManager = LinearLayoutManager(requireContext())
        recyclerFood.adapter = foodAdapter
        recyclerFood.isNestedScrollingEnabled = false
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HomeFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }
}