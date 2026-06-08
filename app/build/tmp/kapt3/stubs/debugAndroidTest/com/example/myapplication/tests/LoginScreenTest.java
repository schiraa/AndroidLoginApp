package com.example.myapplication.tests;

@org.junit.runner.RunWith(value = androidx.test.ext.junit.runners.AndroidJUnit4.class)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0010H\u0007J\b\u0010\u0012\u001a\u00020\u0010H\u0007J\b\u0010\u0013\u001a\u00020\u0010H\u0007J\b\u0010\u0014\u001a\u00020\u0010H\u0007J\b\u0010\u0015\u001a\u00020\u0010H\u0007J\b\u0010\u0016\u001a\u00020\u0010H\u0007J\b\u0010\u0017\u001a\u00020\u0010H\u0007J\b\u0010\u0018\u001a\u00020\u0010H\u0007J\b\u0010\u0019\u001a\u00020\u0010H\u0007J\b\u0010\u001a\u001a\u00020\u0010H\u0007J\b\u0010\u001b\u001a\u00020\u0010H\u0007R\u0013\u0010\u0003\u001a\u00020\u00048G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/example/myapplication/tests/LoginScreenTest;", "", "()V", "composeRule", "Landroidx/compose/ui/test/junit4/ComposeContentTestRule;", "getComposeRule", "()Landroidx/compose/ui/test/junit4/ComposeContentTestRule;", "fakeViewModel", "Lcom/example/myapplication/stubs/FakeLoginViewModel;", "loginScreenActions", "Lcom/example/myapplication/actions/LoginScreenActions;", "navController", "Landroidx/navigation/testing/TestNavHostController;", "successScreenActions", "Lcom/example/myapplication/actions/SuccessScreenActions;", "credentials_are_prefilled_when_remembered", "", "initialState_isCorrect", "loginScreen_displaysAllUIElements", "loginScreen_loadingStateDisablesButton", "loginScreen_userCanTypeInFields", "login_afterLockOutReset", "login_shows_error_message", "login_shows_loading", "login_shows_locked_message", "login_shows_offline_message", "remember_me_toggle_updates_state", "setup", "app_debugAndroidTest"})
public final class LoginScreenTest {
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.test.junit4.ComposeContentTestRule composeRule = null;
    private com.example.myapplication.stubs.FakeLoginViewModel fakeViewModel;
    private com.example.myapplication.actions.LoginScreenActions loginScreenActions;
    private com.example.myapplication.actions.SuccessScreenActions successScreenActions;
    private androidx.navigation.testing.TestNavHostController navController;
    
    public LoginScreenTest() {
        super();
    }
    
    @org.junit.Rule()
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.test.junit4.ComposeContentTestRule getComposeRule() {
        return null;
    }
    
    @org.junit.Before()
    public final void setup() {
    }
    
    @org.junit.Test()
    public final void initialState_isCorrect() {
    }
    
    @org.junit.Test()
    public final void loginScreen_displaysAllUIElements() {
    }
    
    @org.junit.Test()
    public final void loginScreen_userCanTypeInFields() {
    }
    
    @org.junit.Test()
    public final void loginScreen_loadingStateDisablesButton() {
    }
    
    @org.junit.Test()
    public final void login_shows_loading() {
    }
    
    @org.junit.Test()
    public final void login_shows_error_message() {
    }
    
    @org.junit.Test()
    public final void login_shows_locked_message() {
    }
    
    @org.junit.Test()
    public final void login_shows_offline_message() {
    }
    
    @org.junit.Test()
    public final void remember_me_toggle_updates_state() {
    }
    
    @org.junit.Test()
    public final void credentials_are_prefilled_when_remembered() {
    }
    
    @org.junit.Test()
    public final void login_afterLockOutReset() {
    }
}