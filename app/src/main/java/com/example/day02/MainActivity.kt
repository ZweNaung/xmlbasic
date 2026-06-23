package com.example.day02

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.day02.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.post.observe(this){postData ->
            binding.titleTextView.text = postData.title
        }

        viewModel.error.observe(this){errorMessage ->
            binding.titleTextView.text = errorMessage
        }

        binding.fetchButton.setOnClickListener {
            binding.titleTextView.text = "Loading..."
        }

        viewModel.fetchPost()

    }
}