package net.softglobe.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import net.softglobe.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    lateinit var dbInstance : UserDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        dbInstance = UserDatabase.getInstance(this)

        binding.btnAdd.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()

            lifecycleScope.launch {
                dbInstance.userDao.insertUser(
                    User(email, name)
                )
                Toast.makeText(
                    this@MainActivity,
                    "Record added/updated successfully",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.btnSearch.setOnClickListener {
            val email = binding.etEmailSearch.text.toString()

            lifecycleScope.launch {
                val user = dbInstance.userDao.getUserByEmail(email)

                if (user == null) {
                    Toast.makeText(this@MainActivity, "User does not exists!", Toast.LENGTH_SHORT).show()
                } else {
                    binding.etEmail.setText(user.email)
                    binding.etName.setText(user.name)
                    Toast.makeText(this@MainActivity, "Fetch User Successful!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnDelete.setOnClickListener {
            val email = binding.etEmailDelete.text.toString()

            lifecycleScope.launch {
                val result = dbInstance.userDao.deleteUser(email)

                if (result == 1) {
                    Toast.makeText(
                        this@MainActivity,
                        "Deleted user successfully!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "User does not exist!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }


}