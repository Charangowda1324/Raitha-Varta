package com.raithavarta.di;

import com.raithavarta.data.local.AppDatabase;
import com.raithavarta.data.local.dao.ExpertQueryDao;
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
public final class DatabaseModule_ProvideExpertQueryDaoFactory implements Factory<ExpertQueryDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideExpertQueryDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ExpertQueryDao get() {
    return provideExpertQueryDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideExpertQueryDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideExpertQueryDaoFactory(databaseProvider);
  }

  public static ExpertQueryDao provideExpertQueryDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideExpertQueryDao(database));
  }
}
