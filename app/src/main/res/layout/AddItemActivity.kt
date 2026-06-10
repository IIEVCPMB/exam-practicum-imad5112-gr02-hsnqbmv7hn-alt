package com.example.campsitecommander
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campsitecommander.databinding.ActivityAddItemBinding

class AddItemActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddItemBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            if (DataStore.count < DataStore.MAX) {
                DataStore.arrItemName[DataStore.count] = binding.etName.text.toString()
                DataStore.arrCategory[DataStore.count] = binding.etCategory.text.toString()
                DataStore.arrQuantity[DataStore.count] = binding.etQty.text.toString().toIntOrNull()?: 0
                DataStore.arrComments[DataStore.count] = binding.etComments.text.toString()
                DataStore.count++
                Toast.makeText(this, "Item added!", Toast.LENGTH_SHORT).show()
                finish() // back to main
            } else {
                Toast.makeText(this, "List full!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}