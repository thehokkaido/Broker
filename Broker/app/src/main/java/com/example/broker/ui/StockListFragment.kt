package com.example.broker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.broker.R

class StockListFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_stock_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)
        val stocks = listOf("AAPL", "TSLA", "GOOGL", "MSFT", "AMZN")
        val adapter = StockAdapter(stocks) { selectedSymbol ->
            val bundle = Bundle().apply {
                putString("selected_symbol", selectedSymbol)
            }
            findNavController().navigate(R.id.action_stockListFragment_to_stockDetailFragment, bundle)
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context)

        return view
    }
}