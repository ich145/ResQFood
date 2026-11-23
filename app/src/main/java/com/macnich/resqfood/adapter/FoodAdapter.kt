package com.macnich.resqfood.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.databinding.ItemFoodBinding
import com.macnich.resqfood.model.Food

class FoodAdapter(val foodList: ArrayList<Food>) :
    RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FoodViewHolder {

        val binding = ItemFoodBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FoodViewHolder,
        position: Int
    ) {

        val food = foodList[position]

        with(holder.binding) {
            txtFoodName.text = food.name
            txtFoodDescription.text = food.description
            txtFoodPrice.text = "Rp${food.price}"
            txtFoodOriginalPrice.text = "Rp${food.originalPrice}"
            txtFoodQuantity.text = "${food.quantity} items available"
        }
    }

    override fun getItemCount() = foodList.size

    class FoodViewHolder(val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root)
}