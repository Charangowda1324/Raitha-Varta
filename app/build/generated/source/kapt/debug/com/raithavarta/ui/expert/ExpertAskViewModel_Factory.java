package com.raithavarta.ui.expert;

import com.raithavarta.data.repository.GeminiRepository;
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
public final class ExpertAskViewModel_Factory implements Factory<ExpertAskViewModel> {
  private final Provider<GeminiRepository> geminiRepositoryProvider;

  public ExpertAskViewModel_Factory(Provider<GeminiRepository> geminiRepositoryProvider) {
    this.geminiRepositoryProvider = geminiRepositoryProvider;
  }

  @Override
  public ExpertAskViewModel get() {
    return newInstance(geminiRepositoryProvider.get());
  }

  public static ExpertAskViewModel_Factory create(
      Provider<GeminiRepository> geminiRepositoryProvider) {
    return new ExpertAskViewModel_Factory(geminiRepositoryProvider);
  }

  public static ExpertAskViewModel newInstance(GeminiRepository geminiRepository) {
    return new ExpertAskViewModel(geminiRepository);
  }
}
