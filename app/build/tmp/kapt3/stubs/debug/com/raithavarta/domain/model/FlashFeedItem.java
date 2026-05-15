package com.raithavarta.domain.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/raithavarta/domain/model/FlashFeedItem;", "", "()V", "Story", "Tip", "Lcom/raithavarta/domain/model/FlashFeedItem$Story;", "Lcom/raithavarta/domain/model/FlashFeedItem$Tip;", "app_debug"})
public abstract class FlashFeedItem {
    
    private FlashFeedItem() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/raithavarta/domain/model/FlashFeedItem$Story;", "Lcom/raithavarta/domain/model/FlashFeedItem;", "story", "Lcom/raithavarta/data/local/entity/SuccessStory;", "(Lcom/raithavarta/data/local/entity/SuccessStory;)V", "getStory", "()Lcom/raithavarta/data/local/entity/SuccessStory;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class Story extends com.raithavarta.domain.model.FlashFeedItem {
        @org.jetbrains.annotations.NotNull()
        private final com.raithavarta.data.local.entity.SuccessStory story = null;
        
        public Story(@org.jetbrains.annotations.NotNull()
        com.raithavarta.data.local.entity.SuccessStory story) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.data.local.entity.SuccessStory getStory() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.data.local.entity.SuccessStory component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.domain.model.FlashFeedItem.Story copy(@org.jetbrains.annotations.NotNull()
        com.raithavarta.data.local.entity.SuccessStory story) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/raithavarta/domain/model/FlashFeedItem$Tip;", "Lcom/raithavarta/domain/model/FlashFeedItem;", "card", "Lcom/raithavarta/data/local/entity/TipCard;", "(Lcom/raithavarta/data/local/entity/TipCard;)V", "getCard", "()Lcom/raithavarta/data/local/entity/TipCard;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class Tip extends com.raithavarta.domain.model.FlashFeedItem {
        @org.jetbrains.annotations.NotNull()
        private final com.raithavarta.data.local.entity.TipCard card = null;
        
        public Tip(@org.jetbrains.annotations.NotNull()
        com.raithavarta.data.local.entity.TipCard card) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.data.local.entity.TipCard getCard() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.data.local.entity.TipCard component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.raithavarta.domain.model.FlashFeedItem.Tip copy(@org.jetbrains.annotations.NotNull()
        com.raithavarta.data.local.entity.TipCard card) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}