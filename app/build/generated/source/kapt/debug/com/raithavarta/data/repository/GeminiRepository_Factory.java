package com.raithavarta.data.repository;

import com.raithavarta.data.local.dao.ExpertQueryDao;
import com.raithavarta.data.local.dao.TipCardDao;
import com.raithavarta.data.remote.GeminiApiService;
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
public final class GeminiRepository_Factory implements Factory<GeminiRepository> {
  private final Provider<GeminiApiService> apiServiceProvider;

  private final Provider<TipCardDao> tipCardDaoProvider;

  private final Provider<ExpertQueryDao> expertQueryDaoProvider;

  public GeminiRepository_Factory(Provider<GeminiApiService> apiServiceProvider,
      Provider<TipCardDao> tipCardDaoProvider, Provider<ExpertQueryDao> expertQueryDaoProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.tipCardDaoProvider = tipCardDaoProvider;
    this.expertQueryDaoProvider = expertQueryDaoProvider;
  }

  @Override
  public GeminiRepository get() {
    return newInstance(apiServiceProvider.get(), tipCardDaoProvider.get(), expertQueryDaoProvider.get());
  }

  public static GeminiRepository_Factory create(Provider<GeminiApiService> apiServiceProvider,
      Provider<TipCardDao> tipCardDaoProvider, Provider<ExpertQueryDao> expertQueryDaoProvider) {
    return new GeminiRepository_Factory(apiServiceProvider, tipCardDaoProvider, expertQueryDaoProvider);
  }

  public static GeminiRepository newInstance(GeminiApiService apiService, TipCardDao tipCardDao,
      ExpertQueryDao expertQueryDao) {
    return new GeminiRepository(apiService, tipCardDao, expertQueryDao);
  }
}
