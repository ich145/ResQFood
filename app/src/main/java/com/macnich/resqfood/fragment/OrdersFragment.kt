package com.macnich.resqfood.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.macnich.resqfood.R
import com.macnich.resqfood.adapter.OrderAdapter
import com.macnich.resqfood.helper.ApiHelper
import com.macnich.resqfood.model.Order
import org.json.JSONObject
import android.widget.TextView

class OrdersFragment : Fragment() {

    private val orderList = ArrayList<Order>()
    private lateinit var orderAdapter: OrderAdapter
    private lateinit var txtEmptyOrders: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_orders, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rvOrders = view.findViewById<RecyclerView>(R.id.recViewOrders)
        txtEmptyOrders = view.findViewById(R.id.txtEmptyOrders)
        orderAdapter = OrderAdapter(orderList)
        rvOrders.layoutManager = LinearLayoutManager(requireContext())
        rvOrders.adapter = orderAdapter

    }
    override fun onResume() {
        super.onResume()
        loadOrders()
    }

    private fun loadOrders() {
        val sharedPreferences = requireActivity()
            .getSharedPreferences("ResQFoodSession", android.content.Context.MODE_PRIVATE)

        val userId = sharedPreferences.getInt("user_id", -1)

        val q = Volley.newRequestQueue(requireContext())
        val url = ApiHelper.BASE_URL + "get_orders.php?user_id=$userId"

        val stringRequest = StringRequest(Request.Method.GET, url,
            Response.Listener {
                if (!isAdded) return@Listener

                val json = JSONObject(it)
                if (json.getString("result") == "SUCCESS") {
                    val data = json.getJSONArray("data")
                    orderList.clear()
                    for (i in 0 until data.length()) {
                        val item = data.getJSONObject(i)
                        orderList.add(
                            Order(
                                id = item.getInt("id"),
                                foodName = item.getString("food_name"),
                                merchantName = if (item.isNull("merchant_name")) "-" else item.getString("merchant_name"),
                                quantity = item.getInt("quantity"),
                                totalPrice = item.getInt("total_price"),
                                pickupTime = if (item.isNull("pickup_time")) "-" else item.getString("pickup_time"),
                                status = item.getString("status")
                            )
                        )
                    }
                    orderAdapter.notifyDataSetChanged()
                    if (orderList.isEmpty()) {
                        txtEmptyOrders.visibility = View.VISIBLE
                    } else {
                        txtEmptyOrders.visibility = View.GONE
                    }
                } else {
                    Toast.makeText(requireContext(), json.getString("message"), Toast.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener {
                if (!isAdded) return@ErrorListener
                Toast.makeText(requireContext(), "Error: ${it.message}", Toast.LENGTH_LONG).show()
            }
        )
        q.add(stringRequest)
    }
}