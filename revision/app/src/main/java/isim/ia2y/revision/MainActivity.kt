package isim.ia2y.revision

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import isim.ia2y.revision.databinding.ActivityMainBinding
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Toast.makeText(this, "Hola Mundo", Toast.LENGTH_LONG).show()

        binding.btn1.setOnClickListener{
            val login = binding.login.text.toString()
            val password = binding.password.text.toString()
            if (login == "poppa" && password =="azerty"){
                val currentTime = LocalDateTime.now()
                val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
                val formattedTime = currentTime.format(formatter)
                binding.res.text = formattedTime
            }
            else {
                binding.res.text = "Erreur de connexion"
            }
        }

        binding.btn2.setOnClickListener{
            val currentTime = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            val formattedTime = currentTime.format(formatter)
            binding.res.text = formattedTime
        }
    }
}
