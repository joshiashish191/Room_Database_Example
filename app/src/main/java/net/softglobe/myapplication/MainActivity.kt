package net.softglobe.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import net.softglobe.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    lateinit var dbInstance : TodoDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        dbInstance = TodoDatabase.getInstance(this)

        binding.btnAdd.setOnClickListener {
            val task = binding.etTodo.text.toString()
            lifecycleScope.launch {
                dbInstance.todoDao.upsertTodo(Todo(task))
                binding.rvTodo.refreshRecyclerView()
                Toast.makeText(this@MainActivity, "Inserted successfully", Toast.LENGTH_SHORT)
                    .show()
                binding.etTodo.text?.clear()
            }
        }

        binding.rvTodo.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = TodoListAdapter(
                { itemId ->
                    deleteTodoItem(itemId)
                }
            )
            refreshRecyclerView()
        }
    }

    private fun RecyclerView.refreshRecyclerView() {
        lifecycleScope.launch {
            val todoItemsList = dbInstance.todoDao.getTodoList()
            (adapter as TodoListAdapter).submitList(todoItemsList)
        }
    }

    private fun deleteTodoItem(id : Int) {
        lifecycleScope.launch {
            val result = dbInstance.todoDao.deleteTodo(id)
            if (result == 1) {
                binding.rvTodo.refreshRecyclerView()
                Toast.makeText(this@MainActivity, "Item deleted successfully", Toast.LENGTH_SHORT)
                    .show()
            } else {
                    Toast.makeText(this@MainActivity, "Item not found", Toast.LENGTH_SHORT)
                        .show()
            }
        }
    }
}