package ru.yoomoney.sdk.auth.analytics;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/auth/analytics/MigrationAcquireYandexAccountNotRegistered;", "Lru/yoomoney/sdk/auth/analytics/AnalyticsEvent;", "()V", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationAcquireYandexAccountNotRegistered extends AnalyticsEvent {

    @NotNull
    public static final MigrationAcquireYandexAccountNotRegistered INSTANCE = new MigrationAcquireYandexAccountNotRegistered();

    private MigrationAcquireYandexAccountNotRegistered() {
        super("migration.AfterYandexLogin", MapsKt.m151196g(TuplesKt.m150704a("type", "accountIsNotRegistered")), null);
    }
}
