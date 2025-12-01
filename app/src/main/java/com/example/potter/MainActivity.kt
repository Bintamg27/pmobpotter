package com.example.potter

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.potter.databinding.ActivityMainBinding
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set judul halaman awal
        supportActionBar?.title = "LIST BUKU"

        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        adapter = BookAdapter(emptyList())
        binding.rvBooks.adapter = adapter

        fetchBooks()
    }

    private fun fetchBooks() {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://potterapi-fedeperin.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        val api = retrofit.create(ApiService::class.java)

        Log.d("MainActivity", "Memulai request jaringan...")

        api.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                Log.d("MainActivity", "Mendapat respons. Kode: ${response.code()}")
                if (response.isSuccessful) {
                    val books = response.body() ?: emptyList()
                    adapter.updateData(books)
                } else {
                    Toast.makeText(this@MainActivity, "Gagal memuat data (Kode: ${response.code()})", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Log.e("MainActivity", "Request Gagal Total", t)
                Toast.makeText(this@MainActivity, "Error Jaringan: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }
}
