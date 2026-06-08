package com.example.myapplication;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 32\u00020\u0001:\u00013B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\'H\u0002J \u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\'2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020%H\u0016J\u0006\u0010-\u001a\u00020#J\u0006\u0010.\u001a\u00020#J\b\u0010/\u001a\u00020#H\u0002J\b\u00100\u001a\u00020#H\u0016J\u0010\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u0015H\u0002R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8D@DX\u0084\u000e\u00a2\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00158B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!\u00a8\u00064"}, d2 = {"Lcom/example/myapplication/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/example/myapplication/AuthRepository;", "networkMonitor", "Lcom/example/myapplication/NetworkMonitor;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/example/myapplication/AuthRepository;Lcom/example/myapplication/NetworkMonitor;Landroidx/lifecycle/SavedStateHandle;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/myapplication/LoginUiState;", "get_uiState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "value", "", "failedAttempts", "getFailedAttempts", "()I", "setFailedAttempts", "(I)V", "", "lockoutEndTime", "getLockoutEndTime", "()J", "setLockoutEndTime", "(J)V", "lockoutJob", "Lkotlinx/coroutines/Job;", "maxAttempts", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "checkLockoutOnStart", "", "isValidEmail", "", "email", "", "login", "username", "password", "Lcom/example/myapplication/SecureString;", "rememberMe", "logout", "resetLockout", "resetLockoutInternal", "resetState", "startLockoutTimer", "endTime", "Companion", "app_debug"})
public class LoginViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.NetworkMonitor networkMonitor = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.SavedStateHandle savedStateHandle = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.myapplication.LoginUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.myapplication.LoginUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_FAILED_ATTEMPTS = "failed_attempts";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LOCKOUT_END_TIME = "lockout_end_time";
    @java.lang.Deprecated()
    public static final long LOCKOUT_DURATION_MS = 30000L;
    @java.lang.Deprecated()
    public static final int MIN_PASSWORD_LENGTH = 6;
    private final int maxAttempts = 3;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job lockoutJob;
    @org.jetbrains.annotations.NotNull()
    private static final com.example.myapplication.LoginViewModel.Companion Companion = null;
    
    public LoginViewModel(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.NetworkMonitor networkMonitor, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    protected final kotlinx.coroutines.flow.MutableStateFlow<com.example.myapplication.LoginUiState> get_uiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.myapplication.LoginUiState> getUiState() {
        return null;
    }
    
    protected final int getFailedAttempts() {
        return 0;
    }
    
    protected final void setFailedAttempts(int value) {
    }
    
    private final long getLockoutEndTime() {
        return 0L;
    }
    
    private final void setLockoutEndTime(long value) {
    }
    
    private final void checkLockoutOnStart() {
    }
    
    private final void startLockoutTimer(long endTime) {
    }
    
    private final void resetLockoutInternal() {
    }
    
    private final boolean isValidEmail(java.lang.String email) {
        return false;
    }
    
    public void login(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.SecureString password, boolean rememberMe) {
    }
    
    public final void logout() {
    }
    
    public final void resetLockout() {
    }
    
    public void resetState() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/example/myapplication/LoginViewModel$Companion;", "", "()V", "KEY_FAILED_ATTEMPTS", "", "KEY_LOCKOUT_END_TIME", "LOCKOUT_DURATION_MS", "", "MIN_PASSWORD_LENGTH", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}