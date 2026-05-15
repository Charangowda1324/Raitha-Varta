package com.raithavarta.ui.flashcard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B5\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/raithavarta/ui/flashcard/FlashCardAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/raithavarta/domain/model/FlashFeedItem;", "Lcom/raithavarta/ui/flashcard/FlashCardAdapter$FlashCardViewHolder;", "languageCode", "", "onFavorite", "Lkotlin/Function1;", "Lcom/raithavarta/data/local/entity/TipCard;", "", "onShare", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "FlashCardViewHolder", "app_debug"})
public final class FlashCardAdapter extends androidx.recyclerview.widget.ListAdapter<com.raithavarta.domain.model.FlashFeedItem, com.raithavarta.ui.flashcard.FlashCardAdapter.FlashCardViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String languageCode = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onFavorite = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onShare = null;
    
    public FlashCardAdapter(@org.jetbrains.annotations.NotNull()
    java.lang.String languageCode, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onFavorite, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onShare) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.raithavarta.ui.flashcard.FlashCardAdapter.FlashCardViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.raithavarta.ui.flashcard.FlashCardAdapter.FlashCardViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/raithavarta/ui/flashcard/FlashCardAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/raithavarta/domain/model/FlashFeedItem;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_debug"})
    static final class DiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.raithavarta.domain.model.FlashFeedItem> {
        @org.jetbrains.annotations.NotNull()
        public static final com.raithavarta.ui.flashcard.FlashCardAdapter.DiffCallback INSTANCE = null;
        
        private DiffCallback() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.raithavarta.domain.model.FlashFeedItem oldItem, @org.jetbrains.annotations.NotNull()
        com.raithavarta.domain.model.FlashFeedItem newItem) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.raithavarta.domain.model.FlashFeedItem oldItem, @org.jetbrains.annotations.NotNull()
        com.raithavarta.domain.model.FlashFeedItem newItem) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/raithavarta/ui/flashcard/FlashCardAdapter$FlashCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/raithavarta/databinding/ItemFlashcardBinding;", "languageCode", "", "onFavorite", "Lkotlin/Function1;", "Lcom/raithavarta/data/local/entity/TipCard;", "", "onShare", "(Lcom/raithavarta/databinding/ItemFlashcardBinding;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "dateFormat", "Ljava/text/SimpleDateFormat;", "actionLabel", "actionType", "Lcom/raithavarta/data/local/entity/ActionType;", "bind", "item", "Lcom/raithavarta/domain/model/FlashFeedItem;", "bindStory", "story", "Lcom/raithavarta/data/local/entity/SuccessStory;", "bindTip", "card", "playFavoriteAnimation", "Landroid/animation/AnimatorSet;", "app_debug"})
    public static final class FlashCardViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.raithavarta.databinding.ItemFlashcardBinding binding = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String languageCode = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onFavorite = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onShare = null;
        @org.jetbrains.annotations.NotNull()
        private final java.text.SimpleDateFormat dateFormat = null;
        
        public FlashCardViewHolder(@org.jetbrains.annotations.NotNull()
        com.raithavarta.databinding.ItemFlashcardBinding binding, @org.jetbrains.annotations.NotNull()
        java.lang.String languageCode, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onFavorite, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.raithavarta.data.local.entity.TipCard, kotlin.Unit> onShare) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.raithavarta.domain.model.FlashFeedItem item) {
        }
        
        private final void bindTip(com.raithavarta.data.local.entity.TipCard card) {
        }
        
        private final void bindStory(com.raithavarta.data.local.entity.SuccessStory story) {
        }
        
        private final android.animation.AnimatorSet playFavoriteAnimation() {
            return null;
        }
        
        private final java.lang.String actionLabel(com.raithavarta.data.local.entity.ActionType actionType) {
            return null;
        }
    }
}