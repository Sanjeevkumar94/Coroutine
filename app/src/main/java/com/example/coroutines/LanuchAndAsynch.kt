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
import kotlinx.coroutines.async
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LanuchAndAsynch : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


    /*    CoroutineScope(Dispatchers.IO).launch {
            useLaunchWithAsynch()        }

*/


        CoroutineScope(Dispatchers.IO).launch {

            (1..1000).forEach{ i->
                Log.d("Data","First Parent $i")
            }


         val job1 =    launch {
                (1..1000).forEach{ i->
                    Log.d("Data","First Child $i")
                }
            }


          val job2 =  launch {
                (1..1000).forEach{ i->
                    Log.d("Data","Second Child $i")
                }
            }

            (1..1000).forEach{ i->
                Log.d("Data","Second Parent $i")
            }
        }


    }

    private suspend fun printFollowers(){
        var fbFollowers=0
       var job = CoroutineScope(Dispatchers.IO).launch {
          fbFollowers  = getFbFollowers()
        }
        job.join()
        Log.d("FollowersList",fbFollowers.toString())
    }

 private suspend fun printFollowersForAsynch(){
       val job = CoroutineScope(Dispatchers.IO).async {
          getFbFollowers()
        }
        Log.d("FollowersList",job.await().toString())
    }

    private suspend fun printFBFollowersAndInsta(){

        var FBFollowers = 0
        var InstaFollowers = 0

        val job  = CoroutineScope(Dispatchers.IO).launch {
            FBFollowers =  getFbFollowers()
        }
       val job2=  CoroutineScope(Dispatchers.IO).launch {
            InstaFollowers =  getInstaFollowers()
        }

        job.join()
        job2.join()

        Log.d("data<<<","$FBFollowers $InstaFollowers")

    }


    private suspend fun useAsynch(){

     val dataFb =    CoroutineScope(Dispatchers.IO).async {
            getFbFollowers();
        }
      val dataInsta =    CoroutineScope(Dispatchers.IO).async {
           getInstaFollowers();
        }

        Log.d("data","$dataFb.await().toString(),$dataInsta.await().toString()")
    }

    private suspend fun useLaunch(){

       CoroutineScope(Dispatchers.IO).launch {
           val fbData = getFbFollowers();
           val instaData =   getInstaFollowers()
           Log.d("data","$fbData,$instaData")

       }


    }

    private suspend fun useLaunchWithAsynch(){

       CoroutineScope(Dispatchers.IO).launch {
           val fbData = async { getFbFollowers() }
           val instaData =   async{
               getInstaFollowers()
           }
           Log.d("data","${fbData.await().toString()},${instaData.await().toString()}")

       }


    }


    private suspend fun getFbFollowers():Int{
        delay(1000)
        return 54
    }

    private suspend fun getInstaFollowers():Int{
        delay(1000)
        return 113
    }
}