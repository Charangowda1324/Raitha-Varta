package com.raithavarta;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.raithavarta.data.local.AppDatabase;
import com.raithavarta.data.local.DatabaseSeeder;
import com.raithavarta.data.local.dao.ExpertQueryDao;
import com.raithavarta.data.local.dao.SuccessStoryDao;
import com.raithavarta.data.local.dao.TipCardDao;
import com.raithavarta.data.remote.GeminiApiService;
import com.raithavarta.data.repository.GeminiRepository;
import com.raithavarta.data.repository.TipRepository;
import com.raithavarta.di.DatabaseModule_ProvideDatabaseFactory;
import com.raithavarta.di.DatabaseModule_ProvideExpertQueryDaoFactory;
import com.raithavarta.di.DatabaseModule_ProvideSuccessStoryDaoFactory;
import com.raithavarta.di.DatabaseModule_ProvideTipCardDaoFactory;
import com.raithavarta.di.NetworkModule_ProvideGeminiApiServiceFactory;
import com.raithavarta.di.NetworkModule_ProvideOkHttpClientFactory;
import com.raithavarta.di.NetworkModule_ProvideRetrofitFactory;
import com.raithavarta.ui.BaseActivity;
import com.raithavarta.ui.BaseActivity_MembersInjector;
import com.raithavarta.ui.auth.LoginActivity;
import com.raithavarta.ui.auth.SignUpActivity;
import com.raithavarta.ui.expert.ExpertAskActivity;
import com.raithavarta.ui.expert.ExpertAskFragment;
import com.raithavarta.ui.expert.ExpertAskViewModel;
import com.raithavarta.ui.expert.ExpertAskViewModel_HiltModules;
import com.raithavarta.ui.feedback.FeedbackActivity;
import com.raithavarta.ui.flashcard.FlashCardActivity;
import com.raithavarta.ui.flashcard.FlashCardViewModel;
import com.raithavarta.ui.flashcard.FlashCardViewModel_HiltModules;
import com.raithavarta.ui.profile.ProfileActivity;
import com.raithavarta.ui.saved.SavedTipsActivity;
import com.raithavarta.ui.saved.SavedTipsViewModel;
import com.raithavarta.ui.saved.SavedTipsViewModel_HiltModules;
import com.raithavarta.ui.settings.SettingsActivity;
import com.raithavarta.ui.splash.SplashActivity;
import com.raithavarta.ui.splash.SplashViewModel;
import com.raithavarta.ui.splash.SplashViewModel_HiltModules;
import com.raithavarta.utils.PreferenceManager;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerRaithaVartaApp_HiltComponents_SingletonC {
  private DaggerRaithaVartaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public RaithaVartaApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements RaithaVartaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements RaithaVartaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements RaithaVartaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements RaithaVartaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements RaithaVartaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements RaithaVartaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements RaithaVartaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public RaithaVartaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends RaithaVartaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends RaithaVartaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectExpertAskFragment(ExpertAskFragment expertAskFragment) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends RaithaVartaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends RaithaVartaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectBaseActivity(BaseActivity baseActivity) {
      injectBaseActivity2(baseActivity);
    }

    @Override
    public void injectLoginActivity(LoginActivity loginActivity) {
      injectLoginActivity2(loginActivity);
    }

    @Override
    public void injectSignUpActivity(SignUpActivity signUpActivity) {
      injectSignUpActivity2(signUpActivity);
    }

    @Override
    public void injectExpertAskActivity(ExpertAskActivity expertAskActivity) {
      injectExpertAskActivity2(expertAskActivity);
    }

    @Override
    public void injectFeedbackActivity(FeedbackActivity feedbackActivity) {
      injectFeedbackActivity2(feedbackActivity);
    }

    @Override
    public void injectFlashCardActivity(FlashCardActivity flashCardActivity) {
      injectFlashCardActivity2(flashCardActivity);
    }

    @Override
    public void injectProfileActivity(ProfileActivity profileActivity) {
      injectProfileActivity2(profileActivity);
    }

    @Override
    public void injectSavedTipsActivity(SavedTipsActivity savedTipsActivity) {
      injectSavedTipsActivity2(savedTipsActivity);
    }

    @Override
    public void injectSettingsActivity(SettingsActivity settingsActivity) {
      injectSettingsActivity2(settingsActivity);
    }

    @Override
    public void injectSplashActivity(SplashActivity splashActivity) {
      injectSplashActivity2(splashActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(4).put(LazyClassKeyProvider.com_raithavarta_ui_expert_ExpertAskViewModel, ExpertAskViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_raithavarta_ui_flashcard_FlashCardViewModel, FlashCardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_raithavarta_ui_saved_SavedTipsViewModel, SavedTipsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_raithavarta_ui_splash_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private BaseActivity injectBaseActivity2(BaseActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private LoginActivity injectLoginActivity2(LoginActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private SignUpActivity injectSignUpActivity2(SignUpActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private ExpertAskActivity injectExpertAskActivity2(ExpertAskActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private FeedbackActivity injectFeedbackActivity2(FeedbackActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private FlashCardActivity injectFlashCardActivity2(FlashCardActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private ProfileActivity injectProfileActivity2(ProfileActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private SavedTipsActivity injectSavedTipsActivity2(SavedTipsActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private SettingsActivity injectSettingsActivity2(SettingsActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private SplashActivity injectSplashActivity2(SplashActivity instance) {
      BaseActivity_MembersInjector.injectPreferenceManager(instance, singletonCImpl.preferenceManagerProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_raithavarta_ui_expert_ExpertAskViewModel = "com.raithavarta.ui.expert.ExpertAskViewModel";

      static String com_raithavarta_ui_flashcard_FlashCardViewModel = "com.raithavarta.ui.flashcard.FlashCardViewModel";

      static String com_raithavarta_ui_splash_SplashViewModel = "com.raithavarta.ui.splash.SplashViewModel";

      static String com_raithavarta_ui_saved_SavedTipsViewModel = "com.raithavarta.ui.saved.SavedTipsViewModel";

      @KeepFieldType
      ExpertAskViewModel com_raithavarta_ui_expert_ExpertAskViewModel2;

      @KeepFieldType
      FlashCardViewModel com_raithavarta_ui_flashcard_FlashCardViewModel2;

      @KeepFieldType
      SplashViewModel com_raithavarta_ui_splash_SplashViewModel2;

      @KeepFieldType
      SavedTipsViewModel com_raithavarta_ui_saved_SavedTipsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends RaithaVartaApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<ExpertAskViewModel> expertAskViewModelProvider;

    private Provider<FlashCardViewModel> flashCardViewModelProvider;

    private Provider<SavedTipsViewModel> savedTipsViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.expertAskViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.flashCardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.savedTipsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(4).put(LazyClassKeyProvider.com_raithavarta_ui_expert_ExpertAskViewModel, ((Provider) expertAskViewModelProvider)).put(LazyClassKeyProvider.com_raithavarta_ui_flashcard_FlashCardViewModel, ((Provider) flashCardViewModelProvider)).put(LazyClassKeyProvider.com_raithavarta_ui_saved_SavedTipsViewModel, ((Provider) savedTipsViewModelProvider)).put(LazyClassKeyProvider.com_raithavarta_ui_splash_SplashViewModel, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_raithavarta_ui_splash_SplashViewModel = "com.raithavarta.ui.splash.SplashViewModel";

      static String com_raithavarta_ui_flashcard_FlashCardViewModel = "com.raithavarta.ui.flashcard.FlashCardViewModel";

      static String com_raithavarta_ui_saved_SavedTipsViewModel = "com.raithavarta.ui.saved.SavedTipsViewModel";

      static String com_raithavarta_ui_expert_ExpertAskViewModel = "com.raithavarta.ui.expert.ExpertAskViewModel";

      @KeepFieldType
      SplashViewModel com_raithavarta_ui_splash_SplashViewModel2;

      @KeepFieldType
      FlashCardViewModel com_raithavarta_ui_flashcard_FlashCardViewModel2;

      @KeepFieldType
      SavedTipsViewModel com_raithavarta_ui_saved_SavedTipsViewModel2;

      @KeepFieldType
      ExpertAskViewModel com_raithavarta_ui_expert_ExpertAskViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.raithavarta.ui.expert.ExpertAskViewModel 
          return (T) new ExpertAskViewModel(singletonCImpl.geminiRepositoryProvider.get());

          case 1: // com.raithavarta.ui.flashcard.FlashCardViewModel 
          return (T) new FlashCardViewModel(singletonCImpl.tipRepositoryProvider.get());

          case 2: // com.raithavarta.ui.saved.SavedTipsViewModel 
          return (T) new SavedTipsViewModel(singletonCImpl.tipRepositoryProvider.get());

          case 3: // com.raithavarta.ui.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.databaseSeederProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends RaithaVartaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends RaithaVartaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends RaithaVartaApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<PreferenceManager> preferenceManagerProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<GeminiApiService> provideGeminiApiServiceProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<GeminiRepository> geminiRepositoryProvider;

    private Provider<TipRepository> tipRepositoryProvider;

    private Provider<DatabaseSeeder> databaseSeederProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private TipCardDao tipCardDao() {
      return DatabaseModule_ProvideTipCardDaoFactory.provideTipCardDao(provideDatabaseProvider.get());
    }

    private ExpertQueryDao expertQueryDao() {
      return DatabaseModule_ProvideExpertQueryDaoFactory.provideExpertQueryDao(provideDatabaseProvider.get());
    }

    private SuccessStoryDao successStoryDao() {
      return DatabaseModule_ProvideSuccessStoryDaoFactory.provideSuccessStoryDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.preferenceManagerProvider = DoubleCheck.provider(new SwitchingProvider<PreferenceManager>(singletonCImpl, 0));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 4));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 3));
      this.provideGeminiApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<GeminiApiService>(singletonCImpl, 2));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 5));
      this.geminiRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<GeminiRepository>(singletonCImpl, 1));
      this.tipRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<TipRepository>(singletonCImpl, 6));
      this.databaseSeederProvider = DoubleCheck.provider(new SwitchingProvider<DatabaseSeeder>(singletonCImpl, 7));
    }

    @Override
    public void injectRaithaVartaApp(RaithaVartaApp raithaVartaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.raithavarta.utils.PreferenceManager 
          return (T) new PreferenceManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.raithavarta.data.repository.GeminiRepository 
          return (T) new GeminiRepository(singletonCImpl.provideGeminiApiServiceProvider.get(), singletonCImpl.tipCardDao(), singletonCImpl.expertQueryDao());

          case 2: // com.raithavarta.data.remote.GeminiApiService 
          return (T) NetworkModule_ProvideGeminiApiServiceFactory.provideGeminiApiService(singletonCImpl.provideRetrofitProvider.get());

          case 3: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 4: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 5: // com.raithavarta.data.local.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.raithavarta.data.repository.TipRepository 
          return (T) new TipRepository(singletonCImpl.tipCardDao(), singletonCImpl.successStoryDao());

          case 7: // com.raithavarta.data.local.DatabaseSeeder 
          return (T) new DatabaseSeeder(singletonCImpl.tipCardDao(), singletonCImpl.successStoryDao());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
