package com.example.potter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.potter.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_TITLE = "EXTRA_TITLE"
        const val EXTRA_RELEASE_DATE = "EXTRA_RELEASE_DATE"
        const val EXTRA_DESCRIPTION = "EXTRA_DESCRIPTION"
        const val EXTRA_COVER_URL = "EXTRA_COVER_URL"
        const val EXTRA_PAGES = "EXTRA_PAGES"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "BOOK DETAIL"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val title = intent.getStringExtra(EXTRA_TITLE) ?: ""
        val releaseDate = intent.getStringExtra(EXTRA_RELEASE_DATE) ?: ""
        val description = intent.getStringExtra(EXTRA_DESCRIPTION) ?: ""
        val coverUrl = intent.getStringExtra(EXTRA_COVER_URL)
        val pages = intent.getIntExtra(EXTRA_PAGES, 0)


        binding.txtDetailTitle.text = title
        binding.txtDetailReleaseDate.text = releaseDate
        binding.txtDetailDescription.text = description
        binding.txtDetailPages.text = "Pages: $pages"

        Glide.with(this)
            .load(coverUrl)
            .centerCrop()
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_foreground)
            .into(binding.imgDetailCover)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
