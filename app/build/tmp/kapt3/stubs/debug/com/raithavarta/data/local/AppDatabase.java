package com.raithavarta.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/raithavarta/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "expertQueryDao", "Lcom/raithavarta/data/local/dao/ExpertQueryDao;", "successStoryDao", "Lcom/raithavarta/data/local/dao/SuccessStoryDao;", "tipCardDao", "Lcom/raithavarta/data/local/dao/TipCardDao;", "app_debug"})
@androidx.room.Database(entities = {com.raithavarta.data.local.entity.TipCard.class, com.raithavarta.data.local.entity.SuccessStory.class, com.raithavarta.data.local.entity.ExpertQuery.class}, version = 1, exportSchema = true)
@androidx.room.TypeConverters(value = {com.raithavarta.data.local.Converters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.raithavarta.data.local.dao.TipCardDao tipCardDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.raithavarta.data.local.dao.SuccessStoryDao successStoryDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.raithavarta.data.local.dao.ExpertQueryDao expertQueryDao();
}