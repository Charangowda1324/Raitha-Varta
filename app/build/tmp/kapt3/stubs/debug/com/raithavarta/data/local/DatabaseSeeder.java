package com.raithavarta.data.local;

/**
 * Seeds bilingual, KVK-style starter data so the app is useful offline from first launch.
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0002J\u000e\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/raithavarta/data/local/DatabaseSeeder;", "", "tipCardDao", "Lcom/raithavarta/data/local/dao/TipCardDao;", "successStoryDao", "Lcom/raithavarta/data/local/dao/SuccessStoryDao;", "(Lcom/raithavarta/data/local/dao/TipCardDao;Lcom/raithavarta/data/local/dao/SuccessStoryDao;)V", "sampleStories", "", "Lcom/raithavarta/data/local/entity/SuccessStory;", "sampleTipCards", "Lcom/raithavarta/data/local/entity/TipCard;", "seedIfEmpty", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DatabaseSeeder {
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.data.local.dao.TipCardDao tipCardDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.data.local.dao.SuccessStoryDao successStoryDao = null;
    
    @javax.inject.Inject()
    public DatabaseSeeder(@org.jetbrains.annotations.NotNull()
    com.raithavarta.data.local.dao.TipCardDao tipCardDao, @org.jetbrains.annotations.NotNull()
    com.raithavarta.data.local.dao.SuccessStoryDao successStoryDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedIfEmpty(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.util.List<com.raithavarta.data.local.entity.TipCard> sampleTipCards() {
        return null;
    }
    
    private final java.util.List<com.raithavarta.data.local.entity.SuccessStory> sampleStories() {
        return null;
    }
}