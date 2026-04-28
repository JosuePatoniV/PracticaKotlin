package com.example.controles

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.controles.databinding.ActivityMainBinding
const val CONTADOR_KEY="contador_key"

class MainViewModel(private val savedStateHandle: SavedStateHandle): ViewModel(){
    var contador: Int
        get() = savedStateHandle.get<Int>(CONTADOR_KEY)?:0
        set(value)=savedStateHandle.set(CONTADOR_KEY,value)

}
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    var contador: Int=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        contador= savedInstanceState?.getInt(CONTADOR_KEY)?:0
        enableEdgeToEdge()

        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.textView2.text="Hola cara de bola"

        binding.button2.setOnClickListener {
            Toast.makeText(this@MainActivity,"Hola cara de bola",Toast.LENGTH_SHORT).show()
        }
        binding.textView3.text="Contador:$contador"
        binding.button3.setOnClickListener {
            contador +=1
            binding.textView3.text="Contador:$contador"
            Toast.makeText(this@MainActivity,"El contador se elevo a:$contador",Toast.LENGTH_SHORT).show()
        }

    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(CONTADOR_KEY,contador)
        super.onSaveInstanceState(outState)

    }

}