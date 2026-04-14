package com.example.ertongjifen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.ertongjifen.databinding.ItemPrizeBinding

class PrizeAdapter(
    private val onRedeemClick: (Prize) -> Unit
) : ListAdapter<Prize, PrizeAdapter.PrizeViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PrizeViewHolder {
        val binding = ItemPrizeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PrizeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PrizeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PrizeViewHolder(
        private val binding: ItemPrizeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(prize: Prize) {
            binding.prizeName.text = prize.name
            binding.prizePointText.text = "需要 ${prize.points} 分"
            binding.redeemButton.text = if (prize.redeemed) "取消兑换" else "立即兑换"
            binding.redeemButton.setOnClickListener {
                onRedeemClick(prize)
            }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<Prize>() {
        override fun areItemsTheSame(oldItem: Prize, newItem: Prize): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Prize, newItem: Prize): Boolean =
            oldItem == newItem
    }
}
