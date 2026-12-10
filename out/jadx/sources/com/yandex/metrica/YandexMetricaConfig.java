package com.yandex.metrica;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20345U2;
import com.yandex.metrica.impl.p356ob.C20979ro;
import com.yandex.metrica.impl.p356ob.C21064v1;
import com.yandex.metrica.impl.p356ob.C21087vo;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class YandexMetricaConfig {

    @NonNull
    public final String apiKey;

    @Nullable
    public final Boolean appOpenTrackingEnabled;

    @Nullable
    public final String appVersion;

    @Nullable
    public final Boolean crashReporting;

    @Nullable
    public final Map<String, String> errorEnvironment;

    @Nullable
    public final Boolean firstActivationAsUpdate;

    @Nullable
    public final Location location;

    @Nullable
    public final Boolean locationTracking;

    @Nullable
    public final Boolean logs;

    @Nullable
    public final Integer maxReportsInDatabaseCount;

    @Nullable
    public final Boolean nativeCrashReporting;

    @Nullable
    public final PreloadInfo preloadInfo;

    @Nullable
    public final Boolean revenueAutoTrackingEnabled;

    @Nullable
    public final Integer sessionTimeout;

    @Nullable
    public final Boolean sessionsAutoTrackingEnabled;

    @Nullable
    public final Boolean statisticsSending;

    @Nullable
    public final String userProfileID;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {

        /* JADX INFO: renamed from: r */
        private static final InterfaceC21060uo f144509r = new C20979ro(new C21087vo());

        /* JADX INFO: renamed from: a */
        private final String f144510a;

        /* JADX INFO: renamed from: b */
        private String f144511b;

        /* JADX INFO: renamed from: c */
        private Integer f144512c;

        /* JADX INFO: renamed from: d */
        private Boolean f144513d;

        /* JADX INFO: renamed from: e */
        private Boolean f144514e;

        /* JADX INFO: renamed from: f */
        private Location f144515f;

        /* JADX INFO: renamed from: g */
        private Boolean f144516g;

        /* JADX INFO: renamed from: h */
        private Boolean f144517h;

        /* JADX INFO: renamed from: i */
        private PreloadInfo f144518i;

        /* JADX INFO: renamed from: j */
        private Boolean f144519j;

        /* JADX INFO: renamed from: k */
        private Boolean f144520k;

        /* JADX INFO: renamed from: l */
        private Integer f144521l;

        /* JADX INFO: renamed from: m */
        private LinkedHashMap f144522m = new LinkedHashMap();

        /* JADX INFO: renamed from: n */
        private String f144523n;

        /* JADX INFO: renamed from: o */
        private Boolean f144524o;

        /* JADX INFO: renamed from: p */
        private Boolean f144525p;

        /* JADX INFO: renamed from: q */
        private Boolean f144526q;

        protected Builder(String str) {
            ((C20979ro) f144509r).mo130566a(str);
            this.f144510a = str;
        }

        @NonNull
        public YandexMetricaConfig build() {
            return new YandexMetricaConfig(this);
        }

        @NonNull
        public Builder handleFirstActivationAsUpdate(boolean z2) {
            this.f144519j = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withAppOpenTrackingEnabled(boolean z2) {
            this.f144526q = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withAppVersion(@Nullable String str) {
            this.f144511b = str;
            return this;
        }

        @NonNull
        public Builder withCrashReporting(boolean z2) {
            this.f144513d = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
            this.f144522m.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withLocation(@Nullable Location location) {
            this.f144515f = location;
            return this;
        }

        @NonNull
        public Builder withLocationTracking(boolean z2) {
            this.f144516g = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withLogs() {
            this.f144517h = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i3) {
            this.f144521l = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withNativeCrashReporting(boolean z2) {
            this.f144514e = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withPreloadInfo(@Nullable PreloadInfo preloadInfo) {
            this.f144518i = preloadInfo;
            return this;
        }

        @NonNull
        public Builder withRevenueAutoTrackingEnabled(boolean z2) {
            this.f144524o = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i3) {
            this.f144512c = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withSessionsAutoTrackingEnabled(boolean z2) {
            this.f144525p = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withStatisticsSending(boolean z2) {
            this.f144520k = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f144523n = str;
            return this;
        }
    }

    protected YandexMetricaConfig(Builder builder) {
        this.apiKey = builder.f144510a;
        this.appVersion = builder.f144511b;
        this.sessionTimeout = builder.f144512c;
        this.crashReporting = builder.f144513d;
        this.nativeCrashReporting = builder.f144514e;
        this.location = builder.f144515f;
        this.locationTracking = builder.f144516g;
        this.logs = builder.f144517h;
        this.preloadInfo = builder.f144518i;
        this.firstActivationAsUpdate = builder.f144519j;
        this.statisticsSending = builder.f144520k;
        this.maxReportsInDatabaseCount = builder.f144521l;
        this.errorEnvironment = Collections.unmodifiableMap(builder.f144522m);
        this.userProfileID = builder.f144523n;
        this.revenueAutoTrackingEnabled = builder.f144524o;
        this.sessionsAutoTrackingEnabled = builder.f144525p;
        this.appOpenTrackingEnabled = builder.f144526q;
    }

    protected YandexMetricaConfig(YandexMetricaConfig yandexMetricaConfig) {
        this.apiKey = yandexMetricaConfig.apiKey;
        this.appVersion = yandexMetricaConfig.appVersion;
        this.sessionTimeout = yandexMetricaConfig.sessionTimeout;
        this.crashReporting = yandexMetricaConfig.crashReporting;
        this.nativeCrashReporting = yandexMetricaConfig.nativeCrashReporting;
        this.location = yandexMetricaConfig.location;
        this.locationTracking = yandexMetricaConfig.locationTracking;
        this.logs = yandexMetricaConfig.logs;
        this.preloadInfo = yandexMetricaConfig.preloadInfo;
        this.firstActivationAsUpdate = yandexMetricaConfig.firstActivationAsUpdate;
        this.statisticsSending = yandexMetricaConfig.statisticsSending;
        this.maxReportsInDatabaseCount = yandexMetricaConfig.maxReportsInDatabaseCount;
        this.errorEnvironment = yandexMetricaConfig.errorEnvironment;
        this.userProfileID = yandexMetricaConfig.userProfileID;
        this.revenueAutoTrackingEnabled = yandexMetricaConfig.revenueAutoTrackingEnabled;
        this.sessionsAutoTrackingEnabled = yandexMetricaConfig.sessionsAutoTrackingEnabled;
        this.appOpenTrackingEnabled = yandexMetricaConfig.appOpenTrackingEnabled;
    }

    @NonNull
    public static Builder createBuilderFromConfig(@NonNull YandexMetricaConfig yandexMetricaConfig) {
        Builder builderNewConfigBuilder = newConfigBuilder(yandexMetricaConfig.apiKey);
        if (C20345U2.m131418a((Object) yandexMetricaConfig.appVersion)) {
            builderNewConfigBuilder.withAppVersion(yandexMetricaConfig.appVersion);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.sessionTimeout)) {
            builderNewConfigBuilder.withSessionTimeout(yandexMetricaConfig.sessionTimeout.intValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.crashReporting)) {
            builderNewConfigBuilder.withCrashReporting(yandexMetricaConfig.crashReporting.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.nativeCrashReporting)) {
            builderNewConfigBuilder.withNativeCrashReporting(yandexMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.location)) {
            builderNewConfigBuilder.withLocation(yandexMetricaConfig.location);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.locationTracking)) {
            builderNewConfigBuilder.withLocationTracking(yandexMetricaConfig.locationTracking.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.logs) && yandexMetricaConfig.logs.booleanValue()) {
            builderNewConfigBuilder.withLogs();
        }
        if (C20345U2.m131418a(yandexMetricaConfig.preloadInfo)) {
            builderNewConfigBuilder.withPreloadInfo(yandexMetricaConfig.preloadInfo);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.firstActivationAsUpdate)) {
            builderNewConfigBuilder.handleFirstActivationAsUpdate(yandexMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.statisticsSending)) {
            builderNewConfigBuilder.withStatisticsSending(yandexMetricaConfig.statisticsSending.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.maxReportsInDatabaseCount)) {
            builderNewConfigBuilder.withMaxReportsInDatabaseCount(yandexMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (C20345U2.m131418a((Object) yandexMetricaConfig.errorEnvironment)) {
            for (Map.Entry<String, String> entry : yandexMetricaConfig.errorEnvironment.entrySet()) {
                builderNewConfigBuilder.withErrorEnvironmentValue(entry.getKey(), entry.getValue());
            }
        }
        if (C20345U2.m131418a((Object) yandexMetricaConfig.userProfileID)) {
            builderNewConfigBuilder.withUserProfileID(yandexMetricaConfig.userProfileID);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.revenueAutoTrackingEnabled)) {
            builderNewConfigBuilder.withRevenueAutoTrackingEnabled(yandexMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.sessionsAutoTrackingEnabled)) {
            builderNewConfigBuilder.withSessionsAutoTrackingEnabled(yandexMetricaConfig.sessionsAutoTrackingEnabled.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.appOpenTrackingEnabled)) {
            builderNewConfigBuilder.withAppOpenTrackingEnabled(yandexMetricaConfig.appOpenTrackingEnabled.booleanValue());
        }
        return builderNewConfigBuilder;
    }

    public static YandexMetricaConfig fromJson(String str) {
        return new C21064v1().m133139a(str);
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str);
    }

    public String toJson() {
        return new C21064v1().m133140a(this);
    }
}
