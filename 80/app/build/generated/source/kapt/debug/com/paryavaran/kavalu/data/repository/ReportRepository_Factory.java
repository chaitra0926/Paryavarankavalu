package com.paryavaran.kavalu.data.repository;

import com.paryavaran.kavalu.data.database.dao.ReportDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ReportRepository_Factory implements Factory<ReportRepository> {
  private final Provider<ReportDao> reportDaoProvider;

  public ReportRepository_Factory(Provider<ReportDao> reportDaoProvider) {
    this.reportDaoProvider = reportDaoProvider;
  }

  @Override
  public ReportRepository get() {
    return newInstance(reportDaoProvider.get());
  }

  public static ReportRepository_Factory create(Provider<ReportDao> reportDaoProvider) {
    return new ReportRepository_Factory(reportDaoProvider);
  }

  public static ReportRepository newInstance(ReportDao reportDao) {
    return new ReportRepository(reportDao);
  }
}
