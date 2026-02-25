package com.coolonion.onionmoney.presentation.settings;

import com.coolonion.onionmoney.data.local.dao.AiConfigDao;
import com.coolonion.onionmoney.domain.repository.RecordRepository;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<AiConfigDao> aiConfigDaoProvider;

  private final Provider<RecordRepository> recordRepositoryProvider;

  public SettingsViewModel_Factory(Provider<AiConfigDao> aiConfigDaoProvider,
      Provider<RecordRepository> recordRepositoryProvider) {
    this.aiConfigDaoProvider = aiConfigDaoProvider;
    this.recordRepositoryProvider = recordRepositoryProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(aiConfigDaoProvider.get(), recordRepositoryProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<AiConfigDao> aiConfigDaoProvider,
      Provider<RecordRepository> recordRepositoryProvider) {
    return new SettingsViewModel_Factory(aiConfigDaoProvider, recordRepositoryProvider);
  }

  public static SettingsViewModel newInstance(AiConfigDao aiConfigDao,
      RecordRepository recordRepository) {
    return new SettingsViewModel(aiConfigDao, recordRepository);
  }
}
