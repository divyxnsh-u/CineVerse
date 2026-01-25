package com.mycompany.cineverse

// TvMazeApiService.kt

import com.mycompany.cineverse.cast.Cast
import com.mycompany.cineverse.crew.Crew
import com.mycompany.cineverse.image.Img
import com.mycompany.cineverse.search.Search
import com.mycompany.cineverse.show.Show
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TvMazeApiService {
    @GET("shows/{showId}")
    suspend fun getShowDetails(@Path("showId") showId: Int): Show
    @GET("shows/{showId}/cast")
    suspend fun getCastDetails(@Path("showId") personId: Int):Cast
    @GET("shows/{showId}/crew")
    suspend fun getCrewDetails(@Path("showId") personId: Int): Crew
    @GET("shows/{showId}/images")
    suspend fun getImages(@Path("showId") personId: Int): Img
    @GET("search/shows")
    suspend fun searchShows(@Query("q") query: String): Search
}
