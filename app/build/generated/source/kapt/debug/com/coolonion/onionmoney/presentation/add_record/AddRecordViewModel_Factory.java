package com.coolonion.onionmoney.presentation.add_record;

import com.coolonion.onionmoney.domain.repository.AiRepository;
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
public final class AddRecordViewModel_Factory implements Factory<AddRecordViewModel> {
  private final Provider<AiRepository> aiRepositoryProvider;

  private final Provider<RecordRepository> recordRepositoryProvider;

  public AddRecordViewModel_Factory(Provider<AiRepository> aiRepositoryProvider,
      Provider<RecordRepository> recordRepositoryProvider) {
    this.aiRepositoryProvider = aiRepositoryProvider;
    this.recordRepositoryProvider = recordRepositoryProvider;
  }

  @Override
  public AddRecordViewModel get() {
    return newInstance(aiRepositoryProvider.get(), recordRepositoryProvider.get());
  }

  public static AddRecordViewModel_Factory create(Provider<AiRepository> aiRepositoryProvider,
      Provider<RecordRepository> recordRepositoryProvider) {
    return new AddRecordViewModel_Factory(aiRepositoryProvider, recordRepositoryProvider);
  }

  public static AddRecordViewModel newInstance(AiRepository aiRepository,
      RecordRepository recordRepository) {
    return new AddRecordViewModel(aiRepository, recordRepository);
  }
}
