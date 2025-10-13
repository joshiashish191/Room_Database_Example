package net.softglobe.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import net.softglobe.myapplication.databinding.ItemTodoBinding

class TodoListAdapter : ListAdapter<Todo, TodoListAdapter.ViewHolder>(TodoDiffUtils()) {

    inner class ViewHolder(private val binding : ItemTodoBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(todo: Todo) {
            binding.title.setText(todo.title)
            binding.chkboxCompleted.isChecked = todo.completed
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = DataBindingUtil.inflate<ItemTodoBinding>(LayoutInflater.from(parent.context), R.layout.item_todo, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.bind(item)
    }

    class TodoDiffUtils : DiffUtil.ItemCallback<Todo>() {
        override fun areItemsTheSame(
            oldItem: Todo,
            newItem: Todo
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Todo,
            newItem: Todo
        ): Boolean {
            return oldItem == newItem
        }
    }
}