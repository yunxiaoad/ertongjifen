package com.example.ertongjifen

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.ertongjifen.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val allPrizes = mutableListOf<Prize>()
    private lateinit var adapter: PrizeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupData()
        setupList()
        setupTierSelector()
    }

    private fun setupData() {
        val tiers = listOf(30, 50, 100, 200)
        tiers.forEach { points ->
            for (i in 1..20) {
                allPrizes.add(
                    Prize(
                        id = "${points}-$i",
                        name = "${points}分奖品 $i",
                        points = points
                    )
                )
            }
        }
    }

    private fun setupTierSelector() {
        val tierLabels = listOf("30 分", "50 分", "100 分", "200 分")
        binding.tierSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            tierLabels
        )

        binding.tierSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedPoints = when (position) {
                    0 -> 30
                    1 -> 50
                    2 -> 100
                    else -> 200
                }
                adapter.submitList(allPrizes.filter { it.points == selectedPoints })
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
    }

    private fun setupList() {
        adapter = PrizeAdapter { clickedPrize ->
            val index = allPrizes.indexOfFirst { it.id == clickedPrize.id }
            if (index >= 0) {
                allPrizes[index] = allPrizes[index].copy(redeemed = !allPrizes[index].redeemed)
                val currentTier = allPrizes[index].points
                adapter.submitList(allPrizes.filter { it.points == currentTier })
            }
        }
        binding.prizeRecyclerView.adapter = adapter
        adapter.submitList(allPrizes.filter { it.points == 30 })
    }
}
