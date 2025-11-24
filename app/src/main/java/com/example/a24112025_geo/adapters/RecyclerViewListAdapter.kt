package com.example.a24112025_geo.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a24112025_geo.R
import com.example.a24112025_geo.databinding.ListItemBinding
import com.example.a24112025_geo.models.Email

class RecyclerViewListAdapter : ListAdapter<Email, RecyclerViewListAdapter.ListViewHolder>(ListDiffUtils()) {

    class ListViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val binding = ListItemBinding.bind(itemView)
        fun bind(item : Email) = with(binding){
            emailUserNameTV.text = item.userName
            emailSubjectTV.text = item.subject
            emailMainTextTV.text = item.mainText
            emailTimeTV.text = item.time
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item,parent,false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ListDiffUtils() : DiffUtil.ItemCallback<Email>() {
        override fun areItemsTheSame(oldItem: Email, newItem: Email): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Email, newItem: Email): Boolean {
            return oldItem == newItem
        }
    }

}