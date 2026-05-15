package com.raithavarta.data.local;

import com.raithavarta.data.local.dao.SuccessStoryDao;
import com.raithavarta.data.local.dao.TipCardDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DatabaseSeeder_Factory implements Factory<DatabaseSeeder> {
  private final Provider<TipCardDao> tipCardDaoProvider;

  private final Provider<SuccessStoryDao> successStoryDaoProvider;

  public DatabaseSeeder_Factory(Provider<TipCardDao> tipCardDaoProvider,
      Provider<SuccessStoryDao> successStoryDaoProvider) {
    this.tipCardDaoProvider = tipCardDaoProvider;
    this.successStoryDaoProvider = successStoryDaoProvider;
  }

  @Override
  public DatabaseSeeder get() {
    return newInstance(tipCardDaoProvider.get(), successStoryDaoProvider.get());
  }

  public static DatabaseSeeder_Factory create(Provider<TipCardDao> tipCardDaoProvider,
      Provider<SuccessStoryDao> successStoryDaoProvider) {
    return new DatabaseSeeder_Factory(tipCardDaoProvider, successStoryDaoProvider);
  }

  public static DatabaseSeeder newInstance(TipCardDao tipCardDao, SuccessStoryDao successStoryDao) {
    return new DatabaseSeeder(tipCardDao, successStoryDao);
  }
}
