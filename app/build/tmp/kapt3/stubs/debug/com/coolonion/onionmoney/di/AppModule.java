package com.coolonion.onionmoney.di;

@dagger.Module
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\nH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0007\u00a8\u0006\u0015"}, d2 = {"Lcom/coolonion/onionmoney/di/AppModule;", "", "()V", "provideAiConfigDao", "Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;", "db", "Lcom/coolonion/onionmoney/data/local/AppDatabase;", "provideAiRepository", "Lcom/coolonion/onionmoney/domain/repository/AiRepository;", "api", "Lcom/coolonion/onionmoney/data/remote/DeepSeekApi;", "configDao", "provideAppDatabase", "app", "Landroid/app/Application;", "provideDeepSeekApi", "provideRecordDao", "Lcom/coolonion/onionmoney/data/local/dao/RecordDao;", "provideRecordRepository", "Lcom/coolonion/onionmoney/domain/repository/RecordRepository;", "dao", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull
    public static final com.coolonion.onionmoney.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.data.local.AppDatabase provideAppDatabase(@org.jetbrains.annotations.NotNull
    android.app.Application app) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.data.local.dao.RecordDao provideRecordDao(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.data.local.dao.AiConfigDao provideAiConfigDao(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.data.remote.DeepSeekApi provideDeepSeekApi() {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.domain.repository.RecordRepository provideRecordRepository(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.dao.RecordDao dao) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.coolonion.onionmoney.domain.repository.AiRepository provideAiRepository(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.remote.DeepSeekApi api, @org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.dao.AiConfigDao configDao) {
        return null;
    }
}