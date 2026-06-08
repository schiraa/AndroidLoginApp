package com.example.myapplication.tests;

@org.junit.runner.RunWith(value = androidx.test.ext.junit.runners.AndroidJUnit4.class)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u000eH\u0007J\b\u0010\u0010\u001a\u00020\u000eH\u0007J\b\u0010\u0011\u001a\u00020\u000eH\u0007R\u0013\u0010\u0003\u001a\u00020\u00048G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/example/myapplication/tests/SuccessScreenTest;", "", "()V", "composeRule", "Landroidx/compose/ui/test/junit4/ComposeContentTestRule;", "getComposeRule", "()Landroidx/compose/ui/test/junit4/ComposeContentTestRule;", "loginScreenActions", "Lcom/example/myapplication/actions/LoginScreenActions;", "navController", "Landroidx/navigation/testing/TestNavHostController;", "successScreenActions", "Lcom/example/myapplication/actions/SuccessScreenActions;", "setup", "", "successScreen_displaysAppBarTitle", "successScreen_displaysSuccessMessage", "successScreen_logoutButtonNavigatesToLogin", "app_debugAndroidTest"})
public final class SuccessScreenTest {
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.test.junit4.ComposeContentTestRule composeRule = null;
    private androidx.navigation.testing.TestNavHostController navController;
    private com.example.myapplication.actions.SuccessScreenActions successScreenActions;
    private com.example.myapplication.actions.LoginScreenActions loginScreenActions;
    
    public SuccessScreenTest() {
        super();
    }
    
    @org.junit.Rule()
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.test.junit4.ComposeContentTestRule getComposeRule() {
        return null;
    }
    
    @org.junit.Before()
    @android.annotation.SuppressLint(value = {"ViewModelConstructorInComposable"})
    public final void setup() {
    }
    
    @org.junit.Test()
    public final void successScreen_displaysSuccessMessage() {
    }
    
    @org.junit.Test()
    public final void successScreen_displaysAppBarTitle() {
    }
    
    @org.junit.Test()
    public final void successScreen_logoutButtonNavigatesToLogin() {
    }
}