package ru.yoomoney.sdk.auth.api.p437di.auth;

import android.content.Context;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentApi;
import ru.yoomoney.sdk.auth.api.login.LoginApi;
import ru.yoomoney.sdk.auth.api.migration.MigrationApi;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Component
@Singleton
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/di/auth/AuthEntryActivityComponent;", "", "factory", "Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "Builder", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface AuthEntryActivityComponent {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H'J\u0012\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH'J\u0016\u0010\f\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH'J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015H'J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u001bH'J\u0010\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dH'J\u0016\u0010\u001e\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000eH'J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020!H'J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$H'¨\u0006%"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/di/auth/AuthEntryActivityComponent$Builder;", "", "accountApi", "api", "Lru/yoomoney/sdk/auth/api/account/AccountApi;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "build", "Lru/yoomoney/sdk/auth/api/di/auth/AuthEntryActivityComponent;", "clientIdContainer", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "config", "params", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "context", "Landroid/content/Context;", "enrollmentApi", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentApi;", "isDebugMode", "", "loginApi", "Lru/yoomoney/sdk/auth/api/login/LoginApi;", "migrationApi", "Lru/yoomoney/sdk/auth/api/migration/MigrationApi;", "passwordRecoveryApi", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryApi;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "remoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "serverTimeRepository", "repository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @Component.Builder
    public interface Builder {
        @BindsInstance
        @NotNull
        Builder accountApi(@NotNull AccountApi api);

        @BindsInstance
        @NotNull
        Builder analyticsLogger(@Nullable AnalyticsLogger analyticsLogger);

        @NotNull
        AuthEntryActivityComponent build();

        @BindsInstance
        @NotNull
        Builder clientIdContainer(@NotNull ClientAppParams clientAppParams);

        @BindsInstance
        @NotNull
        Builder config(@NotNull Lazy<Config> params);

        @BindsInstance
        @NotNull
        Builder context(@NotNull Context context);

        @BindsInstance
        @NotNull
        Builder enrollmentApi(@NotNull EnrollmentApi api);

        @BindsInstance
        @NotNull
        Builder isDebugMode(boolean isDebugMode);

        @BindsInstance
        @NotNull
        Builder loginApi(@NotNull LoginApi api);

        @BindsInstance
        @NotNull
        Builder migrationApi(@NotNull MigrationApi api);

        @BindsInstance
        @NotNull
        Builder passwordRecoveryApi(@NotNull PasswordRecoveryApi api);

        @BindsInstance
        @NotNull
        Builder profiler(@NotNull YooProfiler profiler);

        @BindsInstance
        @NotNull
        Builder remoteConfig(@NotNull Lazy<RemoteConfig> params);

        @BindsInstance
        @NotNull
        Builder resultData(@NotNull ResultData resultData);

        @BindsInstance
        @NotNull
        Builder serverTimeRepository(@NotNull ServerTimeRepository repository);
    }

    @NotNull
    ActivityFragmentFactory factory();
}
