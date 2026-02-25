package com.coolonion.onionmoney.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\'J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\n"}, d2 = {"Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;", "", "getAiConfig", "Lkotlinx/coroutines/flow/Flow;", "Lcom/coolonion/onionmoney/data/local/entity/AiApiConfigEntity;", "insertAiConfig", "", "config", "(Lcom/coolonion/onionmoney/data/local/entity/AiApiConfigEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAiConfig", "app_debug"})
@androidx.room.Dao
public abstract interface AiConfigDao {
    
    @androidx.room.Query(value = "SELECT * FROM ai_api_configs LIMIT 1")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity> getAiConfig();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertAiConfig(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity config, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateAiConfig(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity config, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}