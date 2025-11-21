package com.example.lab5_moblie

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab5_moblie.adapter.CategoryAdapter
import com.example.lab5_moblie.model.Category
import com.example.lab5_moblie.network.ApiService
import com.example.lab5_moblie.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RetrofitActivity : AppCompatActivity() {

    private lateinit var rcCate: RecyclerView
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var apiService: ApiService
    private var categoryList: List<Category> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        AnhXa()
        GetCategory()
    }

    private fun AnhXa() {
        rcCate = findViewById(R.id.rc_category)
    }

    private fun GetCategory() {

        apiService = RetrofitClient.getClient().create(ApiService::class.java)

        apiService.getCategoryAll().enqueue(object : Callback<List<Category>> {
            override fun onResponse(
                call: Call<List<Category>>,
                response: Response<List<Category>>
            ) {
                if (response.isSuccessful) {

                    categoryList = response.body() ?: emptyList()

                    categoryAdapter = CategoryAdapter(this@RetrofitActivity, categoryList)

                    rcCate.setHasFixedSize(true)

                    val layoutManager = LinearLayoutManager(
                        applicationContext,
                        LinearLayoutManager.HORIZONTAL,
                        false
                    )

                    rcCate.layoutManager = layoutManager
                    rcCate.adapter = categoryAdapter
                    categoryAdapter.notifyDataSetChanged()
                }
            }

            override fun onFailure(call: Call<List<Category>>, t: Throwable) {
                android.util.Log.d("Logg", t.message.toString())
            }
        })
    }
}
