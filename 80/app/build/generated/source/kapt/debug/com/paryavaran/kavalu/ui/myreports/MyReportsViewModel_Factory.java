package com.paryavaran.kavalu.ui.myreports;

import com.paryavaran.kavalu.data.repository.ReportRepository;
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
public final class MyReportsViewModel_Factory implements Factory<MyReportsViewModel> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  public MyReportsViewModel_Factory(Provider<ReportRepository> reportRepositoryProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
  }

  @Override
  public MyReportsViewModel get() {
    return newInstance(reportRepositoryProvider.get());
  }

  public static MyReportsViewModel_Factory create(
      Provider<ReportRepository> reportRepositoryProvider) {
    return new MyReportsViewModel_Factory(reportRepositoryProvider);
  }

  public static MyReportsViewModel newInstance(ReportRepository reportRepository) {
    return new MyReportsViewModel(reportRepository);
  }
}
