package ru.yoomoney.sdk.auth.password.create.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.analytics.AnalyticsEvent;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.analytics.MigrationEnterPassword;
import ru.yoomoney.sdk.auth.analytics.ProfileRecoveryPasswordSuccess;
import ru.yoomoney.sdk.auth.analytics.RegistrationEnterPassword;
import ru.yoomoney.sdk.auth.analytics.RegistrationEnterPasswordTapOnEye;
import ru.yoomoney.sdk.auth.api.ProcessKt;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/impl/PasswordCreateAnalyticsLogger;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$AnalyticsLogger;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;)V", "handleProgressState", "", "action", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "invoke", "state", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordCreateAnalyticsLogger implements PasswordCreate.AnalyticsLogger {

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.ENROLLMENT.ordinal()] = 1;
            iArr[ProcessType.MIGRATION.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PasswordCreateAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
    }

    private final void handleProgressState(PasswordCreate.Action action) {
        if ((action instanceof PasswordCreate.Action.SetPasswordSuccess) && ProcessKt.toProcessType(((PasswordCreate.Action.SetPasswordSuccess) action).getProcess()) == ProcessType.PASSWORD_RECOVERY) {
            this.analyticsLogger.onNewEvent(ProfileRecoveryPasswordSuccess.INSTANCE);
        }
    }

    @Override // ru.yoomoney.sdk.auth.password.create.PasswordCreate.AnalyticsLogger
    public void invoke(@NotNull PasswordCreate.State state, @NotNull PasswordCreate.Action action) {
        AnalyticsLogger analyticsLogger;
        AnalyticsEvent analyticsEvent;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!(state instanceof PasswordCreate.State.FillingPassword)) {
            if (state instanceof PasswordCreate.State.Progress) {
                handleProgressState(action);
                return;
            }
            return;
        }
        if (action instanceof PasswordCreate.Action.SendAnalyticsForScreen) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[((PasswordCreate.Action.SendAnalyticsForScreen) action).getProcessType().ordinal()];
            if (i3 == 1) {
                analyticsLogger = this.analyticsLogger;
                analyticsEvent = RegistrationEnterPassword.INSTANCE;
            } else {
                if (i3 != 2) {
                    return;
                }
                analyticsLogger = this.analyticsLogger;
                analyticsEvent = MigrationEnterPassword.INSTANCE;
            }
        } else {
            if (!(action instanceof PasswordCreate.Action.DisplayPassword)) {
                return;
            }
            if (WhenMappings.$EnumSwitchMapping$0[((PasswordCreate.Action.DisplayPassword) action).getProcessType().ordinal()] != 1) {
                return;
            }
            analyticsLogger = this.analyticsLogger;
            analyticsEvent = RegistrationEnterPasswordTapOnEye.INSTANCE;
        }
        analyticsLogger.onNewEvent(analyticsEvent);
    }
}
