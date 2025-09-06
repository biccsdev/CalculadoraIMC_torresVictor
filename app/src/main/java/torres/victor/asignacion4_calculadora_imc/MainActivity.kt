package torres.victor.asignacion4_calculadora_imc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
//import androidx.compose.ui.layout.layout
import androidx.core.content.ContextCompat // Importante para usar ContextCompat
import androidx.core.text.color
import torres.victor.asignacion4_calculadora_imc.R

class MainActivity : AppCompatActivity() {

    // Declaración de variables para los elementos de la interfaz gráfica
    private lateinit var etEstatura: EditText
    private lateinit var etPeso: EditText
    private lateinit var btnCalcular: Button
    // Asumo que tienes TextViews para mostrar el resultado del IMC y el rango.
    // Si no los tienes en tu layout XML, deberás agregarlos.
    // Por ejemplo, podrías tener:
    // <TextView android:id="@+id/tvResultadoIMC" ... />
    // <TextView android:id="@+id/tvRango" ... />
    private lateinit var tvResultadoIMC: TextView // TextView para mostrar el IMC calculado
    private lateinit var tvRango: TextView      // TextView para mostrar la categoría del IMC

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialización de las variables con los elementos de la UI
        etEstatura = findViewById(R.id.etEstatura)
        etPeso = findViewById(R.id.etPeso)
        btnCalcular = findViewById(R.id.btnCalcular)


         tvResultadoIMC = findViewById(R.id.tvResultadoIMC)
         tvRango = findViewById(R.id.tvRango)


        // Evento onClickListener para el botón de calcular
        btnCalcular.setOnClickListener {
            val pesoStr = etPeso.text.toString()
            val estaturaStr = etEstatura.text.toString()

            if (pesoStr.isNotEmpty() && estaturaStr.isNotEmpty()) {
                val peso = pesoStr.toFloatOrNull()
                val estatura = estaturaStr.toFloatOrNull() // Asumimos que la estatura está en metros

                if (peso != null && estatura != null && estatura > 0) {
                    val imc = calcularIMC(peso, estatura)
                     tvResultadoIMC.text = "IMC: %.2f".format(imc)
                    mostrarRango(imc)
                } else {
                    // Manejar entrada inválida (ej. estatura 0 o no numérico)
                     tvResultadoIMC.text = "IMC: -"
                     tvRango.text = "Rango: Datos inválidos"
                     tvRango.setBackgroundResource(android.R.color.transparent) // Resetear color
                }
            } else {
                 tvResultadoIMC.text = "IMC: -"
                 tvRango.text = "Rango: Ingresa peso y estatura"
                 tvRango.setBackgroundResource(android.R.color.transparent) // Resetear color
            }
        }
    }

    private fun calcularIMC(peso: Float, estatura: Float): Float {
        // Fórmula del IMC: peso (kg) / estatura (m)^2
        return peso / (estatura * estatura)
    }

    private fun mostrarRango(imc: Float) {
        var categoria = ""
        var colorFondo = 0

        when {
            imc < 18.5 -> {
                categoria = "Bajo peso"
                colorFondo = R.color.colorYellow // Amarillo para bajo peso
            }
            imc < 25 -> {
                categoria = "Normal"
                colorFondo = R.color.colorGreen // Verde para normal
            }
            imc < 30 -> {
                categoria = "Sobrepeso"
                colorFondo = R.color.colorGreenish // Verdoso para sobrepeso
            }
            imc < 35 -> {
                categoria = "Obesidad grado 1"
                colorFondo = R.color.colorOrange // Naranja para obesidad grado 1
            }
            imc < 40 -> {
                categoria = "Obesidad grado 2"
                colorFondo = R.color.colorRed // Rojo para obesidad grado 2
            }
            else -> {
                categoria = "Obesidad grado 3"
                colorFondo = R.color.colorBrown // Marrón para obesidad grado 3
            }
        }

         tvRango.text = "Rango: $categoria"
         tvRango.setBackgroundResource(colorFondo)
    }
}
