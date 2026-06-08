package com.example.myapplication;

/**
 * A wrapper around a CharArray that can be cleared from memory.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J%\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00110\u0013\u00a2\u0006\u0002\u0010\u0014R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0016"}, d2 = {"Lcom/example/myapplication/SecureString;", "", "chars", "", "([C)V", "length", "", "getLength", "()I", "clear", "", "contentEquals", "", "other", "", "toString", "use", "T", "block", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class SecureString {
    @org.jetbrains.annotations.Nullable()
    private char[] chars;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.myapplication.SecureString.Companion Companion = null;
    
    public SecureString(@org.jetbrains.annotations.Nullable()
    char[] chars) {
        super();
    }
    
    public final int getLength() {
        return 0;
    }
    
    public final void clear() {
    }
    
    /**
     * Use the underlying characters. Be sure to clear any copies made.
     */
    public final <T extends java.lang.Object>T use(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super char[], ? extends T> block) {
        return null;
    }
    
    /**
     * Compares this SecureString to a String.
     * Note: This is primarily for comparison with constants like BuildConfig.
     */
    public final boolean contentEquals(@org.jetbrains.annotations.NotNull()
    java.lang.String other) {
        return false;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/example/myapplication/SecureString$Companion;", "", "()V", "fromString", "Lcom/example/myapplication/SecureString;", "s", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.myapplication.SecureString fromString(@org.jetbrains.annotations.NotNull()
        java.lang.String s) {
            return null;
        }
    }
}