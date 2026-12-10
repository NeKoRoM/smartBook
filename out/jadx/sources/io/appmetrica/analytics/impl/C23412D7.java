package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.D7 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23412D7 implements InterfaceC24445sc {

    /* JADX INFO: renamed from: a */
    public Location f163097a;

    /* JADX INFO: renamed from: b */
    public Boolean f163098b;

    /* JADX INFO: renamed from: c */
    public Boolean f163099c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f163100d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f163101e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public boolean f163102f;

    /* JADX INFO: renamed from: g */
    public String f163103g;

    /* JADX INFO: renamed from: h */
    public boolean f163104h;

    /* JADX INFO: renamed from: i */
    public C23663Nh f163105i;

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144062a(@Nullable Location location) {
        this.f163097a = location;
    }

    /* JADX INFO: renamed from: a */
    public final void m144063a(C23663Nh c23663Nh) {
        this.f163105i = c23663Nh;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144064a(String str, String str2) {
        this.f163101e.put(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144065a(boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        this.f163098b = boolValueOf;
        C23663Nh c23663Nh = this.f163105i;
        if (c23663Nh != null) {
            Boolean bool = this.f163099c;
            if (AbstractC24168hn.m145264a(boolValueOf)) {
                c23663Nh.f163619a.f164187b.setLocationTracking(z2);
            }
            if (AbstractC24168hn.m145264a(bool)) {
                c23663Nh.f163619a.f164187b.setDataSendingEnabled(bool.booleanValue());
            }
            C23794T5 c23794t5M144584a = C23794T5.m144584a();
            C23793T4 c23793t4 = c23663Nh.f163619a;
            c23663Nh.m144413a(C23663Nh.m144410a(c23794t5M144584a, c23793t4), c23793t4, 1, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final AppMetricaConfig m144066b(AppMetricaConfig appMetricaConfig) {
        if (this.f163104h) {
            return appMetricaConfig;
        }
        AppMetricaConfig.Builder builderNewConfigBuilder = AppMetricaConfig.newConfigBuilder(appMetricaConfig.apiKey);
        builderNewConfigBuilder.withDeviceType(appMetricaConfig.deviceType);
        builderNewConfigBuilder.withPreloadInfo(appMetricaConfig.preloadInfo);
        builderNewConfigBuilder.withLocation(appMetricaConfig.location);
        if (AbstractC24168hn.m145264a(appMetricaConfig.appVersion)) {
            builderNewConfigBuilder.withAppVersion(appMetricaConfig.appVersion);
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.dispatchPeriodSeconds)) {
            builderNewConfigBuilder.withDispatchPeriodSeconds(appMetricaConfig.dispatchPeriodSeconds.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.appBuildNumber)) {
            builderNewConfigBuilder.withAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.maxReportsCount)) {
            builderNewConfigBuilder.withMaxReportsCount(appMetricaConfig.maxReportsCount.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.logs) && appMetricaConfig.logs.booleanValue()) {
            builderNewConfigBuilder.withLogs();
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.sessionTimeout)) {
            builderNewConfigBuilder.withSessionTimeout(appMetricaConfig.sessionTimeout.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.sessionsAutoTrackingEnabled)) {
            builderNewConfigBuilder.withSessionsAutoTrackingEnabled(appMetricaConfig.sessionsAutoTrackingEnabled.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.crashReporting)) {
            builderNewConfigBuilder.withCrashReporting(appMetricaConfig.crashReporting.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.nativeCrashReporting)) {
            builderNewConfigBuilder.withNativeCrashReporting(appMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.locationTracking)) {
            builderNewConfigBuilder.withLocationTracking(appMetricaConfig.locationTracking.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.firstActivationAsUpdate)) {
            builderNewConfigBuilder.handleFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.dataSendingEnabled)) {
            builderNewConfigBuilder.withDataSendingEnabled(appMetricaConfig.dataSendingEnabled.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.anrMonitoring)) {
            builderNewConfigBuilder.withAnrMonitoring(appMetricaConfig.anrMonitoring.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.anrMonitoringTimeout)) {
            builderNewConfigBuilder.withAnrMonitoringTimeout(appMetricaConfig.anrMonitoringTimeout.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.maxReportsInDatabaseCount)) {
            builderNewConfigBuilder.withMaxReportsInDatabaseCount(appMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.crashTransformer)) {
            builderNewConfigBuilder.withCrashTransformer(appMetricaConfig.crashTransformer);
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.userProfileID)) {
            builderNewConfigBuilder.withUserProfileID(appMetricaConfig.userProfileID);
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.revenueAutoTrackingEnabled)) {
            builderNewConfigBuilder.withRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
        if (AbstractC24168hn.m145264a(appMetricaConfig.appOpenTrackingEnabled)) {
            builderNewConfigBuilder.withAppOpenTrackingEnabled(appMetricaConfig.appOpenTrackingEnabled.booleanValue());
        }
        if (AbstractC24168hn.m145264a((Object) appMetricaConfig.customHosts)) {
            builderNewConfigBuilder.withCustomHosts(appMetricaConfig.customHosts);
        }
        LinkedHashMap linkedHashMap = this.f163100d;
        if (!AbstractC24168hn.m145267a((Map) linkedHashMap)) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                builderNewConfigBuilder.withAppEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, String> map = appMetricaConfig.appEnvironment;
        if (!AbstractC24168hn.m145267a((Map) map)) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                builderNewConfigBuilder.withAppEnvironmentValue(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = this.f163101e;
        if (!AbstractC24168hn.m145267a((Map) linkedHashMap2)) {
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                builderNewConfigBuilder.withErrorEnvironmentValue((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
        Map<String, String> map2 = appMetricaConfig.errorEnvironment;
        if (!AbstractC24168hn.m145267a((Map) map2)) {
            for (Map.Entry<String, String> entry4 : map2.entrySet()) {
                builderNewConfigBuilder.withErrorEnvironmentValue(entry4.getKey(), entry4.getValue());
            }
        }
        Map<String, Object> map3 = appMetricaConfig.additionalConfig;
        if (!AbstractC24168hn.m145267a((Map) map3)) {
            for (Map.Entry<String, Object> entry5 : map3.entrySet()) {
                builderNewConfigBuilder.withAdditionalConfig(entry5.getKey(), entry5.getValue());
            }
        }
        Boolean bool = this.f163098b;
        if (appMetricaConfig.locationTracking == null && AbstractC24168hn.m145264a(bool)) {
            builderNewConfigBuilder.withLocationTracking(bool.booleanValue());
        }
        Location location = this.f163097a;
        if (appMetricaConfig.location == null && AbstractC24168hn.m145264a(location)) {
            builderNewConfigBuilder.withLocation(location);
        }
        Boolean bool2 = this.f163099c;
        if (appMetricaConfig.dataSendingEnabled == null && AbstractC24168hn.m145264a(bool2)) {
            builderNewConfigBuilder.withDataSendingEnabled(bool2.booleanValue());
        }
        if (!AbstractC24168hn.m145264a(appMetricaConfig.userProfileID) && AbstractC24168hn.m145264a(this.f163103g)) {
            builderNewConfigBuilder.withUserProfileID(this.f163103g);
        }
        this.f163104h = true;
        this.f163097a = null;
        this.f163098b = null;
        this.f163099c = null;
        this.f163100d.clear();
        this.f163101e.clear();
        this.f163102f = false;
        this.f163103g = null;
        return builderNewConfigBuilder.build();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void clearAppEnvironment() {
        this.f163102f = true;
        this.f163100d.clear();
    }

    /* JADX INFO: renamed from: k */
    public final Location m144067k() {
        return this.f163097a;
    }

    /* JADX INFO: renamed from: l */
    public final Boolean m144068l() {
        return this.f163099c;
    }

    /* JADX INFO: renamed from: m */
    public final Boolean m144069m() {
        return this.f163098b;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m144070n() {
        return this.f163102f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void putAppEnvironmentValue(String str, String str2) {
        this.f163100d.put(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void setDataSendingEnabled(boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        this.f163099c = boolValueOf;
        C23663Nh c23663Nh = this.f163105i;
        if (c23663Nh != null) {
            Boolean bool = this.f163098b;
            if (AbstractC24168hn.m145264a(bool)) {
                c23663Nh.f163619a.f164187b.setLocationTracking(bool.booleanValue());
            }
            if (AbstractC24168hn.m145264a(boolValueOf)) {
                c23663Nh.f163619a.f164187b.setDataSendingEnabled(z2);
            }
            C23794T5 c23794t5M144584a = C23794T5.m144584a();
            C23793T4 c23793t4 = c23663Nh.f163619a;
            c23663Nh.m144413a(C23663Nh.m144410a(c23794t5M144584a, c23793t4), c23793t4, 1, null);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void setUserProfileID(@Nullable String str) {
        this.f163103g = str;
    }
}
