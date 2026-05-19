package ni.edu.uam.registrocarrera.data.remote

import ni.edu.uam.registrocarrera.data.model.Carrera
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface CarreraApi {

    @GET("api/carreras")
    suspend fun listar (): List<Carrera>

    @POST("api/carreras")
    suspend fun registrar(@Body carrera: Carrera): Carrera
}