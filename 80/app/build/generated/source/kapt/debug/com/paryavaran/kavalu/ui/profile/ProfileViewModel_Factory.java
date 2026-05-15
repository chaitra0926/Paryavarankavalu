package com.paryavaran.kavalu.ui.profile;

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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<ReportRepository> reportRepositoryProvider;

  public ProfileViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<ReportRepository> reportRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.reportRepositoryProvider = reportRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(userRepositoryProvider.get(), reportRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<ReportRepository> reportRepositoryProvider) {
    return new ProfileViewModel_Factory(userRepositoryProvider, reportRepositoryProvider);
  }

  public static ProfileViewModel newInstance(UserRepository userRepository,
      ReportRepository reportRepository) {
    return new ProfileViewModel(userRepository, reportRepository);
  }
}
