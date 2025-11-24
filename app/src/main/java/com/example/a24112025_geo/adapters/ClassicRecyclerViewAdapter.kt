package com.example.a24112025_geo.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a24112025_geo.R
import com.example.a24112025_geo.databinding.ListItemBinding
import com.example.a24112025_geo.models.Email

class ClassicRecyclerViewAdapter(val list : List<Email>) : RecyclerView.Adapter<ClassicRecyclerViewAdapter.ClassicViewHolder>() {

    class ClassicViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val binding = ListItemBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClassicViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item,parent,false)
        return ClassicViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClassicViewHolder, position: Int) {
        holder.binding.apply {
            val item = list[position]
            emailUserNameTV.text = item.userName
            emailSubjectTV.text = item.subject
            emailMainTextTV.text = item.mainText
            emailTimeTV.text = item.time
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}