package com.macnich.resqfood.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.R
import com.macnich.resqfood.adapter.FoodAdapter
import com.macnich.resqfood.model.Food

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {
    // TODO: Rename and change types of parameters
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

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerFood = view.findViewById<RecyclerView>(R.id.recyclerFood)
        val foodList = arrayListOf(
            Food(
                1,
                "Chicken Rice",
                "Delicious chicken rice",
                15000,
                25000,
                5,
                "",
                "Jl. 1Raya Kalirungkut, Surabaya"
            ),

            Food(
                2,
                "Beef Burger",
                "Juicy beef burger",
                18000,
                30000,
                3,
                "",
                "Jl. 2Raya Kalirungkut, Surabaya"
            ),

            Food(
                3,
                "Fried Rice",
                "Special fried rice",
                12000,
                20000,
                4,
                "",
                "Jl. 3Raya Kalirungkut, Surabaya"
            )
        )

        val foodAdapter = FoodAdapter(foodList, requireActivity())

        recyclerFood.layoutManager = LinearLayoutManager(requireContext())

        recyclerFood.adapter = foodAdapter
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