package com.coolonion.onionmoney.presentation.add_record;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001e"}, d2 = {"Lcom/coolonion/onionmoney/presentation/add_record/AddRecordViewModel;", "Landroidx/lifecycle/ViewModel;", "aiRepository", "Lcom/coolonion/onionmoney/domain/repository/AiRepository;", "recordRepository", "Lcom/coolonion/onionmoney/domain/repository/RecordRepository;", "(Lcom/coolonion/onionmoney/domain/repository/AiRepository;Lcom/coolonion/onionmoney/domain/repository/RecordRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/coolonion/onionmoney/presentation/add_record/AddRecordState;", "<set-?>", "", "input", "getInput", "()Ljava/lang/String;", "setInput", "(Ljava/lang/String;)V", "input$delegate", "Landroidx/compose/runtime/MutableState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onClearError", "", "onClearSuccess", "onConfirmClick", "onInputChange", "newValue", "onParseClick", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class AddRecordViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.domain.repository.AiRepository aiRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.coolonion.onionmoney.domain.repository.RecordRepository recordRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.coolonion.onionmoney.presentation.add_record.AddRecordState> _state = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.coolonion.onionmoney.presentation.add_record.AddRecordState> state = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState input$delegate = null;
    
    @javax.inject.Inject
    public AddRecordViewModel(@org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.domain.repository.AiRepository aiRepository, @org.jetbrains.annotations.NotNull
    com.coolonion.onionmoney.domain.repository.RecordRepository recordRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.coolonion.onionmoney.presentation.add_record.AddRecordState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getInput() {
        return null;
    }
    
    private final void setInput(java.lang.String p0) {
    }
    
    public final void onInputChange(@org.jetbrains.annotations.NotNull
    java.lang.String newValue) {
    }
    
    public final void onParseClick() {
    }
    
    public final void onConfirmClick() {
    }
    
    public final void onClearError() {
    }
    
    public final void onClearSuccess() {
    }
}