package com.example.broker.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.broker.R

class StockAdapter(
    private val stocks: List<String>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<StockAdapter.StockViewHolder>() {

    private val stockChanges = mapOf(
        "AAPL" to 2.5f,
        "TSLA" to -1.2f,
        "GOOGL" to 0.8f,
        "MSFT" to 3.0f,
        "AMZN" to -0.5f
    )

    class StockViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val logoImage: ImageView = view.findViewById(R.id.stock_logo)
        val symbolText: TextView = view.findViewById(R.id.symbol_text)
        val changeText: TextView = view.findViewById(R.id.stock_change_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StockViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stock, parent, false)
        return StockViewHolder(view)
    }

    override fun onBindViewHolder(holder: StockViewHolder, position: Int) {
        val stock = stocks[position]
        holder.symbolText.text = stock

        val changePercent = stockChanges[stock.uppercase()] ?: 0.0f
        holder.changeText.text = "${changePercent}%"

        if (changePercent >= 0) {
            holder.changeText.setTextColor(Color.GREEN)
        } else {
            holder.changeText.setTextColor(Color.BLACK)
        }

        val logoResourceId = when (stock.lowercase()) {
            "aapl" -> R.drawable.ic_logo_aapl
            "tsla" -> R.drawable.ic_logo_tsla
            "googl" -> R.drawable.ic_logo_googl
            "msft" -> R.drawable.ic_logo_msft
            "amzn" -> R.drawable.ic_logo_amzn
            else -> R.drawable.ic_default_logo
        }
        holder.logoImage.setImageResource(logoResourceId)

        holder.itemView.setOnClickListener { onItemClick(stock) }
    }

    override fun getItemCount() = stocks.size
}