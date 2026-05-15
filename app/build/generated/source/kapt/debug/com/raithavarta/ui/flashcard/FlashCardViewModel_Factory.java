package com.raithavarta.ui.flashcard;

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
public final class FlashCardViewModel_Factory implements Factory<FlashCardViewModel> {
  private final Provider<TipRepository> tipRepositoryProvider;

  public FlashCardViewModel_Factory(Provider<TipRepository> tipRepositoryProvider) {
    this.tipRepositoryProvider = tipRepositoryProvider;
  }

  @Override
  public FlashCardViewModel get() {
    return newInstance(tipRepositoryProvider.get());
  }

  public static FlashCardViewModel_Factory create(Provider<TipRepository> tipRepositoryProvider) {
    return new FlashCardViewModel_Factory(tipRepositoryProvider);
  }

  public static FlashCardViewModel newInstance(TipRepository tipRepository) {
    return new FlashCardViewModel(tipRepository);
  }
}
