package com.lnevala.nhlscores.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/** The public, undocumented stats API behind nhl.com/stats. */
interface NhlStatsApi {
    /**
     * [position] is "skater" or "goalie"; [filter] is a Cayenne expression, such as [nationalityFilter] makes.
     * Returns one page of players from [start] on, and how many match in all.
     * The API refuses the request if any of these parameters is left out.
     */
    @GET("stats/rest/en/{position}/bios")
    suspend fun bios(
        @Path("position") position: String,
        @Query("cayenneExp") filter: String,
        @Query("start") start: Int = 0,
        @Query("limit") limit: Int = PAGE_SIZE,
        @Query("sort") sort: String = BY_PLAYER_ID,
        @Query("isAggregate") isAggregate: Boolean = true,
        @Query("isGame") isGame: Boolean = false,
    ): PlayerBiosDto

    companion object {
        const val BASE_URL = "https://api.nhle.com/"

        /** The most players the API returns at once; it caps larger limits, -1 included, to this for now. */
        const val PAGE_SIZE = 100

        /** A fixed order, so that pages don't overlap or skip players. */
        const val BY_PLAYER_ID = """[{"property":"playerId","direction":"ASC"}]"""

        /**
         * Every regular-season player of a nationality, e.g. "FIN", from the NHL's first season on.
         * The API wants a game type and a season range, with the terms in this order.
         */
        fun nationalityFilter(nationalityCode: String) =
            "gameTypeId=2 and nationalityCode=\"$nationalityCode\" and seasonId<=20992100 and seasonId>=19171918"
    }
}
