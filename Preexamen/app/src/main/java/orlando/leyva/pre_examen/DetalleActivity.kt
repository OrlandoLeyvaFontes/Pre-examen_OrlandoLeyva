package orlando.leyva.pre_examen

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val nombre = intent.getStringExtra("nombre")
        val fecha = intent.getStringExtra("fecha")
        val telefono = intent.getStringExtra("telefono")

        findViewById<TextView>(R.id.tvDetalleNombre).text = "Nombre: $nombre"
        findViewById<TextView>(R.id.tvDetalleFecha).text = "Fecha: $fecha"
        findViewById<TextView>(R.id.tvDetalleTelefono).text = "Teléfono: $telefono"

        findViewById<Button>(R.id.btnCerrar).setOnClickListener {
            finish()
        }
    }
}