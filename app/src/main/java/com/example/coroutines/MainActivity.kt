package com.example.coroutines

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.coroutines.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("MyTag",Thread.currentThread().name)


        binding.btnClickCounter.setOnClickListener{
            Log.d("MyTag",Thread.currentThread().name)
            binding.counterText.text = "${binding.counterText.text.toString().toInt() +1}"
        }


        binding.btnClickLong.setOnClickListener{
          /*  CoroutineScope(Dispatchers.IO).launch {
                Log.d("MyTag", "CoroutineScope -> ${Thread.currentThread().name}")
            }

           GlobalScope.launch(Dispatchers.Main) {
            Log.d("MyTag", "GlobalScope -> ${Thread.currentThread().name}")
            }

            MainScope().launch(Dispatchers.Default) {
                Log.d("MyTag", "MainScope -> ${Thread.currentThread().name}")
            }*/



            CoroutineScope(Dispatchers.Main).launch{
                (1..1000).forEach{ i->
                    Log.d("data<<<","First thread $i")

                }
            }

                CoroutineScope(Dispatchers.Main).launch{
                (1..1000).forEach{ i->
                    Log.d("data<<<","Second thread $i")

                }
            }


        }
    }

    fun longRinningTask(){
        (1..1000000L).forEach { i->
            Log.d("data<<",i.toString())
        }
    }

}