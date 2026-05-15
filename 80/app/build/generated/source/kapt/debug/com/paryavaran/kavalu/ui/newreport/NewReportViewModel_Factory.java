package com.paryavaran.kavalu.ui.newreport;

import android.app.Application;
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
public final class NewReportViewModel_Factory implements Factory<NewReportViewModel> {
  private final Provider<Application> applicationProvider;

  private final Provider<ReportRepository> reportRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public NewReportViewModel_Factory(Provider<Application> applicationProvider,
      Provider<ReportRepository> reportRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.applicationProvider = applicationProvider;
    this.reportRepositoryProvider = reportRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public NewReportViewModel get() {
    return newInstance(applicationProvider.get(), reportRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static NewReportViewModel_Factory create(Provider<Application> applicationProvider,
      Provider<ReportRepository> reportRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new NewReportViewModel_Factory(applicationProvider, reportRepositoryProvider, userRepositoryProvider);
  }

  public static NewReportViewModel newInstance(Application application,
      ReportRepository reportRepository, UserRepository userRepository) {
    return new NewReportViewModel(application, reportRepository, userRepository);
  }
}
