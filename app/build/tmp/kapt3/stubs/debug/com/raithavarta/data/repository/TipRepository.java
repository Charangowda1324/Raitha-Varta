package com.raithavarta.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\bJ\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/raithavarta/data/repository/TipRepository;", "", "tipCardDao", "Lcom/raithavarta/data/local/dao/TipCardDao;", "successStoryDao", "Lcom/raithavarta/data/local/dao/SuccessStoryDao;", "(Lcom/raithavarta/data/local/dao/TipCardDao;Lcom/raithavarta/data/local/dao/SuccessStoryDao;)V", "observeFavorites", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/raithavarta/data/local/entity/TipCard;", "observeSuccessStories", "Lcom/raithavarta/data/local/entity/SuccessStory;", "observeTips", "cropType", "", "setFavorite", "", "cardId", "", "isFavorite", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class TipRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.data.local.dao.TipCardDao tipCardDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.data.local.dao.SuccessStoryDao successStoryDao = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CROP_ALL = "All";
    @org.jetbrains.annotations.NotNull()
    public static final com.raithavarta.data.repository.TipRepository.Companion Companion = null;
    
    @javax.inject.Inject()
    public TipRepository(@org.jetbrains.annotations.NotNull()
    com.raithavarta.data.local.dao.TipCardDao tipCardDao, @org.jetbrains.annotations.NotNull()
    com.raithavarta.data.local.dao.SuccessStoryDao successStoryDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.data.local.entity.TipCard>> observeTips(@org.jetbrains.annotations.NotNull()
    java.lang.String cropType) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.data.local.entity.TipCard>> observeFavorites() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.data.local.entity.SuccessStory>> observeSuccessStories() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setFavorite(long cardId, boolean isFavorite, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/raithavarta/data/repository/TipRepository$Companion;", "", "()V", "CROP_ALL", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}