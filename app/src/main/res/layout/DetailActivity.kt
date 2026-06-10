package com.example.campsitecommander
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campsitecommander.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sb = StringBuilder()
        for (i in 0 until DataStore.count) { // LOOP to display all items
            sb.append("Item: ${DataStore.arrItemName[i]}\n")
            sb.append("Category: ${DataStore.arrCategory[i]}\n")
            sb.append("Quantity: ${DataStore.arrQuantity[i]}\n")
            sb.append("Notes: ${DataStore.arrComments[i]}\n\n")
        }
        binding.tvList.text = sb.toString()

        binding.btnBack.setOnClickListener { finish() } // Navigation back
    }
}