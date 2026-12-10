package io.appmetrica.analytics;

import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.AbstractC23888X3;
import io.appmetrica.analytics.impl.AbstractC23995bb;
import io.appmetrica.analytics.impl.AbstractC24168hn;
import io.appmetrica.analytics.impl.C23352Am;
import io.appmetrica.analytics.impl.C23932Z;
import io.appmetrica.analytics.impl.C24464t5;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class AppMetricaConfig {

    @NonNull
    public final Map<String, Object> additionalConfig;

    @Nullable
    public final Boolean anrMonitoring;

    @Nullable
    public final Integer anrMonitoringTimeout;

    @NonNull
    public final String apiKey;

    @Nullable
    public final Integer appBuildNumber;

    @Nullable
    public final Map<String, String> appEnvironment;

    @Nullable
    public final Boolean appOpenTrackingEnabled;

    @Nullable
    public final String appVersion;

    @Nullable
    public final Boolean crashReporting;

    @Nullable
    public final ICrashTransformer crashTransformer;

    @Nullable
    public final List<String> customHosts;

    @Nullable
    public final Boolean dataSendingEnabled;

    @Nullable
    public final String deviceType;

    @Nullable
    public final Integer dispatchPeriodSeconds;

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
    public final Integer maxReportsCount;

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
    public final String userProfileID;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        /* JADX INFO: renamed from: C */
        private static final C23352Am f162564C = new C23352Am(new C23932Z());

        /* JADX INFO: renamed from: A */
        private List f162565A;

        /* JADX INFO: renamed from: B */
        private final HashMap f162566B;

        /* JADX INFO: renamed from: a */
        private final C24464t5 f162567a;

        /* JADX INFO: renamed from: b */
        private final String f162568b;

        /* JADX INFO: renamed from: c */
        private String f162569c;

        /* JADX INFO: renamed from: d */
        private Integer f162570d;

        /* JADX INFO: renamed from: e */
        private Boolean f162571e;

        /* JADX INFO: renamed from: f */
        private Boolean f162572f;

        /* JADX INFO: renamed from: g */
        private Location f162573g;

        /* JADX INFO: renamed from: h */
        private Boolean f162574h;

        /* JADX INFO: renamed from: i */
        private Boolean f162575i;

        /* JADX INFO: renamed from: j */
        private PreloadInfo f162576j;

        /* JADX INFO: renamed from: k */
        private Boolean f162577k;

        /* JADX INFO: renamed from: l */
        private Boolean f162578l;

        /* JADX INFO: renamed from: m */
        private Integer f162579m;

        /* JADX INFO: renamed from: n */
        private final LinkedHashMap f162580n;

        /* JADX INFO: renamed from: o */
        private String f162581o;

        /* JADX INFO: renamed from: p */
        private Boolean f162582p;

        /* JADX INFO: renamed from: q */
        private Boolean f162583q;

        /* JADX INFO: renamed from: r */
        private Boolean f162584r;

        /* JADX INFO: renamed from: s */
        private String f162585s;

        /* JADX INFO: renamed from: t */
        private Integer f162586t;

        /* JADX INFO: renamed from: u */
        private Integer f162587u;

        /* JADX INFO: renamed from: v */
        private Integer f162588v;

        /* JADX INFO: renamed from: w */
        private final LinkedHashMap f162589w;

        /* JADX INFO: renamed from: x */
        private ICrashTransformer f162590x;

        /* JADX INFO: renamed from: y */
        private Boolean f162591y;

        /* JADX INFO: renamed from: z */
        private Integer f162592z;

        private Builder(String str) {
            this.f162580n = new LinkedHashMap();
            this.f162589w = new LinkedHashMap();
            this.f162566B = new HashMap();
            f162564C.mo143960a(str);
            this.f162567a = new C24464t5(str);
            this.f162568b = str;
        }

        /* synthetic */ Builder(String str, int i3) {
            this(str);
        }

        @NonNull
        public AppMetricaConfig build() {
            return new AppMetricaConfig(this, 0);
        }

        @NonNull
        public Builder handleFirstActivationAsUpdate(boolean z2) {
            this.f162577k = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withAdditionalConfig(@NonNull String str, @Nullable Object obj) {
            this.f162566B.put(str, obj);
            return this;
        }

        @NonNull
        public Builder withAnrMonitoring(boolean z2) {
            this.f162591y = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withAnrMonitoringTimeout(int i3) {
            this.f162592z = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withAppBuildNumber(int i3) {
            if (i3 < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid %1$s. %1$s should be positive.", "App Build Number"));
            }
            this.f162586t = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
            this.f162589w.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withAppOpenTrackingEnabled(boolean z2) {
            this.f162584r = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withAppVersion(@Nullable String str) {
            this.f162569c = str;
            return this;
        }

        @NonNull
        public Builder withCrashReporting(boolean z2) {
            this.f162571e = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withCrashTransformer(@Nullable ICrashTransformer iCrashTransformer) {
            this.f162590x = iCrashTransformer;
            return this;
        }

        @NonNull
        public Builder withCustomHosts(@NonNull List<String> list) {
            this.f162565A = CollectionUtils.unmodifiableListCopy(list);
            return this;
        }

        @NonNull
        public Builder withDataSendingEnabled(boolean z2) {
            this.f162578l = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withDeviceType(@Nullable String str) {
            this.f162585s = str;
            return this;
        }

        @NonNull
        public Builder withDispatchPeriodSeconds(int i3) {
            this.f162587u = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
            this.f162580n.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withLocation(@Nullable Location location) {
            this.f162573g = location;
            return this;
        }

        @NonNull
        public Builder withLocationTracking(boolean z2) {
            this.f162574h = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withLogs() {
            this.f162575i = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsCount(int i3) {
            this.f162588v = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i3) {
            this.f162579m = Integer.valueOf(this.f162567a.m145829a(i3));
            return this;
        }

        @NonNull
        public Builder withNativeCrashReporting(boolean z2) {
            this.f162572f = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withPreloadInfo(@Nullable PreloadInfo preloadInfo) {
            this.f162576j = preloadInfo;
            return this;
        }

        @NonNull
        public Builder withRevenueAutoTrackingEnabled(boolean z2) {
            this.f162582p = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i3) {
            this.f162570d = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withSessionsAutoTrackingEnabled(boolean z2) {
            this.f162583q = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f162581o = str;
            return this;
        }
    }

    private AppMetricaConfig(Builder builder) {
        this.apiKey = builder.f162568b;
        this.appVersion = builder.f162569c;
        this.sessionTimeout = builder.f162570d;
        this.crashReporting = builder.f162571e;
        this.nativeCrashReporting = builder.f162572f;
        this.location = builder.f162573g;
        this.locationTracking = builder.f162574h;
        this.logs = builder.f162575i;
        this.preloadInfo = builder.f162576j;
        this.firstActivationAsUpdate = builder.f162577k;
        this.dataSendingEnabled = builder.f162578l;
        this.maxReportsInDatabaseCount = builder.f162579m;
        this.errorEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f162580n);
        this.userProfileID = builder.f162581o;
        this.revenueAutoTrackingEnabled = builder.f162582p;
        this.sessionsAutoTrackingEnabled = builder.f162583q;
        this.appOpenTrackingEnabled = builder.f162584r;
        this.deviceType = builder.f162585s;
        this.appBuildNumber = builder.f162586t;
        this.dispatchPeriodSeconds = builder.f162587u;
        this.maxReportsCount = builder.f162588v;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f162589w);
        this.crashTransformer = builder.f162590x;
        this.anrMonitoring = builder.f162591y;
        this.anrMonitoringTimeout = builder.f162592z;
        this.customHosts = builder.f162565A;
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f162566B);
    }

    /* synthetic */ AppMetricaConfig(Builder builder, int i3) {
        this(builder);
    }

    protected AppMetricaConfig(@NonNull AppMetricaConfig appMetricaConfig) {
        this.apiKey = appMetricaConfig.apiKey;
        this.appVersion = appMetricaConfig.appVersion;
        this.sessionTimeout = appMetricaConfig.sessionTimeout;
        this.crashReporting = appMetricaConfig.crashReporting;
        this.nativeCrashReporting = appMetricaConfig.nativeCrashReporting;
        this.location = appMetricaConfig.location;
        this.locationTracking = appMetricaConfig.locationTracking;
        this.logs = appMetricaConfig.logs;
        this.preloadInfo = appMetricaConfig.preloadInfo;
        this.firstActivationAsUpdate = appMetricaConfig.firstActivationAsUpdate;
        this.dataSendingEnabled = appMetricaConfig.dataSendingEnabled;
        this.maxReportsInDatabaseCount = appMetricaConfig.maxReportsInDatabaseCount;
        this.errorEnvironment = appMetricaConfig.errorEnvironment;
        this.userProfileID = appMetricaConfig.userProfileID;
        this.revenueAutoTrackingEnabled = appMetricaConfig.revenueAutoTrackingEnabled;
        this.sessionsAutoTrackingEnabled = appMetricaConfig.sessionsAutoTrackingEnabled;
        this.appOpenTrackingEnabled = appMetricaConfig.appOpenTrackingEnabled;
        this.deviceType = appMetricaConfig.deviceType;
        this.appBuildNumber = appMetricaConfig.appBuildNumber;
        this.dispatchPeriodSeconds = appMetricaConfig.dispatchPeriodSeconds;
        this.maxReportsCount = appMetricaConfig.maxReportsCount;
        this.appEnvironment = appMetricaConfig.appEnvironment;
        this.crashTransformer = appMetricaConfig.crashTransformer;
        this.anrMonitoring = appMetricaConfig.anrMonitoring;
        this.anrMonitoringTimeout = appMetricaConfig.anrMonitoringTimeout;
        this.customHosts = appMetricaConfig.customHosts;
        this.additionalConfig = appMetricaConfig.additionalConfig;
    }

    @Nullable
    public static AppMetricaConfig fromJson(String str) {
        AppMetricaConfig appMetricaConfig;
        HashMap mapM144928c;
        HashMap mapM144928c2;
        HashMap mapM144928c3;
        if (TextUtils.isEmpty(str)) {
            appMetricaConfig = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Builder builderNewConfigBuilder = newConfigBuilder(jSONObject.getString("apikey"));
                if (jSONObject.has("app_version")) {
                    builderNewConfigBuilder.withAppVersion(jSONObject.optString("app_version"));
                }
                if (jSONObject.has("session_timeout")) {
                    builderNewConfigBuilder.withSessionTimeout(jSONObject.getInt("session_timeout"));
                }
                builderNewConfigBuilder.withLocation(AbstractC23888X3.m144711a(jSONObject.optString("location")));
                builderNewConfigBuilder.withPreloadInfo(AbstractC23888X3.m144713b(jSONObject.optString("preload_info")));
                if (jSONObject.has("logs") && jSONObject.optBoolean("logs")) {
                    builderNewConfigBuilder.withLogs();
                }
                if (jSONObject.has("crash_enabled")) {
                    builderNewConfigBuilder.withCrashReporting(jSONObject.optBoolean("crash_enabled"));
                }
                if (jSONObject.has("crash_native_enabled")) {
                    builderNewConfigBuilder.withNativeCrashReporting(jSONObject.optBoolean("crash_native_enabled"));
                }
                if (jSONObject.has("location_enabled")) {
                    builderNewConfigBuilder.withLocationTracking(jSONObject.optBoolean("location_enabled"));
                }
                if (jSONObject.has("max_reports_in_db_count")) {
                    builderNewConfigBuilder.withMaxReportsInDatabaseCount(jSONObject.optInt("max_reports_in_db_count"));
                }
                if (jSONObject.has("error_environment") && (mapM144928c3 = AbstractC23995bb.m144928c(jSONObject.optString("error_environment"))) != null) {
                    for (Map.Entry entry : mapM144928c3.entrySet()) {
                        builderNewConfigBuilder.withErrorEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (jSONObject.has("first_activation_as_update")) {
                    builderNewConfigBuilder.handleFirstActivationAsUpdate(jSONObject.optBoolean("first_activation_as_update"));
                }
                if (jSONObject.has("data_sending_enabled")) {
                    builderNewConfigBuilder.withDataSendingEnabled(jSONObject.optBoolean("data_sending_enabled"));
                }
                if (jSONObject.has("user_profile_id")) {
                    appMetricaConfig = null;
                    try {
                        builderNewConfigBuilder.withUserProfileID(jSONObject.optString("user_profile_id", null));
                    } catch (Throwable unused) {
                    }
                } else {
                    appMetricaConfig = null;
                }
                if (jSONObject.has("revenue_auto_tracking_enabled")) {
                    builderNewConfigBuilder.withRevenueAutoTrackingEnabled(jSONObject.optBoolean("revenue_auto_tracking_enabled"));
                }
                if (jSONObject.has("sessions_auto_tracking_enabled")) {
                    builderNewConfigBuilder.withSessionsAutoTrackingEnabled(jSONObject.optBoolean("sessions_auto_tracking_enabled"));
                }
                if (jSONObject.has("app_open_tracking_enabled")) {
                    builderNewConfigBuilder.withAppOpenTrackingEnabled(jSONObject.optBoolean("app_open_tracking_enabled"));
                }
                if (jSONObject.has(CommonUrlParts.DEVICE_TYPE)) {
                    builderNewConfigBuilder.withDeviceType(jSONObject.optString(CommonUrlParts.DEVICE_TYPE));
                }
                if (jSONObject.has(CommonUrlParts.APP_VERSION_CODE)) {
                    builderNewConfigBuilder.withAppBuildNumber(jSONObject.optInt(CommonUrlParts.APP_VERSION_CODE));
                }
                if (jSONObject.has("dispatch_period_seconds")) {
                    builderNewConfigBuilder.withDispatchPeriodSeconds(jSONObject.optInt("dispatch_period_seconds"));
                }
                if (jSONObject.has("max_reports_count")) {
                    builderNewConfigBuilder.withMaxReportsCount(jSONObject.optInt("max_reports_count"));
                }
                if (jSONObject.has("app_environment") && (mapM144928c2 = AbstractC23995bb.m144928c(jSONObject.optString("app_environment"))) != null) {
                    for (Map.Entry entry2 : mapM144928c2.entrySet()) {
                        builderNewConfigBuilder.withAppEnvironmentValue((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
                if (jSONObject.has("anr_monitoring")) {
                    builderNewConfigBuilder.withAnrMonitoring(jSONObject.optBoolean("anr_monitoring"));
                }
                if (jSONObject.has("anr_monitoring_timeout")) {
                    builderNewConfigBuilder.withAnrMonitoringTimeout(jSONObject.optInt("anr_monitoring_timeout"));
                }
                if (jSONObject.has("customHosts")) {
                    builderNewConfigBuilder.withCustomHosts(AbstractC23995bb.m144924a(jSONObject.optJSONArray("customHosts")));
                }
                if (jSONObject.has("additional_config") && (mapM144928c = AbstractC23995bb.m144928c(jSONObject.optString("additional_config"))) != null) {
                    for (Map.Entry entry3 : mapM144928c.entrySet()) {
                        builderNewConfigBuilder.withAdditionalConfig((String) entry3.getKey(), entry3.getValue());
                    }
                }
                return builderNewConfigBuilder.build();
            } catch (Throwable unused2) {
                appMetricaConfig = null;
            }
        }
        return appMetricaConfig;
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str, 0);
    }

    public String toJson() {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apikey", this.apiKey);
            jSONObject.put("app_version", this.appVersion);
            jSONObject.put("session_timeout", this.sessionTimeout);
            jSONObject.put("location", AbstractC23888X3.m144712a(this.location));
            PreloadInfo preloadInfo = this.preloadInfo;
            JSONObject jSONObject2 = null;
            if (preloadInfo == null) {
                string = null;
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("trackid", preloadInfo.getTrackingId());
                    Map<String, String> additionalParams = preloadInfo.getAdditionalParams();
                    jSONObject3.put("params", additionalParams == null ? null : new JSONObject(additionalParams));
                    string = jSONObject3.toString();
                } catch (Throwable unused) {
                    string = null;
                }
            }
            jSONObject.put("preload_info", string);
            jSONObject.put("logs", this.logs);
            jSONObject.put("crash_enabled", this.crashReporting);
            jSONObject.put("crash_native_enabled", this.nativeCrashReporting);
            jSONObject.put("location_enabled", this.locationTracking);
            jSONObject.put("max_reports_in_db_count", this.maxReportsInDatabaseCount);
            Map<String, String> map = this.errorEnvironment;
            jSONObject.put("error_environment", map == null ? null : new JSONObject(map));
            jSONObject.put("first_activation_as_update", this.firstActivationAsUpdate);
            jSONObject.put("data_sending_enabled", this.dataSendingEnabled);
            jSONObject.put("user_profile_id", this.userProfileID);
            jSONObject.put("revenue_auto_tracking_enabled", this.revenueAutoTrackingEnabled);
            jSONObject.put("sessions_auto_tracking_enabled", this.sessionsAutoTrackingEnabled);
            jSONObject.put("app_open_tracking_enabled", this.appOpenTrackingEnabled);
            jSONObject.put(CommonUrlParts.DEVICE_TYPE, this.deviceType);
            jSONObject.put(CommonUrlParts.APP_VERSION_CODE, this.appBuildNumber);
            jSONObject.put("dispatch_period_seconds", this.dispatchPeriodSeconds);
            jSONObject.put("max_reports_count", this.maxReportsCount);
            Map<String, String> map2 = this.appEnvironment;
            jSONObject.put("app_environment", map2 == null ? null : new JSONObject(map2));
            jSONObject.put("anr_monitoring", this.anrMonitoring);
            jSONObject.put("anr_monitoring_timeout", this.anrMonitoringTimeout);
            List<String> list = this.customHosts;
            if (list != null) {
                jSONObject.put("customHosts", AbstractC24168hn.m145266a((Collection) list) ? null : new JSONArray((Collection) list));
            }
            Map<String, Object> map3 = this.additionalConfig;
            if (map3 != null) {
                jSONObject2 = new JSONObject(map3);
            }
            jSONObject.put("additional_config", jSONObject2);
            return jSONObject.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }
}
