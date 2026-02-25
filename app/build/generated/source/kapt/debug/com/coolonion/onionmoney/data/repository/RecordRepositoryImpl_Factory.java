package com.coolonion.onionmoney.data.repository;

import com.coolonion.onionmoney.data.local.dao.RecordDao;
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
public final class RecordRepositoryImpl_Factory implements Factory<RecordRepositoryImpl> {
  private final Provider<RecordDao> daoProvider;

  public RecordRepositoryImpl_Factory(Provider<RecordDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public RecordRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static RecordRepositoryImpl_Factory create(Provider<RecordDao> daoProvider) {
    return new RecordRepositoryImpl_Factory(daoProvider);
  }

  public static RecordRepositoryImpl newInstance(RecordDao dao) {
    return new RecordRepositoryImpl(dao);
  }
}
