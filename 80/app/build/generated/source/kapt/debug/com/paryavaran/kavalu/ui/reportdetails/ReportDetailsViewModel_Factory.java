package com.paryavaran.kavalu.ui.reportdetails;

import com.paryavaran.kavalu.data.repository.ReportRepository;
import com.paryavaran.kavalu.data.repository.UserRepository;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ReportDetailsViewModel_Factory implements Factory<ReportDetailsViewModel> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public ReportDetailsViewModel_Factory(Provider<ReportRepository> reportRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public ReportDetailsViewModel get() {
    return newInstance(reportRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static ReportDetailsViewModel_Factory create(
      Provider<ReportRepository> reportRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new ReportDetailsViewModel_Factory(reportRepositoryProvider, userRepositoryProvider);
  }

  public static ReportDetailsViewModel newInstance(ReportRepository reportRepository,
      UserRepository userRepository) {
    return new ReportDetailsViewModel(reportRepository, userRepository);
  }
}
