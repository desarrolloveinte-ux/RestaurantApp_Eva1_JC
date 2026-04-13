package com.example.restaurant

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurant.model.CuentaMesa
import com.example.restaurant.model.ItemMenu
import android.text.TextWatcher
import android.text.Editable
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var pastel: ItemMenu
    private lateinit var cazuela: ItemMenu
    private lateinit var cuenta: CuentaMesa

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //inicializo los platos
        pastel = ItemMenu("Pastel de choclo", 12000)
        cazuela = ItemMenu("Cazuela", 10000)
        cuenta = CuentaMesa()

        //Referencias
        val etCant1 = findViewById<EditText>(R.id.etCant1)
        val etCant2 = findViewById<EditText>(R.id.etCant2)
        val tvSubTotalPastel = findViewById<TextView>(R.id.tvSubTotalPastel)
        val tvSubTotalCazuela = findViewById<TextView>(R.id.tvSubTotalCazuela)
        val tvTotalComida = findViewById<TextView>(R.id.tvTotalComida)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)

        // Fn para actualizar montos
        fun actualizarMontos() {
            val cantPastel = etCant1.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCant2.text.toString().toIntOrNull() ?: 0

            cuenta = CuentaMesa()
            cuenta.agregarItem(pastel, cantPastel)
            cuenta.agregarItem(cazuela, cantCazuela)

            val formatoChile = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

            //tvSubTotalPastel.text = "$${cantPastel * pastel.precio}"
            //tvSubTotalCazuela.text = "$${cantCazuela * cazuela.precio}"
            tvSubTotalPastel.text = formatoChile.format(cantPastel * pastel.precio)
            tvSubTotalCazuela.text = formatoChile.format(cantCazuela * cazuela.precio)

            val total = cuenta.calcularTotal()
            tvTotalComida.text = formatoChile.format(total)
            tvTotalFinal.text = formatoChile.format(total)

            //tvTotalComida.text = "$${cuenta.calcularTotal()}"
            //tvTotalFinal.text = "$${cuenta.calcularTotal()}"
        }

        // Recalcular automáticamente, aqui tuve problemas.
        etCant1.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { actualizarMontos() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        etCant2.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { actualizarMontos() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })


    }
}