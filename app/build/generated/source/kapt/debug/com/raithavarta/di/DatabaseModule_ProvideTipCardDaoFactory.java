package com.raithavarta.di;

import com.raithavarta.data.local.AppDatabase;
import com.raithavarta.data.local.dao.TipCardDao;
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
public final class DatabaseModule_ProvideTipCardDaoFactory implements Factory<TipCardDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideTipCardDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public TipCardDao get() {
    return provideTipCardDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideTipCardDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideTipCardDaoFactory(databaseProvider);
  }

  public static TipCardDao provideTipCardDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTipCardDao(database));
  }
}
