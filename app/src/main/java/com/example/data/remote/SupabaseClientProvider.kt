package com.example.data.remote

import com.example.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage
import io.ktor.client.engine.okhttp.OkHttp

object SupabaseClientProvider {

  private const val PLACEHOLDER_URL = "YOUR_SUPABASE_URL"
  private const val PLACEHOLDER_KEY = "YOUR_SUPABASE_ANON_KEY"

  val supabaseUrl: String
    get() = BuildConfig.SUPABASE_URL.trim()

  val supabaseAnonKey: String
    get() = BuildConfig.SUPABASE_ANON_KEY.trim()

  val isConfigured: Boolean
    get() =
      supabaseUrl.startsWith("https://") &&
        supabaseUrl != PLACEHOLDER_URL &&
        supabaseAnonKey.isNotEmpty() &&
        supabaseAnonKey != PLACEHOLDER_KEY

  val client: SupabaseClient? by lazy {
    if (!isConfigured) return@lazy null
    createSupabaseClient(supabaseUrl = supabaseUrl, supabaseKey = supabaseAnonKey) {
      httpEngine = OkHttp.create()
      install(Auth)
      install(Postgrest)
      install(Realtime)
      install(Storage)
    }
  }
}
