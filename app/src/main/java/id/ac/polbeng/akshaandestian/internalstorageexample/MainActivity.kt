package id.ac.polbeng.akshaandestian.internalstorageexample

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.akshaandestian.internalstorageexample.databinding.ActivityMainBinding
import java.io.FileNotFoundException
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private val TAG = javaClass.simpleName
    private lateinit var binding: ActivityMainBinding

    companion object {
        const val FILE_NAME = "rpl.txt"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSaveText.setOnClickListener {
            startActivity(
                Intent(this, SecondActivity::class.java)
            )
        }
    }

    private fun saveData() {
        Thread {
            try {
                openFileOutput(
                    FILE_NAME,
                    Context.MODE_PRIVATE
                ).use { output ->
                    output.write(
                        binding.etInputText.text.toString()
                            .toByteArray(Charsets.UTF_8)
                    )
                }

                runOnUiThread {
                    android.widget.Toast.makeText(
                        this,
                        "Saved",
                        android.widget.Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: IOException) {
                Log.w(TAG, "Error while saving $FILE_NAME: $e")
            }
        }.start()
    }

    override fun onPause() {
        super.onPause()
        saveData()
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        Thread {
            try {
                val text = openFileInput(FILE_NAME).use { input ->
                    input.readBytes().toString(Charsets.UTF_8)
                }

                runOnUiThread {
                    binding.etInputText.setText(text)
                }
            } catch (e: FileNotFoundException) {
                Log.w(TAG, "File belum tersedia")
            } catch (e: IOException) {
                Log.w(TAG, "Gagal membaca file: $e")
            }
        }.start()
    }
}
