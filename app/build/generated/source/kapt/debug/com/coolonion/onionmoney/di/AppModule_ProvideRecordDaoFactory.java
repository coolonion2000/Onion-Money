package com.coolonion.onionmoney.di;

import com.coolonion.onionmoney.data.local.AppDatabase;
import com.coolonion.onionmoney.data.local.dao.RecordDao;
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
public final class AppModule_ProvideRecordDaoFactory implements Factory<RecordDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideRecordDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RecordDao get() {
    return provideRecordDao(dbProvider.get());
  }

  public static AppModule_ProvideRecordDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideRecordDaoFactory(dbProvider);
  }

  public static RecordDao provideRecordDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRecordDao(db));
  }
}
