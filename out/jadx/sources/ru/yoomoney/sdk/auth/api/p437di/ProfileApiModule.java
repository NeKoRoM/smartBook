package ru.yoomoney.sdk.auth.api.p437di;

import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeApi;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeApi;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeApi;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountApi;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/di/ProfileApiModule;", "", "()V", "changeEmailRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeApi;", "accountToken", "", "changePasswordRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeApi;", "changePhoneRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeApi;", "socialAccountRepositoryImpl", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountApi;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class ProfileApiModule {
    @Provides
    @NotNull
    public final EmailChangeRepository changeEmailRepository(@NotNull EmailChangeApi api, @NotNull String accountToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(accountToken, "accountToken");
        return new EmailChangeRepositoryImpl(api, accountToken);
    }

    @Provides
    @NotNull
    public final PasswordChangeRepository changePasswordRepository(@NotNull PasswordChangeApi api, @NotNull String accountToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(accountToken, "accountToken");
        return new PasswordChangeRepositoryImpl(api, accountToken);
    }

    @Provides
    @NotNull
    public final PhoneChangeRepository changePhoneRepository(@NotNull PhoneChangeApi api, @NotNull String accountToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(accountToken, "accountToken");
        return new PhoneChangeRepositoryImpl(api, accountToken);
    }

    @Provides
    @NotNull
    public final SocialAccountRepository socialAccountRepositoryImpl(@NotNull SocialAccountApi api, @NotNull String accountToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(accountToken, "accountToken");
        return new SocialAccountRepositoryImpl(api, accountToken);
    }
}
