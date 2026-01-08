package isim.ia2y.tp2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import isim.ia2y.tp2.databinding.ActivityConversionBinding

class ConversionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConversionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConversionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val amount = intent.getDoubleExtra("amount", 0.0)
        val value = intent.getDoubleExtra("factor", 0.0)
        val converted = amount * value

        // Display the result
        binding.Message.text = "The equivalent of $amount DT in Euro is: $converted Euro"

    }
}
