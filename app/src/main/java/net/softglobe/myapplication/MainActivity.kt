package net.softglobe.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import net.softglobe.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        lifecycleScope.launch {
            val response = RetrofitInstance.api.getTodos()
            if (response.isSuccessful) {
                binding.rvTodo.apply {
                    layoutManager = LinearLayoutManager(this@MainActivity)
                    adapter = TodoListAdapter()
                    (adapter as TodoListAdapter).submitList(response.body())
                }
            } else {
                Toast.makeText(this@MainActivity, "Failed to get response", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
}