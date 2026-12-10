package ru.yoomoney.sdk.auth.finishing.success.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.analytics.AnalyticsEvent;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.analytics.EnrollmentSuccess;
import ru.yoomoney.sdk.auth.analytics.LoginFail;
import ru.yoomoney.sdk.auth.analytics.LoginSuccess;
import ru.yoomoney.sdk.auth.analytics.MigrationSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsSberIDLoginSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsSberIDMigrationSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsSberIDRegistrationSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsVKIDLoginSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsVKIDMigrationSuccess;
import ru.yoomoney.sdk.auth.analytics.SocialAccountsVKIDRegistrationSuccess;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountSuccessResult;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010\u0016\u001a\u00020\u0015*\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/impl/AuthFinishingAnalyticsLogger;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$AnalyticsLogger;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;)V", "invoke", "", "state", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "action", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "onFailProcessEvent", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "onSuccessProcessEvent", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "sendBindSocialAccountEnrollmentEventIfNeeded", "sendBindSocialAccountLoginEventIfNeeded", "sendBindSocialAccountMigrationEventIfNeeded", "isSberIdBinded", "", "isVKIdBinded", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingAnalyticsLogger implements AuthFinishingSuccess.AnalyticsLogger {

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.LOGIN.ordinal()] = 1;
            iArr[ProcessType.ENROLLMENT.ordinal()] = 2;
            iArr[ProcessType.MIGRATION.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AuthFinishingAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
    }

    private final boolean isSberIdBinded(BindSocialAccountResult bindSocialAccountResult) {
        return (bindSocialAccountResult instanceof BindSocialAccountSuccessResult) && bindSocialAccountResult.getService() == OauthServiceProvider.SBER;
    }

    private final boolean isVKIdBinded(BindSocialAccountResult bindSocialAccountResult) {
        return (bindSocialAccountResult instanceof BindSocialAccountSuccessResult) && bindSocialAccountResult.getService() == OauthServiceProvider.VK;
    }

    private final void onFailProcessEvent(ProcessType processType) {
        LoginFail loginFail = WhenMappings.$EnumSwitchMapping$0[processType.ordinal()] == 1 ? LoginFail.INSTANCE : null;
        if (loginFail != null) {
            this.analyticsLogger.onNewEvent(loginFail);
        }
    }

    private final void onSuccessProcessEvent(ProcessType processType, BindSocialAccountResult bindSocialAccountResult) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[processType.ordinal()];
        if (i3 == 1) {
            this.analyticsLogger.onNewEvent(LoginSuccess.INSTANCE);
            sendBindSocialAccountLoginEventIfNeeded(bindSocialAccountResult);
        } else if (i3 == 2) {
            this.analyticsLogger.onNewEvent(EnrollmentSuccess.INSTANCE);
            sendBindSocialAccountEnrollmentEventIfNeeded(bindSocialAccountResult);
        } else {
            if (i3 != 3) {
                return;
            }
            this.analyticsLogger.onNewEvent(MigrationSuccess.INSTANCE);
            sendBindSocialAccountMigrationEventIfNeeded(bindSocialAccountResult);
        }
    }

    private final void sendBindSocialAccountEnrollmentEventIfNeeded(BindSocialAccountResult bindSocialAccountResult) {
        AnalyticsLogger analyticsLogger;
        AnalyticsEvent analyticsEvent;
        if (isSberIdBinded(bindSocialAccountResult)) {
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsSberIDRegistrationSuccess.INSTANCE;
        } else {
            if (!isVKIdBinded(bindSocialAccountResult)) {
                return;
            }
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsVKIDRegistrationSuccess.INSTANCE;
        }
        analyticsLogger.onNewEvent(analyticsEvent);
    }

    private final void sendBindSocialAccountLoginEventIfNeeded(BindSocialAccountResult bindSocialAccountResult) {
        AnalyticsLogger analyticsLogger;
        AnalyticsEvent analyticsEvent;
        if (isSberIdBinded(bindSocialAccountResult)) {
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsSberIDLoginSuccess.INSTANCE;
        } else {
            if (!isVKIdBinded(bindSocialAccountResult)) {
                return;
            }
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsVKIDLoginSuccess.INSTANCE;
        }
        analyticsLogger.onNewEvent(analyticsEvent);
    }

    private final void sendBindSocialAccountMigrationEventIfNeeded(BindSocialAccountResult bindSocialAccountResult) {
        AnalyticsLogger analyticsLogger;
        AnalyticsEvent analyticsEvent;
        if (isSberIdBinded(bindSocialAccountResult)) {
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsSberIDMigrationSuccess.INSTANCE;
        } else {
            if (!isVKIdBinded(bindSocialAccountResult)) {
                return;
            }
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = SocialAccountsVKIDMigrationSuccess.INSTANCE;
        }
        analyticsLogger.onNewEvent(analyticsEvent);
    }

    @Override // ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess.AnalyticsLogger
    public void invoke(@NotNull AuthFinishingSuccess.State state, @NotNull AuthFinishingSuccess.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AuthFinishingSuccess.State.Progress) {
            if (action instanceof AuthFinishingSuccess.Action.SuccessAccount) {
                AuthFinishingSuccess.Action.SuccessAccount successAccount = (AuthFinishingSuccess.Action.SuccessAccount) action;
                onSuccessProcessEvent(successAccount.getProcessType(), successAccount.getBindSocialAccountResult());
            } else if (action instanceof AuthFinishingSuccess.Action.FailAccount) {
                onFailProcessEvent(((AuthFinishingSuccess.Action.FailAccount) action).getProcessType());
            }
        }
    }
}
