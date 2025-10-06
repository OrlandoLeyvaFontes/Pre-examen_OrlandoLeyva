package orlando.leyva.pre_examen

import android.app.ListActivity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txNombre=findViewById<EditText>(R.id.tx_nombre)
        val txApellido=findViewById<EditText>(R.id.tx_apellido)
        val txFecha=findViewById<EditText>(R.id.tx_fecha)
        val txNumero=findViewById<EditText>(R.id.tx_numero)
        val btnRegresar=findViewById<Button>(R.id.bt_regresar)
        btnRegresar.setOnClickListener {
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)

        }
val btnAgregar=findViewById<Button>(R.id.bt_agregar)
            btnAgregar.setOnClickListener {
                val nombre = txNombre.text.toString().trim()
                val apellido = txApellido.text.toString().trim()
                val fecha = txFecha.text.toString().trim()
                val numero = txNumero.text.toString().trim()
                val nuevoContacto = Contacto(nombre, apellido, fecha, numero)
                ContactoAñadir.agregarContacto(nuevoContacto)
                Toast.makeText(this, "Se ha agregado correctamente", Toast.LENGTH_SHORT).show()
                txNombre.text.clear()
                txApellido.text.clear()
                txFecha.text.clear()
                txNumero.text.clear()
            }

    }
}