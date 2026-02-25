package com.coolonion.onionmoney.presentation.settings;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/coolonion/onionmoney/presentation/settings/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "aiConfigDao", "Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;", "recordRepository", "Lcom/coolonion/onionmoney/domain/repository/RecordRepository;", "(Lcom/coolonion/onionmoney/data/local/dao/AiConfigDao;Lcom/coolonion/onionmoney/domain/repository/RecordRepository;)V", "<set-?>", "", "apiKey", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "apiKey$delegate", "Landroidx/compose/runtime/MutableState;", "backupStatus", "getBackupStatus", "setBackupStatus", "backupStatus$delegate", "clearStatus", "", "exportData", "outputStream", "Ljava/io/OutputStream;", "importData", "inputStream", "Ljava/io/InputStream;", "onApiKeyChange", "newValue", "saveApiKey", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.data.local.dao.AiConfigDao aiConfigDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.domain.repository.RecordRepository recordRepository = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState apiKey$delegate = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState backupStatus$delegate = null;
    
    @javax.inject.Inject
    public SettingsViewModel(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.data.local.dao.AiConfigDao aiConfigDao, @org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.domain.repository.RecordRepository recordRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getApiKey() {
        return null;
    }
    
    private final void setApiKey(java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String getBackupStatus() {
        return null;
    }
    
    private final void setBackupStatus(java.lang.String p0) {
    }
    
    public final void onApiKeyChange(@org.jetbrains.annotations.NotNull
    java.lang.String newValue) {
    }
    
    public final void saveApiKey() {
    }
    
    public final void exportData(@org.jetbrains.annotations.NotNull
    java.io.OutputStream outputStream) {
    }
    
    public final void importData(@org.jetbrains.annotations.NotNull
    java.io.InputStream inputStream) {
    }
    
    public final void clearStatus() {
    }
}