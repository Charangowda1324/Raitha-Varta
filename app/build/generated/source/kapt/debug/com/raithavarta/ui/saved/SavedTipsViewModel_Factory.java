package com.raithavarta.ui.saved;

import com.raithavarta.data.repository.TipRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class SavedTipsViewModel_Factory implements Factory<SavedTipsViewModel> {
  private final Provider<TipRepository> tipRepositoryProvider;

  public SavedTipsViewModel_Factory(Provider<TipRepository> tipRepositoryProvider) {
    this.tipRepositoryProvider = tipRepositoryProvider;
  }

  @Override
  public SavedTipsViewModel get() {
    return newInstance(tipRepositoryProvider.get());
  }

  public static SavedTipsViewModel_Factory create(Provider<TipRepository> tipRepositoryProvider) {
    return new SavedTipsViewModel_Factory(tipRepositoryProvider);
  }

  public static SavedTipsViewModel newInstance(TipRepository tipRepository) {
    return new SavedTipsViewModel(tipRepository);
  }
}
