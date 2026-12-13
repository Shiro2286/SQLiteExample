package com.example.sqliteexample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sqliteexample.databinding.ItemListStudentBinding

class StudentAdapter(
    private val studentList: ArrayList<StudentModel>
) : RecyclerView.Adapter<StudentAdapter.ListViewHolder>() {

    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: StudentModel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemListStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (nim, name, _) = studentList[position]
        holder.binding.tvNIM.text = "NIM : $nim"
        holder.binding.tvNama.text = "Nama : $name"
        holder.itemView.setOnClickListener {
            val currentPosition = holder.bindingAdapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                onItemClickCallback?.onItemClicked(studentList[currentPosition])
            }
        }
    }

    override fun getItemCount(): Int = studentList.size

    inner class ListViewHolder(val binding: ItemListStudentBinding) :
        RecyclerView.ViewHolder(binding.root)
}
