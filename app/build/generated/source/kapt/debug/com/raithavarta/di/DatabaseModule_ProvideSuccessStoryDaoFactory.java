package com.raithavarta.di;

import com.raithavarta.data.local.AppDatabase;
import com.raithavarta.data.local.dao.SuccessStoryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class DatabaseModule_ProvideSuccessStoryDaoFactory implements Factory<SuccessStoryDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideSuccessStoryDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SuccessStoryDao get() {
    return provideSuccessStoryDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideSuccessStoryDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideSuccessStoryDaoFactory(databaseProvider);
  }

  public static SuccessStoryDao provideSuccessStoryDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSuccessStoryDao(database));
  }
}
