package com.example.newapps

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    private var currentNewsIndex = 0
    private val newsData = arrayOf(
        NewsItem(R.string.Judul, R.string.Isi, R.string.news_date, R.drawable.fototni),
        NewsItem(R.string.Judul2, R.string.Isi2, R.string.news_date2, R.drawable.fototni),
        NewsItem(R.string.Judul3, R.string.Isi3, R.string.news_date3, R.drawable.fototni)
    )
    
    private lateinit var tvTitle: TextView
    private lateinit var tvContent: TextView
    private lateinit var tvDate: TextView
    private lateinit var imgNews: ImageView
    private lateinit var btnPrev: Button
    private lateinit var btnNext: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        initViews()
        setupNavigation()
        updateNewsDisplay()
    }
    
    private fun initViews() {
        tvTitle = findViewById(R.id.tv_news_title)
        tvContent = findViewById(R.id.tv_news_content)
        tvDate = findViewById(R.id.tv_news_date)
        imgNews = findViewById(R.id.img_news)
        btnPrev = findViewById(R.id.btn_prev)
        btnNext = findViewById(R.id.btn_next)
    }
    
    private fun setupNavigation() {
        btnPrev.setOnClickListener {
            if (currentNewsIndex > 0) {
                currentNewsIndex--
                updateNewsDisplay()
            }
        }
        
        btnNext.setOnClickListener {
            if (currentNewsIndex < newsData.size - 1) {
                currentNewsIndex++
                updateNewsDisplay()
            }
        }
    }
    
    private fun updateNewsDisplay() {
        val currentNews = newsData[currentNewsIndex]
        tvTitle.setText(currentNews.titleRes)
        tvContent.setText(currentNews.contentRes)
        tvDate.setText(currentNews.dateRes)
        imgNews.setImageResource(currentNews.imageRes)
        
        // Update button states
        btnPrev.isEnabled = currentNewsIndex > 0
        btnNext.isEnabled = currentNewsIndex < newsData.size - 1
        
        // Update button appearance based on state
        btnPrev.alpha = if (currentNewsIndex > 0) 1.0f else 0.5f
        btnNext.alpha = if (currentNewsIndex < newsData.size - 1) 1.0f else 0.5f
    }
    
    data class NewsItem(
        val titleRes: Int,
        val contentRes: Int,
        val dateRes: Int,
        val imageRes: Int
    )
}
