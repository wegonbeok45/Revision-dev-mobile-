package isim.ia2y.tp2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import isim.ia2y.tp2.databinding.ActivityCurrencyBinding

class CurrencyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCurrencyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCurrencyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btn1.setOnClickListener {
            val val1 = binding.value.text.toString().toDoubleOrNull()
            if (val1 == null) {
                binding.res.text = "Error"
            } else {
                val intent = Intent(this, ConversionActivity::class.java)
                intent.putExtra("amount", val1)
                intent.putExtra("factor", 0.3009) // DT -> Euro
                startActivity(intent)
            }
        }
        binding.btn2.setOnClickListener {
            val val1 = binding.value.text.toString().toDoubleOrNull()
            if (val1 == null) {
                binding.res.text = "Error"
            } else {
                val intent = Intent(this, ConversionActivity::class.java)
                intent.putExtra("amount", val1)
                intent.putExtra("factor", 3.42) // Euro -> DT
                startActivity(intent)
            }
        }
    }
}
