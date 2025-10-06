package orlando.leyva.pre_examen

object ContactoAñadir {
    private val listaContacto=mutableListOf<Contacto>()
    fun agregarContacto(contacto: Contacto){
        listaContacto.add(contacto)
    }
    fun obtenerContactos():List<Contacto>{
        return listaContacto
    }
}