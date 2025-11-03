package com.example.aprendeapp.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.databinding.ItemResourceBinding

class ResourceAdapter(
    private val onAction: (Resource, String) -> Unit
) : ListAdapter<Resource, ResourceAdapter.VH>(DIFF) {

    companion object {
        val DIFF = object: DiffUtil.ItemCallback<Resource>(){
            override fun areItemsTheSame(oldItem: Resource, newItem: Resource) = oldItem.id==newItem.id
            override fun areContentsTheSame(oldItem: Resource, newItem: Resource) = oldItem==newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemResourceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    inner class VH(private val b: ItemResourceBinding): RecyclerView.ViewHolder(b.root) {
        fun bind(r: Resource) {
            b.tvTitle.text = r.title
            b.tvDescription.text = r.description
            b.tvType.text = r.type
            if (!r.imageUrl.isNullOrEmpty()) Glide.with(b.ivImage).load(r.imageUrl).into(b.ivImage)

            b.btnEdit.setOnClickListener { onAction(r, "edit") }
            b.btnDelete.setOnClickListener { onAction(r, "delete") }
            b.root.setOnClickListener { onAction(r, "open") }
        }
    }
}
