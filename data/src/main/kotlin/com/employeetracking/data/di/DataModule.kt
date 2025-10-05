package com.employeetracking.data.di

import android.content.Context
import androidx.room.Room
import com.employeetracking.core.network.WebSocketClient
import com.employeetracking.data.local.database.AppDatabase
import com.employeetracking.data.local.preferences.AppPreferences
import com.employeetracking.data.remote.api.*
import com.employeetracking.data.remote.websocket.RealtimeService
import com.employeetracking.data.remote.supabase.SupabaseMessagingClient
import com.employeetracking.data.repositories.AuthRepositoryImpl
import com.employeetracking.data.repositories.LocationRepositoryImpl
import com.employeetracking.data.repositories.MonitoringRepositoryImpl
import com.employeetracking.data.repositories.MessagingRepositoryImpl
import com.employeetracking.data.repositories.SyncRepositoryImpl
import com.employeetracking.data.repositories.NotificationRepositoryImpl
import com.employeetracking.domain.repositories.AuthRepository
import com.employeetracking.domain.repositories.LocationRepository
import com.employeetracking.domain.repositories.MonitoringRepository
import com.employeetracking.domain.repositories.MessagingRepository
import com.employeetracking.domain.repositories.SyncRepository
import com.employeetracking.domain.repositories.NotificationRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "employee_tracker_db"
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideAppPreferences(@ApplicationContext context: Context): AppPreferences {
        return AppPreferences(context)
    }
    
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://your-api-base-url.com/api/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    // API Services
    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }
    
    @Provides
    @Singleton
    fun provideLocationApi(retrofit: Retrofit): LocationApi {
        return retrofit.create(LocationApi::class.java)
    }
    
    @Provides
    @Singleton
    fun provideEmployeeApi(retrofit: Retrofit): EmployeeApi {
        return retrofit.create(EmployeeApi::class.java)
    }
    
    @Provides
    @Singleton
    fun provideAlertApi(retrofit: Retrofit): AlertApi {
        return retrofit.create(AlertApi::class.java)
    }
    
    @Provides
    @Singleton
    fun provideAnalyticsApi(retrofit: Retrofit): AnalyticsApi {
        return retrofit.create(AnalyticsApi::class.java)
    }
    
    // WebSocket and Real-time Services
    @Provides
    @Singleton
    fun provideWebSocketClient(): WebSocketClient {
        return WebSocketClient(com.employeetracking.core.utils.Logger())
    }
    
    @Provides
    @Singleton
    fun provideRealtimeService(webSocketClient: WebSocketClient): RealtimeService {
        return RealtimeService(webSocketClient, com.employeetracking.core.utils.Logger())
    }
    
    @Provides
    @Singleton
    fun provideSupabaseMessagingClient(): SupabaseMessagingClient {
        return SupabaseMessagingClient(com.employeetracking.core.utils.Logger())
    }
    
    // Repository Implementations
    @Provides
    @Singleton
    fun provideAuthRepository(
        authApi: AuthApi,
        appPreferences: AppPreferences
    ): AuthRepository = AuthRepositoryImpl(authApi, appPreferences)
    
    @Provides
    @Singleton
    fun provideLocationRepository(
        locationApi: LocationApi,
        appDatabase: AppDatabase,
        realtimeService: RealtimeService
    ): LocationRepository = LocationRepositoryImpl(locationApi, appDatabase, realtimeService)
    
    @Provides
    @Singleton
    fun provideMonitoringRepository(
        appDatabase: AppDatabase
    ): MonitoringRepository = MonitoringRepositoryImpl(appDatabase)
    
    @Provides
    @Singleton
    fun provideMessagingRepository(
        supabaseMessagingClient: SupabaseMessagingClient,
        appDatabase: AppDatabase
    ): MessagingRepository = MessagingRepositoryImpl(supabaseMessagingClient, appDatabase)
    
    @Provides
    @Singleton
    fun provideSyncRepository(
        appDatabase: AppDatabase
    ): SyncRepository = SyncRepositoryImpl(appDatabase)
    
    @Provides
    @Singleton
    fun provideNotificationRepository(
        @ApplicationContext context: Context,
        supabaseMessagingClient: SupabaseMessagingClient
    ): NotificationRepository = NotificationRepositoryImpl(context, supabaseMessagingClient)
}
