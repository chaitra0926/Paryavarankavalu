package com.paryavaran.kavalu.ui.mapview;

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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  public MapViewModel_Factory(Provider<ReportRepository> reportRepositoryProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(reportRepositoryProvider.get());
  }

  public static MapViewModel_Factory create(Provider<ReportRepository> reportRepositoryProvider) {
    return new MapViewModel_Factory(reportRepositoryProvider);
  }

  public static MapViewModel newInstance(ReportRepository reportRepository) {
    return new MapViewModel(reportRepository);
  }
}
