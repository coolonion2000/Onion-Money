package com.coolonion.onionmoney.di;

import com.coolonion.onionmoney.data.local.dao.RecordDao;
import com.coolonion.onionmoney.domain.repository.RecordRepository;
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
public final class AppModule_ProvideRecordRepositoryFactory implements Factory<RecordRepository> {
  private final Provider<RecordDao> daoProvider;

  public AppModule_ProvideRecordRepositoryFactory(Provider<RecordDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public RecordRepository get() {
    return provideRecordRepository(daoProvider.get());
  }

  public static AppModule_ProvideRecordRepositoryFactory create(Provider<RecordDao> daoProvider) {
    return new AppModule_ProvideRecordRepositoryFactory(daoProvider);
  }

  public static RecordRepository provideRecordRepository(RecordDao dao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRecordRepository(dao));
  }
}
