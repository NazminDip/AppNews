package com.example.mynews_app.Viewmodel

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mynews_app.ArticleAdapter
import com.example.mynews_app.api.ApiClient
import com.example.mynews_app.databinding.ActivityMainBinding
import com.example.mynews_app.model.NewsResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        loadProducts()

//        binding.fab.setOnClickListener {
//            Toast.makeText(this, "Already in Home", Toast.LENGTH_SHORT).show()
    }

    private fun loadProducts() {
        // এখানে ক্যাটাগরি এবং কান্ট্রি পাস করতে হবে
        ApiClient.api.getTopHeadlines("technology", "us").enqueue(object : Callback<NewsResponse> {
            override fun onResponse(
                call: Call<NewsResponse>,
                response: Response<NewsResponse>
            ) {
                if (response.isSuccessful) {
                    // API থেকে আসা articles লিস্টটি নিন
                    val list = response.body()?.articles ?: emptyList()
                    binding.recyclerView.adapter = ArticleAdapter(list)
                } else {
                    Toast.makeText(this@MainActivity, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Failed: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}