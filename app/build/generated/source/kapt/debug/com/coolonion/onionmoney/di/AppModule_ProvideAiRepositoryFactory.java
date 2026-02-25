package com.coolonion.onionmoney.di;

import com.coolonion.onionmoney.data.local.dao.AiConfigDao;
import com.coolonion.onionmoney.data.remote.DeepSeekApi;
import com.coolonion.onionmoney.domain.repository.AiRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
    "KotlinInternalInJava"
})
public final class AppModule_ProvideAiRepositoryFactory implements Factory<AiRepository> {
  private final Provider<DeepSeekApi> apiProvider;

  private final Provider<AiConfigDao> configDaoProvider;

  public AppModule_ProvideAiRepositoryFactory(Provider<DeepSeekApi> apiProvider,
      Provider<AiConfigDao> configDaoProvider) {
    this.apiProvider = apiProvider;
    this.configDaoProvider = configDaoProvider;
  }

  @Override
  public AiRepository get() {
    return provideAiRepository(apiProvider.get(), configDaoProvider.get());
  }

  public static AppModule_ProvideAiRepositoryFactory create(Provider<DeepSeekApi> apiProvider,
      Provider<AiConfigDao> configDaoProvider) {
    return new AppModule_ProvideAiRepositoryFactory(apiProvider, configDaoProvider);
  }

  public static AiRepository provideAiRepository(DeepSeekApi api, AiConfigDao configDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAiRepository(api, configDao));
  }
}
