package eniso.ia2Y.tp2Ytaher

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CurrencyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_currency)

        val inputAmount = findViewById<EditText>(R.id.inputAmount)
        val btnToEuro = findViewById<Button>(R.id.btnToEuro)
        val btnToDinar = findViewById<Button>(R.id.btnToDinar)

        btnToEuro.setOnClickListener {
            val value = inputAmount.text.toString()
            if (value.isEmpty()) {
                Toast.makeText(this, getString(R.string.enter_amount_error), Toast.LENGTH_SHORT).show()
            } else {
                val amount = value.toFloat()
                val intent = Intent(this, ConversionActivity::class.java)
                intent.putExtra("amount", amount)
                intent.putExtra("conversion_type", "toEuro")
                startActivity(intent)
            }
        }

        btnToDinar.setOnClickListener {
            val value = inputAmount.text.toString()
            if (value.isEmpty()) {
                Toast.makeText(this, getString(R.string.enter_amount_error), Toast.LENGTH_SHORT).show()
            } else {
                val amount = value.toFloat()
                val intent = Intent(this, ConversionActivity::class.java)
                intent.putExtra("amount", amount)
                intent.putExtra("conversion_type", "toDinar")
                startActivity(intent)
            }
        }
    }
}
