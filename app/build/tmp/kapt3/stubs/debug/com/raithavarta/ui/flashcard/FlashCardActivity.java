package com.raithavarta.ui.flashcard;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/raithavarta/ui/flashcard/FlashCardActivity;", "Lcom/raithavarta/ui/BaseActivity;", "()V", "adapter", "Lcom/raithavarta/ui/flashcard/FlashCardAdapter;", "getAdapter", "()Lcom/raithavarta/ui/flashcard/FlashCardAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "binding", "Lcom/raithavarta/databinding/ActivityFlashCardBinding;", "currentLanguage", "", "smsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "viewModel", "Lcom/raithavarta/ui/flashcard/FlashCardViewModel;", "getViewModel", "()Lcom/raithavarta/ui/flashcard/FlashCardViewModel;", "viewModel$delegate", "checkSmsPermission", "", "loadProfilePhoto", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "sendSmsAlert", "setupCropChips", "app_debug"})
public final class FlashCardActivity extends com.raithavarta.ui.BaseActivity {
    private com.raithavarta.databinding.ActivityFlashCardBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy adapter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> smsPermissionLauncher = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentLanguage;
    
    public FlashCardActivity() {
        super();
    }
    
    private final com.raithavarta.ui.flashcard.FlashCardViewModel getViewModel() {
        return null;
    }
    
    private final com.raithavarta.ui.flashcard.FlashCardAdapter getAdapter() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadProfilePhoto() {
    }
    
    private final void checkSmsPermission() {
    }
    
    private final void sendSmsAlert() {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void setupCropChips() {
    }
}