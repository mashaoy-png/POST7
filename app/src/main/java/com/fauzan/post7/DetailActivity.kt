package com.fauzan.post7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.fauzan.post7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBarDetail)
        supportActionBar?.title = "Book Detail"

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.topAppBarDetail.setNavigationOnClickListener { finish() }

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val coverUrl = intent.getStringExtra("cover")

        binding.txtDetailTitle.text = title
        binding.txtDetailDate.text = releaseDate
        binding.txtDetailDesc.text = description

        Glide.with(this)
            .load(coverUrl)
            .into(binding.imgCover)
    }
}