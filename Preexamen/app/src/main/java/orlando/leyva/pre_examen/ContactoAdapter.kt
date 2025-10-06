package orlando.leyva.pre_examen

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ContactoAdapter(private val contactos: List<Contacto>) :
    RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    class ContactoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombreCompleto: TextView = view.findViewById(R.id.tvNombreCompleto)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvNumero: TextView = view.findViewById(R.id.tvNumero)
        val btnAction: Button = view.findViewById(R.id.btnVer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        val contacto = contactos[position]
        holder.tvNombreCompleto.text = "${contacto.nombre} ${contacto.apellido}"
        holder.tvFecha.text = "Fecha: ${contacto.fecha}"
        holder.tvNumero.text = "Teléfono: ${contacto.telefono}"

        holder.btnAction.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalleActivity::class.java)

            intent.putExtra("nombre", "${contacto.nombre} ${contacto.apellido}")
            intent.putExtra("fecha", contacto.fecha)
            intent.putExtra("telefono", contacto.telefono)

            context.startActivity(intent)
        }
    }

    override fun getItemCount() = contactos.size
}
