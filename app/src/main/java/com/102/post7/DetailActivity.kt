package com.deva123.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.deva123.post7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolbar = binding.Judul
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Book Detail"

        toolbar.setNavigationOnClickListener {
            finish()
        }

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")
        val originalTitle = intent.getStringExtra("originalTitle")

        binding.txtDetailTitle.text = title
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.txtDetailPages.text = "Pages: $pages"
        binding.txtOriginalTitle.text = originalTitle

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetailCover)
    }
}