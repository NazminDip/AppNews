import com.example.mynews_app.model.NewsResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("top-headlines/category/{category}/{country}.json")
    fun getTopHeadlines(
        @Path("category") category: String,
        @Path("country") country: String
    ): Call<NewsResponse>


    @GET("top-headlines/")
    fun getTopHeadlines1(
        @Path("category") category: String,
        @Path("country") country: String
    ): Call<NewsResponse>
}