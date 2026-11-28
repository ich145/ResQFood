package com.macnich.resqfood.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.macnich.resqfood.R
import com.macnich.resqfood.databinding.ActivityMainBinding
import com.macnich.resqfood.fragment.HomeFragment
import com.macnich.resqfood.fragment.ExploreFragment
import com.macnich.resqfood.fragment.OrdersFragment
import com.macnich.resqfood.fragment.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNavigation.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }

                R.id.nav_explore -> {
                    loadFragment(ExploreFragment())
                    true
                }

                R.id.nav_orders -> {
                    loadFragment(OrdersFragment())
                    true
                }

                R.id.nav_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }

                else -> false
            }
        }

        // SEMENTARA UNTUK TES: buka tab Pesanan dulu (jangan di-commit)
        if (savedInstanceState == null) {
            binding.bottomNavigation.selectedItemId = R.id.nav_orders
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}