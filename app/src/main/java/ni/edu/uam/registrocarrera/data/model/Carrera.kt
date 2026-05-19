package ni.edu.uam.registrocarrera.data.model

data class Carrera (
    val id : Long = 0,
    val nombre : String = "",
    val descripcion : String = "",
    val costo : Double = 0.0,
    val categoria: String = "Todas",
    val modalidad: String = "Presencial",
    val duracion: String = "5 años"
)


