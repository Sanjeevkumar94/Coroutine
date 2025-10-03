package com.example.coroutines

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.coroutines.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class CancelWithActive : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        GlobalScope.launch(Dispatchers.Main) {
            execute()
        }

    }


    private  suspend fun execute(){

        val job = CoroutineScope(Dispatchers.IO).launch {
            (1..1000).forEach{ i->
                if(isActive) {
                    longTask()
                    Log.d("data",i.toString())
                }

            }
        }

        delay(100)
        Log.d("data","Cancelling Job")
        job.cancel()
        job.join()
        Log.d("data","Parent Completed")
    }


    private  suspend fun longTask(){
        (1..10000000).forEach { i->

        }
    }
    }