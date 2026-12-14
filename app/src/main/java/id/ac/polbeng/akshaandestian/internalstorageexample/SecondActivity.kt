package id.ac.polbeng.akshaandestian.internalstorageexample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.akshaandestian.internalstorageexample.databinding.ActivitySecondBinding
import java.io.IOException

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        Thread {
            try {
                val text = openFileInput(MainActivity.FILE_NAME).use {
                    it.readBytes().toString(Charsets.UTF_8)
                }

                runOnUiThread {
                    binding.tvOutputText.text = text
                }
            } catch (e: IOException) {
                runOnUiThread {
                    binding.tvOutputText.text = "Data belum tersedia"
                }
            }
        }.start()
    }
}
