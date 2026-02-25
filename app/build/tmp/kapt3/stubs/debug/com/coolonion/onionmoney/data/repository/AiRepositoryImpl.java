package com.coolonion.onionmoney.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0002\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0018"}, d2 = {"Lcom/coolonion/onionmoney/data/repository/AiRepositoryImpl;", "Lcom/coolonion/onionmoney/domain/repository/AiRepository;", "api", "Lcom/coolonion/onionmoney/data/remote/DeepSeekApi;", "configDao", "Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;", "(Lcom/coolonion/onionmoney/data/remote/DeepSeekApi;Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;)V", "dateFormat", "Ljava/text/SimpleDateFormat;", "gson", "Lcom/google/gson/Gson;", "isConfigured", "Lkotlinx/coroutines/flow/Flow;", "", "parseTransaction", "Lkotlin/Result;", "Lcom/coolonion/onionmoney/domain/model/AiParsingResult;", "input", "", "parseTransaction-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateApiKey", "", "apiKey", "app_debug"})
public final class AiRepositoryImpl implements com.coolonion.onionmoney.domain.repository.AiRepository {
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.data.remote.DeepSeekApi api = null;
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.data.local.dao.AiConfigDao configDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull
    private final java.text.SimpleDateFormat dateFormat = null;
    
    @javax.inject.Inject
    public AiRepositoryImpl(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.remote.DeepSeekApi api, @org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.dao.AiConfigDao configDao) {
        super();
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> isConfigured() {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updateApiKey(@org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}