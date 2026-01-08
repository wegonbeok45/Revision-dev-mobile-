package isim.ia2y.tp1partie1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import isim.ia2y.tp1partie1.databinding.ActivityComputeBinding
import android.view.View
class ComputeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityComputeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComputeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btn1.setOnCheckedChangeListener { _, isChecked ->
            val visibility = if (isChecked) View.VISIBLE else View.GONE
            binding.value2.visibility = visibility
            binding.textView8.visibility = visibility
        }
        val btn1 = binding.btn1
        val btn2 = binding.btn2
        val btn3 = binding.btn3
        val result = binding.Result
        btn3.setOnClickListener {
            if ((btn1.isChecked == btn2.isChecked)){
                result.text = "choose one just one "
            }
            else if (btn1.isChecked){
                val value1 = binding.value1.text.toString().toIntOrNull() ?: 0
                val value2 = binding.value2.text.toString().toIntOrNull() ?: 0
                result.text = (value1 + value2).toString()
            }
            else if (btn2.isChecked){
                val value1 = binding.value1.text.toString().toIntOrNull() ?: 0

                result.text = (value1*value1).toString()

            }
        }

    }
}
