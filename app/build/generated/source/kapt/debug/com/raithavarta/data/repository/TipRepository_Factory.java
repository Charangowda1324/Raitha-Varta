package com.raithavarta.data.repository;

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
public final class TipRepository_Factory implements Factory<TipRepository> {
  private final Provider<TipCardDao> tipCardDaoProvider;

  private final Provider<SuccessStoryDao> successStoryDaoProvider;

  public TipRepository_Factory(Provider<TipCardDao> tipCardDaoProvider,
      Provider<SuccessStoryDao> successStoryDaoProvider) {
    this.tipCardDaoProvider = tipCardDaoProvider;
    this.successStoryDaoProvider = successStoryDaoProvider;
  }

  @Override
  public TipRepository get() {
    return newInstance(tipCardDaoProvider.get(), successStoryDaoProvider.get());
  }

  public static TipRepository_Factory create(Provider<TipCardDao> tipCardDaoProvider,
      Provider<SuccessStoryDao> successStoryDaoProvider) {
    return new TipRepository_Factory(tipCardDaoProvider, successStoryDaoProvider);
  }

  public static TipRepository newInstance(TipCardDao tipCardDao, SuccessStoryDao successStoryDao) {
    return new TipRepository(tipCardDao, successStoryDao);
  }
}
