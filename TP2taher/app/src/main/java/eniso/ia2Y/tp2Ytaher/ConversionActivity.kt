package eniso.ia2Y.tp2Ytaher

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConversionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversion)

        val resultTextView = findViewById<TextView>(R.id.conversion_result_textview)

        val amount = intent.getFloatExtra("amount", 0f)
        val conversionType = intent.getStringExtra("conversion_type")

        var resultText = ""

        if (conversionType == "toEuro") {
            val euro = amount / 3.3f
            resultText = "L'équivalent de %.2f DT en Euro est: %.2f Euro".format(amount, euro)
        } else if (conversionType == "toDinar") {
            val dinar = amount * 3.3f
            resultText = "L'équivalent de %.2f Euro en DT est: %.2f DT".format(amount, dinar)
        }

        resultTextView.text = resultText
    }
}
