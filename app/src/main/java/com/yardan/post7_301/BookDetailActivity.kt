package com.yardan.post7_301

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.yardan.post7_301.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar
        supportActionBar?.title = "Book Detail"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val date = intent.getStringExtra("date")
        val desc = intent.getStringExtra("description")
        val cover = intent.getStringExtra("cover")

        binding.txtTitle.text = title
        binding.txtSubtitle.text = originalTitle
        binding.txtDate.text = date
        binding.txtDescription.text = desc

        Glide.with(this)
            .load(cover)
            .into(binding.imgCover)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
