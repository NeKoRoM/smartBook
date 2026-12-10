package ru.yoomoney.sdk.auth.email.enter.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.analytics.AnalyticsEvent;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.analytics.MigrationEnterEmail;
import ru.yoomoney.sdk.auth.analytics.RegistrationEnterEmail;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.email.enter.EmailEnter;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/impl/EmailEnterAnalyticsLogger;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$AnalyticsLogger;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;)V", "invoke", "", "state", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$State;", "action", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailEnterAnalyticsLogger implements EmailEnter.AnalyticsLogger {

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    /* JADX INFO: loaded from: classes4.dex */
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

    public EmailEnterAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
    }

    @Override // ru.yoomoney.sdk.auth.email.enter.EmailEnter.AnalyticsLogger
    public void invoke(@NotNull EmailEnter.State state, @NotNull EmailEnter.Action action) {
        AnalyticsLogger analyticsLogger;
        AnalyticsEvent analyticsEvent;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if ((state instanceof EmailEnter.State.Content) && (action instanceof EmailEnter.Action.SendAnalyticsForScreen)) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[((EmailEnter.Action.SendAnalyticsForScreen) action).getProcessType().ordinal()];
            if (i3 == 1) {
                analyticsLogger = this.analyticsLogger;
                analyticsEvent = RegistrationEnterEmail.INSTANCE;
            } else {
                if (i3 != 2) {
                    return;
                }
                analyticsLogger = this.analyticsLogger;
                analyticsEvent = MigrationEnterEmail.INSTANCE;
            }
            analyticsLogger.onNewEvent(analyticsEvent);
        }
    }
}
