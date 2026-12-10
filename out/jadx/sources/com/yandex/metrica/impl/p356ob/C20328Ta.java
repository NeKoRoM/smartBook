package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C12918ad;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.PreloadInfo;
import com.yandex.metrica.YandexMetricaConfig;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ta */
/* JADX INFO: loaded from: classes6.dex */
public class C20328Ta implements InterfaceC20453Ya<YandexMetricaConfig> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20041Hm f146334a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20615eb f146335b;

    @VisibleForTesting
    C20328Ta(@NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull C20615eb c20615eb) {
        this.f146334a = interfaceC20041Hm;
        this.f146335b = c20615eb;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private JSONObject m131349a(@Nullable Location location) throws JSONException {
        if (location == null) {
            return null;
        }
        return new JSONObject().putOpt(IronSourceConstants.EVENTS_PROVIDER, location.getProvider()).put("timestamp", location.getTime()).put(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, location.getAccuracy()).put("altitude", location.getAltitude()).put("lon", location.getLongitude()).put(C12918ad.f95479q, location.getLatitude()).put("direction", location.getBearing()).put("speed", location.getSpeed());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20453Ya
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo131350a(@Nullable YandexMetricaConfig yandexMetricaConfig) {
        JSONArray jSONArray;
        YandexMetricaConfig yandexMetricaConfig2 = yandexMetricaConfig;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (yandexMetricaConfig2 != null) {
                JSONObject jSONObjectPutOpt = jSONObject2.put("api_key", yandexMetricaConfig2.apiKey).putOpt("app_version", yandexMetricaConfig2.appVersion).putOpt("session_timeout", yandexMetricaConfig2.sessionTimeout).putOpt("crash_reporting", yandexMetricaConfig2.crashReporting).putOpt("native_crash_reporting", yandexMetricaConfig2.nativeCrashReporting).putOpt("location", m131349a(yandexMetricaConfig2.location)).putOpt("location_tracking", yandexMetricaConfig2.locationTracking).putOpt("logs", yandexMetricaConfig2.logs);
                PreloadInfo preloadInfo = yandexMetricaConfig2.preloadInfo;
                jSONObjectPutOpt.putOpt("preload_info", preloadInfo == null ? null : new JSONObject().putOpt("tracking_id", preloadInfo.getTrackingId()).putOpt("additional_parameters", C21166ym.m133503f(preloadInfo.getAdditionalParams()))).putOpt("first_activation_as_update", yandexMetricaConfig2.firstActivationAsUpdate).putOpt("statistics_sending", yandexMetricaConfig2.statisticsSending).putOpt("max_reports_in_database_count", yandexMetricaConfig2.maxReportsInDatabaseCount).putOpt("error_environment", C21166ym.m133503f(yandexMetricaConfig2.errorEnvironment)).putOpt("user_profile_id", yandexMetricaConfig2.userProfileID).putOpt("revenue_auto_tracking_enabled", yandexMetricaConfig2.revenueAutoTrackingEnabled).putOpt("sessions_auto_tracking_enabled", yandexMetricaConfig2.sessionsAutoTrackingEnabled).putOpt("app_open_tracking_enabled", yandexMetricaConfig2.appOpenTrackingEnabled);
                if (yandexMetricaConfig2 instanceof C21199l) {
                    C21199l c21199l = (C21199l) yandexMetricaConfig2;
                    JSONObject jSONObjectPutOpt2 = jSONObject2.putOpt(CommonUrlParts.DEVICE_TYPE, c21199l.f149432a).putOpt("clids", C21166ym.m133503f(c21199l.f149433b)).putOpt("distribution_referrer", c21199l.f149434c);
                    List list = c21199l.f149435d;
                    if (list == null) {
                        jSONArray = null;
                    } else {
                        jSONArray = list.isEmpty() ? new JSONArray() : C21166ym.m133489b((List<?>) list);
                    }
                    JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("custom_hosts", jSONArray).putOpt(CommonUrlParts.APP_VERSION_CODE, c21199l.f149436e).putOpt("dispatch_period_seconds", c21199l.f149437f).putOpt("max_reports_count", c21199l.f149438g).putOpt("app_environment", C21166ym.m133503f(c21199l.f149439h)).putOpt("preload_info_auto_tracking", c21199l.f149440i).putOpt("permissions_collection", c21199l.f149441j).putOpt("anr_monitoring", c21199l.f149442k);
                    this.f146335b.getClass();
                    jSONObjectPutOpt3.putOpt("pulse_config", null).putOpt("rtm_config", null).put("crash_transformer_set", c21199l.f149443l != null);
                }
            }
            jSONObject.putOpt("config", jSONObject2).putOpt("process_name", ((C19941Dm) this.f146334a).m130190b());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
