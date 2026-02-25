package com.coolonion.onionmoney.di;

import com.coolonion.onionmoney.data.local.AppDatabase;
import com.coolonion.onionmoney.data.local.dao.AiConfigDao;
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
public final class AppModule_ProvideAiConfigDaoFactory implements Factory<AiConfigDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideAiConfigDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public AiConfigDao get() {
    return provideAiConfigDao(dbProvider.get());
  }

  public static AppModule_ProvideAiConfigDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideAiConfigDaoFactory(dbProvider);
  }

  public static AiConfigDao provideAiConfigDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAiConfigDao(db));
  }
}
