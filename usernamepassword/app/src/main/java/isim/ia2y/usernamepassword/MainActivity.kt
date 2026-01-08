package isim.ia2y.usernamepassword

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This line is crucial, make sure your layout file is named activity_main.xml
        setContentView(R.layout.activity_main)
        val nameEditText = findViewById<EditText>(R.id.Name)
        val passwordEditText = findViewById<EditText>(R.id.Password)
        val btn = findViewById<Button>(R.id.btn)
        val txt = findViewById<TextView>(R.id.txt)
        btn.setOnClickListener {
            val name = nameEditText.text.toString()
            val password = passwordEditText.text.toString()
            val ch = "hey $name ur password is $password"
            txt.text = ch // setText() is also valid, but direct property access is more idiomatic in Kotlin
        }
    }
}
