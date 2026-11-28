
package com.macnich.resqfood.adapter
import com.squareup.picasso.Picasso

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.macnich.resqfood.activity.FoodDetailActivity
import com.macnich.resqfood.databinding.ItemFoodBinding
import com.macnich.resqfood.model.Food
import android.graphics.Paint

class FoodAdapter(
    var foodList: ArrayList<Food>,
    val activity: Activity
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    class FoodViewHolder(val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FoodViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return foodList.size
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {

        val food = foodList[position]

        with(holder.binding) {

            if (food.imageUrl.isNotEmpty()) {
                Picasso.get()
                    .load(food.imageUrl)
                    .into(imgFood)
            } else {
                imgFood.setImageDrawable(null)
            }

            txtFoodName.text = food.name
            txtFoodDescription.text = food.description
            txtFoodPrice.text = "Rp${food.price}"
            txtFoodOriginalPrice.text = "Rp${food.originalPrice}"

            txtFoodOriginalPrice.paintFlags =
                txtFoodOriginalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

            txtFoodQuantity.text = "${food.quantity} items available"

            root.setOnClickListener {
                val intent = Intent(activity, FoodDetailActivity::class.java)

                intent.putExtra("foodId", food.id)
                intent.putExtra("foodName", food.name)
                intent.putExtra("foodDescription", food.description)
                intent.putExtra("foodPrice", food.price)
                intent.putExtra("foodOriginalPrice", food.originalPrice)
                intent.putExtra("foodQuantity", food.quantity)
                intent.putExtra("foodImageUrl", food.imageUrl)
                intent.putExtra("foodLocation", food.location)

                activity.startActivity(intent)
            }
        }
    }
}
