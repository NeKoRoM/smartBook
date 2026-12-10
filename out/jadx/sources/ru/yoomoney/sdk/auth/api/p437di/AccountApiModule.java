package ru.yoomoney.sdk.auth.api.p437di;

import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.TokenUtils;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl;
import ru.yoomoney.sdk.auth.api.crypt.ApiKeyProviderImpl;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentApi;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl;
import ru.yoomoney.sdk.auth.api.login.LoginApi;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl;
import ru.yoomoney.sdk.auth.api.migration.MigrationApi;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/di/AccountApiModule;", "", "()V", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/AccountApi;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentApi;", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "isDebugMode", "", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "Lru/yoomoney/sdk/auth/api/login/LoginApi;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "Lru/yoomoney/sdk/auth/api/migration/MigrationApi;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryApi;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountApiModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.AccountApiModule$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26201a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f188380a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ClientAppParams f188381b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ServerTimeRepository f188382c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26201a(boolean z2, ClientAppParams clientAppParams, ServerTimeRepository serverTimeRepository) {
            super(0);
            this.f188380a = z2;
            this.f188381b = clientAppParams;
            this.f188382c = serverTimeRepository;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenUtils.INSTANCE.generateTokenHeader(new ApiKeyProviderImpl(this.f188380a), this.f188381b, this.f188382c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.AccountApiModule$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26202b extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f188383a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ClientAppParams f188384b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ServerTimeRepository f188385c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26202b(boolean z2, ClientAppParams clientAppParams, ServerTimeRepository serverTimeRepository) {
            super(0);
            this.f188383a = z2;
            this.f188384b = clientAppParams;
            this.f188385c = serverTimeRepository;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenUtils.INSTANCE.generateTokenHeader(new ApiKeyProviderImpl(this.f188383a), this.f188384b, this.f188385c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.AccountApiModule$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26203c extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f188386a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ClientAppParams f188387b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ServerTimeRepository f188388c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26203c(boolean z2, ClientAppParams clientAppParams, ServerTimeRepository serverTimeRepository) {
            super(0);
            this.f188386a = z2;
            this.f188387b = clientAppParams;
            this.f188388c = serverTimeRepository;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenUtils.INSTANCE.generateTokenHeader(new ApiKeyProviderImpl(this.f188386a), this.f188387b, this.f188388c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.AccountApiModule$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26204d extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f188389a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ClientAppParams f188390b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ServerTimeRepository f188391c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26204d(boolean z2, ClientAppParams clientAppParams, ServerTimeRepository serverTimeRepository) {
            super(0);
            this.f188389a = z2;
            this.f188390b = clientAppParams;
            this.f188391c = serverTimeRepository;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenUtils.INSTANCE.generateTokenHeader(new ApiKeyProviderImpl(this.f188389a), this.f188390b, this.f188391c);
        }
    }

    @Provides
    @NotNull
    public final AccountRepository accountRepository(@NotNull AccountApi api) {
        Intrinsics.m151744j(api, "api");
        return new AccountRepositoryImpl(api);
    }

    @Provides
    @NotNull
    public final EnrollmentRepository enrollmentRepository(@NotNull EnrollmentApi api, @NotNull ClientAppParams clientAppParams, @NotNull ServerTimeRepository serverTimeRepository, boolean isDebugMode) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new EnrollmentRepositoryImpl(api, new C26201a(isDebugMode, clientAppParams, serverTimeRepository));
    }

    @Provides
    @NotNull
    public final LoginRepository loginRepository(@NotNull LoginApi api, @NotNull ClientAppParams clientAppParams, @NotNull ServerTimeRepository serverTimeRepository, boolean isDebugMode) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new LoginRepositoryImpl(api, new C26202b(isDebugMode, clientAppParams, serverTimeRepository));
    }

    @Provides
    @NotNull
    public final MigrationRepository migrationRepository(@NotNull MigrationApi api, @NotNull ClientAppParams clientAppParams, @NotNull ServerTimeRepository serverTimeRepository, boolean isDebugMode) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new MigrationRepositoryImpl(api, new C26203c(isDebugMode, clientAppParams, serverTimeRepository));
    }

    @Provides
    @NotNull
    public final PasswordRecoveryRepository passwordRecoveryRepository(@NotNull PasswordRecoveryApi api, @NotNull ClientAppParams clientAppParams, @NotNull ServerTimeRepository serverTimeRepository, boolean isDebugMode) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new PasswordRecoveryRepositoryImpl(api, new C26204d(isDebugMode, clientAppParams, serverTimeRepository));
    }
}
