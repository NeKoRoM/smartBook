package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.BiddingSettings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class go1 implements uk1<un1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f152868a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uk1<String> f152869b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ww1 f152870c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final z10 f152871d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21411cj f152872e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21713h4 f152873f;

    public go1(@NotNull hj1 reporter, @NotNull uk1<String> stringResponseParser, @NotNull ww1 systemCurrentTimeProvider, @NotNull z10 encryptionParametersParser, @NotNull C21411cj biddingSettingsDataParser) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(stringResponseParser, "stringResponseParser");
        Intrinsics.m151744j(systemCurrentTimeProvider, "systemCurrentTimeProvider");
        Intrinsics.m151744j(encryptionParametersParser, "encryptionParametersParser");
        Intrinsics.m151744j(biddingSettingsDataParser, "biddingSettingsDataParser");
        this.f152868a = reporter;
        this.f152869b = stringResponseParser;
        this.f152870c = systemCurrentTimeProvider;
        this.f152871d = encryptionParametersParser;
        this.f152872e = biddingSettingsDataParser;
        this.f152873f = new C21713h4(new fc0());
    }

    /* JADX INFO: renamed from: a */
    private static Long m136775a(JSONObject jsonObject) {
        Long l2;
        Object objOpt;
        Object objM150685b;
        gm0 gm0Var = gm0.f152852a;
        Intrinsics.m151744j(jsonObject, "jsonObject");
        Intrinsics.m151744j("ad_blocker_status_validity_duration", "name");
        if (!jsonObject.has("ad_blocker_status_validity_duration") || (objOpt = jsonObject.opt("ad_blocker_status_validity_duration")) == null) {
            l2 = null;
        } else {
            gm0 gm0Var2 = gm0.f152852a;
            String strValueOf = String.valueOf(objOpt);
            gm0Var2.getClass();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(Long.valueOf(Long.parseLong(strValueOf)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            if (Result.m150690g(objM150685b)) {
                objM150685b = null;
            }
            l2 = (Long) objM150685b;
        }
        if (l2 != null) {
            return Long.valueOf(l2.longValue() * 1000);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x01d2  */
    @Override // com.yandex.mobile.ads.impl.uk1
    /* JADX INFO: renamed from: a */
    public final un1 mo135094a(jk1 networkResponse) {
        y10 y10Var;
        Object objM150685b;
        Object objM150685b2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.m151744j(networkResponse, "networkResponse");
        String strMo135094a = this.f152869b.mo135094a(networkResponse);
        if (strMo135094a != null && strMo135094a.length() > 0) {
            try {
                JSONObject jsonObject = new JSONObject(strMo135094a);
                Long lM136775a = m136775a(jsonObject);
                boolean zOptBoolean = jsonObject.optBoolean("aab_disabled");
                boolean zOptBoolean2 = jsonObject.optBoolean("autograb_enabled");
                boolean zOptBoolean3 = jsonObject.optBoolean("custom_click_handling_enabled");
                boolean zOptBoolean4 = jsonObject.optBoolean("legacy_visibility_logic_enabled");
                boolean zOptBoolean5 = jsonObject.optBoolean("legacy_vast_tracking_enabled");
                boolean zOptBoolean6 = jsonObject.optBoolean("overlapping_view_tracking_enabled");
                boolean zOptBoolean7 = jsonObject.optBoolean("overlapping_window_tracking_enabled");
                boolean zOptBoolean8 = jsonObject.optBoolean("open_measurement_sdk_disabled");
                boolean zOptBoolean9 = jsonObject.optBoolean("multibanner_arrow_controls_disabled");
                gm0 gm0Var = gm0.f152852a;
                Intrinsics.m151744j(jsonObject, "jsonObject");
                Intrinsics.m151744j("visibility_error_indicator_enabled", "name");
                Boolean boolValueOf = jsonObject.has("visibility_error_indicator_enabled") ? Boolean.valueOf(jsonObject.optBoolean("visibility_error_indicator_enabled")) : null;
                String strOptString = jsonObject.optString("mraid_controller", null);
                String strOptString2 = jsonObject.optString("open_measurement_sdk_controller", null);
                String strOptString3 = jsonObject.optString("click_handler_type", null);
                String strM136897a = this.f152873f.m136897a(jsonObject);
                String strOptString4 = jsonObject.optString("divkit_font", null);
                String strOptString5 = jsonObject.optString("instream_design", null);
                boolean zOptBoolean10 = jsonObject.optBoolean("sensitive_mode_disabled");
                boolean zOptBoolean11 = jsonObject.optBoolean("hard_sensitive_mode_enabled");
                boolean zOptBoolean12 = jsonObject.optBoolean("encrypted_requests_enabled");
                Boolean boolValueOf2 = jsonObject.has("mediation_sensitive_mode_disabled") ? Boolean.valueOf(jsonObject.optBoolean("mediation_sensitive_mode_disabled")) : null;
                boolean zOptBoolean13 = jsonObject.optBoolean("fused_location_provider_disabled");
                boolean zOptBoolean14 = jsonObject.optBoolean("lock_screen_enabled");
                boolean zOptBoolean15 = jsonObject.optBoolean("impression_validation_on_click_enabled");
                boolean zOptBoolean16 = jsonObject.optBoolean("legacy_slider_impression_enabled");
                long jOptLong = jsonObject.optLong("reload_timeout");
                this.f152870c.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() + (jOptLong > 0 ? jOptLong * 1000 : 86400000L);
                int iOptInt = jsonObject.optInt("ad_ids_storage_size");
                int iOptInt2 = jsonObject.optInt("native_web_view_pool_size");
                long jOptLong2 = jsonObject.optLong("max_disk_cache_size_bytes_for_video");
                long jOptLong3 = jsonObject.optLong("max_disk_cache_size_bytes_for_request_queue");
                Integer numM136762b = gm0.m136762b("ad_request_max_retries", jsonObject);
                Boolean bool = boolValueOf2;
                Integer numM136762b2 = gm0.m136762b("ping_request_max_retries", jsonObject);
                Boolean bool2 = boolValueOf;
                boolean zOptBoolean17 = jsonObject.optBoolean("show_version_validation_error_log", false);
                boolean zOptBoolean18 = jsonObject.optBoolean("show_version_validation_error_indicator", false);
                boolean zOptBoolean19 = jsonObject.optBoolean("fullscreen_back_button_enabled", false);
                boolean zOptBoolean20 = jsonObject.optBoolean("divkit_disabled", false);
                boolean zOptBoolean21 = jsonObject.optBoolean("use_okhttp_network_stack", false);
                boolean zOptBoolean22 = jsonObject.optBoolean("location_consent", false);
                boolean zOptBoolean23 = jsonObject.optBoolean("libssl_enabled", false);
                JSONObject jSONObjectOptJSONObject2 = jsonObject.optJSONObject("bidding_settings");
                BiddingSettings biddingSettingsM134942b = jSONObjectOptJSONObject2 != null ? this.f152872e.m134942b(jSONObjectOptJSONObject2) : null;
                JSONObject jSONObjectOptJSONObject3 = jsonObject.optJSONObject("encryption");
                this.f152871d.getClass();
                if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("rsa")) == null) {
                    y10Var = null;
                } else {
                    String strOptString6 = jSONObjectOptJSONObject.optString("public_key", "");
                    Integer numM136762b3 = gm0.m136762b("version", jSONObjectOptJSONObject);
                    Intrinsics.m151741g(strOptString6);
                    if (strOptString6.length() <= 0 || numM136762b3 == null) {
                        y10Var = null;
                    } else {
                        y10Var = new y10(numM136762b3.intValue(), strOptString6);
                    }
                }
                y10 y10Var2 = y10Var;
                boolean zOptBoolean24 = jsonObject.optBoolean("legacy_render_tracking_enabled", false);
                BiddingSettings biddingSettings = biddingSettingsM134942b;
                boolean zOptBoolean25 = jsonObject.optBoolean("legacy_impression_callback_enabled", false);
                boolean zOptBoolean26 = jsonObject.optBoolean("close_fullscreen_with_adtune_disabled", false);
                boolean zOptBoolean27 = jsonObject.optBoolean("render_asset_validation_enabled", false);
                boolean zOptBoolean28 = jsonObject.optBoolean("automatic_sdk_initialization_delay_enabled", false);
                boolean zOptBoolean29 = jsonObject.optBoolean("native_banner_enabled", false);
                boolean zOptBoolean30 = jsonObject.optBoolean("use_divkit_close_action_instead_system_click", false);
                String strOptString7 = jsonObject.optString("banner_size_calculation_type", null);
                String strOptString8 = jsonObject.optString("startup_version", null);
                boolean zOptBoolean31 = jsonObject.optBoolean("app_open_ad_preloading_enabled", false);
                boolean zOptBoolean32 = jsonObject.optBoolean("interstitial_preloading_enabled", false);
                boolean zOptBoolean33 = jsonObject.optBoolean("rewarded_preloading_enabled", false);
                boolean zOptBoolean34 = jsonObject.optBoolean("new_false_click_tracking_enabled", false);
                boolean zOptBoolean35 = jsonObject.optBoolean("varioqub_enabled", false);
                boolean zOptBoolean36 = jsonObject.optBoolean("aab_http_check_disabled", false);
                Integer numM136762b4 = gm0.m136762b("aab_http_check_failed_requests_count", jsonObject);
                boolean zOptBoolean37 = jsonObject.optBoolean("crash_tracker_enabled", false);
                boolean zOptBoolean38 = jsonObject.optBoolean("error_tracker_enabled", false);
                boolean zOptBoolean39 = jsonObject.optBoolean("anr_tracker_enabled", false);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(Long.valueOf(jsonObject.getLong("anr_tracker_interval")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                }
                if (Result.m150690g(objM150685b)) {
                    objM150685b = null;
                }
                Long l2 = (Long) objM150685b;
                try {
                    objM150685b2 = Result.m150685b(Long.valueOf(jsonObject.getLong("anr_tracker_threshold")));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM150685b2 = Result.m150685b(ResultKt.m150694a(th2));
                }
                if (Result.m150690g(objM150685b2)) {
                    objM150685b2 = null;
                }
                Long l3 = (Long) objM150685b2;
                boolean zOptBoolean40 = jsonObject.optBoolean("crash_ignore_enabled", false);
                boolean zOptBoolean41 = jsonObject.optBoolean("time_stamping_tracking_urls_enabled", false);
                boolean zOptBoolean42 = jsonObject.optBoolean("app_ad_analytics_reporting_enabled", true);
                boolean zOptBoolean43 = jsonObject.optBoolean("app_metrica_easy_integration_auto_activation_disabled", false);
                un1.C22572a c22572aM141626r = new un1.C22572a().m141595b(numM136762b).m141601c(numM136762b2).m141588a(lM136775a).m141604c(zOptBoolean).m141613g(zOptBoolean2).m141582a(iOptInt).m141592b(iOptInt2).m141599c(jOptLong2).m141593b(jOptLong3).m141583a(jCurrentTimeMillis).m141610f(strOptString).m141612g(strOptString2).m141620l(zOptBoolean3).m141597b(strOptString7).m141605d(bool2).m141614h("7.6.0").m141566B(zOptBoolean14).m141594b(bool).m141575K(zOptBoolean10).m141627s(zOptBoolean11).m141626r(zOptBoolean13);
                int i3 = wp1.f160607l;
                return c22572aM141626r.m141600c(wp1.C22708a.m142505a().m142503j()).m141586a(wp1.C22708a.m142505a().m142498f()).m141633y(zOptBoolean4).m141617i(zOptBoolean26).m141632x(zOptBoolean5).m141571G(zOptBoolean6).m141572H(zOptBoolean7).m141570F(zOptBoolean8).m141567C(zOptBoolean9).m141628t(zOptBoolean15).m141631w(zOptBoolean16).m141630v(zOptBoolean24).m141577M(zOptBoolean17).m141576L(zOptBoolean18).m141608e(strOptString5).m141625q(zOptBoolean19).m141584a(biddingSettings).m141585a(y10Var2).m141622n(zOptBoolean25).m141621m(zOptBoolean20).m141580P(zOptBoolean21).m141565A(zOptBoolean22).m141634z(zOptBoolean23).m141589a(strM136897a).m141606d(strOptString4).m141623o(zOptBoolean12).m141573I(zOptBoolean27).m141603c(strOptString3).m141615h(zOptBoolean28).m141568D(zOptBoolean29).m141579O(zOptBoolean30).m141616i(strOptString8).m141611f(zOptBoolean31).m141629u(zOptBoolean32).m141574J(zOptBoolean33).m141569E(zOptBoolean34).m141581Q(zOptBoolean35).m141590a(zOptBoolean36).m141587a(numM136762b4).m141619k(zOptBoolean37).m141624p(zOptBoolean38).m141598b(zOptBoolean39).m141596b(l2).m141602c(l3).m141618j(zOptBoolean40).m141578N(zOptBoolean41).m141607d(zOptBoolean42).m141609e(zOptBoolean43).m141591a();
            } catch (JSONException e3) {
                dl0.m135497b(new Object[0]);
                this.f152868a.reportError("Can't parse sdk configuration response", e3);
            }
        }
        return null;
    }
}
