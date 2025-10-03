package com.example.coroutines

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.coroutines.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class JobCancelAndStructureConcurency :AppCompatActivity(){

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        GlobalScope.launch(Dispatchers.Main) {
            executeWithChildCancel()
        }
    }



    private suspend fun execute(){
       val parentJob = GlobalScope.launch(Dispatchers.Main) {
            Log.d("data","Parent - $coroutineContext")
            val childJob=    launch(Dispatchers.IO) {
                Log.d("data","Child - $coroutineContext")
            }

        }


    }



    private suspend fun execute2(){

     val parentJob =    GlobalScope.launch(Dispatchers.Main) {

            Log.d("data","Parent stated")
          val childJob =   launch(Dispatchers.IO) {
                Log.d("data","Child stated")
                delay(5000)
                Log.d("data","Child Ended")

            }

            delay(3000)
            Log.d("data","Parent Ended")
        }

        parentJob.join()

        Log.d("data","Parent and Child Completed.")


    }
    private suspend fun executeWithParentCancel(){

     val parentJob =    GlobalScope.launch(Dispatchers.Main) {

            Log.d("data","Parent stated")
          val childJob =   launch(Dispatchers.IO) {
                Log.d("data","Child stated")
                delay(5000)
                Log.d("data","Child Ended")

            }

            delay(3000)
            Log.d("data","Parent Ended")
        }

        delay(1000)
        parentJob.cancel()
        parentJob.join()

        Log.d("data","Parent and Child Completed.")


    }
    private suspend fun executeWithChildCancel(){

     val parentJob =    GlobalScope.launch(Dispatchers.Main) {

            Log.d("data","Parent stated")
          val childJob =   launch(Dispatchers.IO) {
                Log.d("data","Child stated")
                delay(5000)
                Log.d("data","Child Ended")

            }

            delay(3000)
            childJob.cancel()
            Log.d("data","Parent Ended")
        }
        parentJob.join()
        Log.d("data","Parent and Child Completed.")


    }

}