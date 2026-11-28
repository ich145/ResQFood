package com.macnich.resqfood.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.R
import com.macnich.resqfood.databinding.CardOrderBinding
import com.macnich.resqfood.model.Order
import java.text.NumberFormat
import java.util.Locale

class OrderAdapter(var orderList: ArrayList<Order>) :
    RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(val binding: CardOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = CardOrderBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OrderViewHolder(binding)
    }

    override fun getItemCount(): Int = orderList.size

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]

        with(holder.binding) {
            txtOrderFood.text = order.foodName
            txtOrderMerchant.text = order.merchantName
            txtOrderDetail.text = "${order.quantity} porsi · Ambil ${order.pickupTime}"
            txtOrderTotal.text = "Total: ${formatRupiah(order.totalPrice)}"

            when (order.status) {
                "pending" -> {
                    txtStatus.text = "Menunggu"
                    txtStatus.setTextAppearance(R.style.ResQ_Status_Pending)
                }
                "ready" -> {
                    txtStatus.text = "Siap diambil"
                    txtStatus.setTextAppearance(R.style.ResQ_Status_Ready)
                }
                else -> {
                    txtStatus.text = "Selesai"
                    txtStatus.setTextAppearance(R.style.ResQ_Status_Done)
                }
            }
        }
    }

    private fun formatRupiah(number: Int): String {
        val format = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        format.maximumFractionDigits = 0
        return format.format(number)
    }
}