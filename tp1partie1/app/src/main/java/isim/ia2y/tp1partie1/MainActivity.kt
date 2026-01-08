package isim.ia2y.tp1partie1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import isim.ia2y.tp1partie1.databinding.ActivityMainBinding
import android.content.Intent
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.Date.text = getCurrentDate()
        binding.Button2.setOnClickListener {
            binding.Date.text = getCurrentDate()
        }
        binding.Button1.setOnClickListener{
            val eneteredName = binding.Name.text.toString()
            val enteredPassword = binding.Password.text.toString()
            if (eneteredName == "Taher" && enteredPassword=="speedyjj08"){
                val intent = Intent(this, ComputeActivity::class.java)
                startActivity(intent)
            }
            else {
                binding.Message.text = "Erreur , try again"
            }
        }
    }
    private fun getCurrentDate(): String {
        val sdf = SimpleDateFormat("MM/dd/yyyy HH:mm:ss", Locale.getDefault())
        return sdf.format(Date())
    }
}
