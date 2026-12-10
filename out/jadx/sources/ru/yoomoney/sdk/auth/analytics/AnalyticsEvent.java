package ru.yoomoney.sdk.auth.analytics;

import com.json.C14170v8;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001.\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789¨\u0006:"}, m150671d2 = {"Lru/yoomoney/sdk/auth/analytics/AnalyticsEvent;", "", C14170v8.h.f104181j0, "", "params", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getEventName", "()Ljava/lang/String;", "getParams", "()Ljava/util/Map;", "toString", "Lru/yoomoney/sdk/auth/analytics/EnrollmentSuccess;", "Lru/yoomoney/sdk/auth/analytics/LoginChoiceAccount;", "Lru/yoomoney/sdk/auth/analytics/LoginEnterPassword;", "Lru/yoomoney/sdk/auth/analytics/LoginEnterPhoneOrEmail;", "Lru/yoomoney/sdk/auth/analytics/LoginEnterSmsCode;", "Lru/yoomoney/sdk/auth/analytics/LoginFail;", "Lru/yoomoney/sdk/auth/analytics/LoginSuccess;", "Lru/yoomoney/sdk/auth/analytics/LogoutSuccess;", "Lru/yoomoney/sdk/auth/analytics/MigrationAcquireYandexAccountMigrated;", "Lru/yoomoney/sdk/auth/analytics/MigrationAcquireYandexAccountNotRegistered;", "Lru/yoomoney/sdk/auth/analytics/MigrationAcquireYandexRedirectInMigration;", "Lru/yoomoney/sdk/auth/analytics/MigrationChoiceAccount;", "Lru/yoomoney/sdk/auth/analytics/MigrationChoiceEmail;", "Lru/yoomoney/sdk/auth/analytics/MigrationChoicePhone;", "Lru/yoomoney/sdk/auth/analytics/MigrationConfirmEmail;", "Lru/yoomoney/sdk/auth/analytics/MigrationEnterEmail;", "Lru/yoomoney/sdk/auth/analytics/MigrationEnterPassword;", "Lru/yoomoney/sdk/auth/analytics/MigrationEnterPhone;", "Lru/yoomoney/sdk/auth/analytics/MigrationEnterSmsCode;", "Lru/yoomoney/sdk/auth/analytics/MigrationSuccess;", "Lru/yoomoney/sdk/auth/analytics/MigrationWhyMigrateScreenAuthorization;", "Lru/yoomoney/sdk/auth/analytics/MigrationWhyMigrateScreenBanner;", "Lru/yoomoney/sdk/auth/analytics/ProfileChangeEmailSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileChangeNameSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileChangePasswordSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileChangePhoneSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileRecoveryPasswordSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileSetEmailSuccess;", "Lru/yoomoney/sdk/auth/analytics/ProfileViewPersonalData;", "Lru/yoomoney/sdk/auth/analytics/RegistrationChoiceAccount;", "Lru/yoomoney/sdk/auth/analytics/RegistrationConfirmEmail;", "Lru/yoomoney/sdk/auth/analytics/RegistrationEnterEmail;", "Lru/yoomoney/sdk/auth/analytics/RegistrationEnterPassword;", "Lru/yoomoney/sdk/auth/analytics/RegistrationEnterPasswordTapOnEye;", "Lru/yoomoney/sdk/auth/analytics/RegistrationEnterPhone;", "Lru/yoomoney/sdk/auth/analytics/RegistrationEnterSmsCode;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsSberIDAddFromProfileSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsSberIDDeleteFromProfileSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsSberIDLoginSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsSberIDMigrationSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsSberIDRegistrationSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsVKIDAddFromProfileSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsVKIDDeleteFromProfileSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsVKIDLoginSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsVKIDMigrationSuccess;", "Lru/yoomoney/sdk/auth/analytics/SocialAccountsVKIDRegistrationSuccess;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class AnalyticsEvent {

    @NotNull
    private final String eventName;

    @Nullable
    private final Map<String, String> params;

    private AnalyticsEvent(String str, Map<String, String> map) {
        this.eventName = str;
        this.params = map;
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : map, null);
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final Map<String, String> getParams() {
        return this.params;
    }

    @NotNull
    public String toString() {
        Object objEntrySet;
        String str = this.eventName;
        Map<String, String> map = this.params;
        if (map == null || (objEntrySet = map.entrySet()) == null) {
            objEntrySet = "";
        }
        return str + " " + objEntrySet;
    }
}
