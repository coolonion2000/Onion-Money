package com.coolonion.onionmoney.data.repository;

import com.coolonion.onionmoney.data.local.dao.AiConfigDao;
import com.coolonion.onionmoney.data.remote.DeepSeekApi;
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
    "KotlinInternalInJava"
})
public final class AiRepositoryImpl_Factory implements Factory<AiRepositoryImpl> {
  private final Provider<DeepSeekApi> apiProvider;

  private final Provider<AiConfigDao> configDaoProvider;

  public AiRepositoryImpl_Factory(Provider<DeepSeekApi> apiProvider,
      Provider<AiConfigDao> configDaoProvider) {
    this.apiProvider = apiProvider;
    this.configDaoProvider = configDaoProvider;
  }

  @Override
  public AiRepositoryImpl get() {
    return newInstance(apiProvider.get(), configDaoProvider.get());
  }

  public static AiRepositoryImpl_Factory create(Provider<DeepSeekApi> apiProvider,
      Provider<AiConfigDao> configDaoProvider) {
    return new AiRepositoryImpl_Factory(apiProvider, configDaoProvider);
  }

  public static AiRepositoryImpl newInstance(DeepSeekApi api, AiConfigDao configDao) {
    return new AiRepositoryImpl(api, configDao);
  }
}
