package com.coolonion.onionmoney.di;

import com.coolonion.onionmoney.data.remote.DeepSeekApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AppModule_ProvideDeepSeekApiFactory implements Factory<DeepSeekApi> {
  @Override
  public DeepSeekApi get() {
    return provideDeepSeekApi();
  }

  public static AppModule_ProvideDeepSeekApiFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DeepSeekApi provideDeepSeekApi() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDeepSeekApi());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideDeepSeekApiFactory INSTANCE = new AppModule_ProvideDeepSeekApiFactory();
  }
}
