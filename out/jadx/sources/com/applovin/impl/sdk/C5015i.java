package com.applovin.impl.sdk;

import android.os.Bundle;
import android.view.View;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC4481io;
import com.applovin.impl.AbstractC4618me;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5351ze;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4397ge;
import com.applovin.impl.C4434he;
import com.applovin.impl.C4471ie;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5192v3;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C13293am;
import com.json.C13371cr;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.i */
/* JADX INFO: loaded from: classes.dex */
public class C5015i implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {

    /* JADX INFO: renamed from: a */
    private final C5018j f58281a;

    /* JADX INFO: renamed from: b */
    private final AppLovinCommunicator f58282b;

    C5015i(C5018j c5018j) {
        this.f58281a = c5018j;
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(C5018j.m51984m());
        this.f58282b = appLovinCommunicator;
        if (((Boolean) c5018j.m52027a(C5097sj.f58735B6)).booleanValue()) {
            appLovinCommunicator.m45486a(c5018j);
            appLovinCommunicator.subscribe(this, AbstractC4481io.f55290a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX INFO: renamed from: a */
    private Bundle m51916a(AbstractC4360fe abstractC4360fe) {
        View viewM48806o0;
        Bundle bundle = new Bundle();
        bundle.putString("id", abstractC4360fe.m47982R());
        bundle.putString("network_name", abstractC4360fe.m50515c());
        bundle.putString("max_ad_unit_id", abstractC4360fe.getAdUnitId());
        bundle.putString("third_party_ad_placement_id", abstractC4360fe.m47984T());
        bundle.putString("ad_format", abstractC4360fe.getFormat().getLabel());
        BundleUtils.putStringIfValid(CampaignEx.JSON_KEY_CREATIVE_ID, abstractC4360fe.getCreativeId(), bundle);
        BundleUtils.putStringIfValid("adomain", abstractC4360fe.m48006v(), bundle);
        BundleUtils.putStringIfValid("dsp_name", abstractC4360fe.getDspName(), bundle);
        if (abstractC4360fe.m47989Y()) {
            BundleUtils.putStringIfValid("hybrid_ad_format", abstractC4360fe.m47974I().getLabel(), bundle);
        }
        if (abstractC4360fe.m47990Z()) {
            bundle.putString("custom_js_network_name", abstractC4360fe.getNetworkName());
        } else if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(abstractC4360fe.m50515c())) {
            bundle.putString("custom_sdk_network_name", abstractC4360fe.getNetworkName());
        }
        bundle.putAll(JsonUtils.toBundle(abstractC4360fe.m48008x()));
        if (abstractC4360fe instanceof AbstractC4618me) {
            if (abstractC4360fe instanceof C4397ge) {
                viewM48806o0 = ((C4397ge) abstractC4360fe).m48009y();
            } else if (abstractC4360fe instanceof C4471ie) {
                C4471ie c4471ie = (C4471ie) abstractC4360fe;
                if (c4471ie.m48812u0()) {
                    viewM48806o0 = null;
                } else {
                    viewM48806o0 = c4471ie.m48806o0() != null ? c4471ie.m48806o0() : c4471ie.m48807p0();
                }
            } else {
                viewM48806o0 = null;
            }
            bundle.putString("ad_view", viewM48806o0 != null ? AbstractC5363zq.m54535a(viewM48806o0) : "N/A");
        } else if (abstractC4360fe instanceof C4434he) {
            Bundle bundle2 = ((C4434he) abstractC4360fe).m48523m0().getBundle("applovin_ad_view_info");
            bundle.putString("ad_view", BundleUtils.getString("ad_view_address", "N/A", bundle2));
            bundle.putString("video_view", BundleUtils.getString("video_view_address", "N/A", bundle2));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m51917a() {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("privacy_setting_updated")) {
            m51918a(new Bundle(), "privacy_setting_updated");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51918a(Bundle bundle, String str) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber(str)) {
            this.f58282b.getMessagingService().publish(CommunicatorMessageImpl.create(bundle, str, this));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51919a(AbstractC4360fe abstractC4360fe, String str) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("ad_callback_blocked_after_hidden")) {
            Bundle bundleM51916a = m51916a(abstractC4360fe);
            bundleM51916a.putString("callback_name", str);
            m51918a(bundleM51916a, "ad_callback_blocked_after_hidden");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51920a(MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("adapter_initialization_status")) {
            Bundle bundle = new Bundle();
            bundle.putString("adapter_class", str);
            bundle.putInt("init_status", initializationStatus.getCode());
            m51918a(bundle, "adapter_initialization_status");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51921a(String str, String str2) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("network_sdk_version_updated")) {
            Bundle bundle = new Bundle();
            bundle.putString("adapter_class", str2);
            bundle.putString("sdk_version", str);
            m51918a(bundle, "network_sdk_version_updated");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51922a(String str, String str2, int i3, Object obj, String str3, boolean z2) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("receive_http_response")) {
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("url", str2);
            bundle.putInt("code", i3);
            bundle.putBundle("body", JsonUtils.toBundle(obj));
            bundle.putBoolean("success", z2);
            BundleUtils.putString("error_message", str3, bundle);
            m51918a(bundle, "receive_http_response");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51923a(String str, String str2, String str3) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("responses")) {
            String strMaybeConvertToIndentedString = JsonUtils.maybeConvertToIndentedString(str3, 2);
            String strMaybeConvertToIndentedString2 = JsonUtils.maybeConvertToIndentedString(str, 2);
            Bundle bundle = new Bundle();
            bundle.putString("request_url", str2);
            bundle.putString("request_body", strMaybeConvertToIndentedString);
            bundle.putString(C13371cr.f99728n, strMaybeConvertToIndentedString2);
            m51918a(bundle, "responses");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51924a(List list) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("live_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m51918a(Bundle.EMPTY, "live_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("live_networks", new ArrayList<>(list));
            m51918a(bundle, "live_networks_updated");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51925a(JSONObject jSONObject, boolean z2) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("safedk_init")) {
            Bundle bundle = new Bundle();
            bundle.putString(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f58281a.m52043a0());
            bundle.putString("applovin_random_token", this.f58281a.m52026Z());
            bundle.putString("compass_random_token", this.f58281a.m52081r());
            bundle.putString(CommonUrlParts.DEVICE_TYPE, AppLovinSdkUtils.isTablet(C5018j.m51984m()) ? "tablet" : "phone");
            bundle.putString("init_success", String.valueOf(z2));
            bundle.putParcelableArrayList("installed_mediation_adapters", JsonUtils.toBundle(AbstractC5351ze.m54461a(this.f58281a)));
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "communicator_settings", (JSONObject) null);
            Bundle bundle2 = (Bundle) bundle.clone();
            bundle2.putString("user_id", this.f58281a.m52076o0().m53605c());
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "safedk_settings", new JSONObject());
            if (!((Boolean) this.f58281a.m52027a(C5097sj.f58743C6)).booleanValue()) {
                JSONObject jSONObject4 = new JSONObject();
                JsonUtils.putBoolean(jSONObject4, "deactivated", true);
                JsonUtils.putJSONObject(jSONObject3, "safeDKDeactivation", jSONObject4);
            }
            bundle2.putBundle("settings", JsonUtils.toBundle(jSONObject3));
            this.f58281a.m52003I();
            if (C5030n.m52216a()) {
                this.f58281a.m52003I().m52227a("CommunicatorService", "Sending \"safedk_init\" message: " + bundle);
            }
            m51918a(bundle2, "safedk_init");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m51926a(String str) {
        return AbstractC4481io.f55290a.contains(str);
    }

    /* JADX INFO: renamed from: b */
    public void m51927b(AbstractC4360fe abstractC4360fe) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("max_revenue_events")) {
            Bundle bundleM51916a = m51916a(abstractC4360fe);
            bundleM51916a.putAll(JsonUtils.toBundle(abstractC4360fe.m47981Q()));
            bundleM51916a.putString("country_code", this.f58281a.m52083s().getCountryCode());
            m51918a(bundleM51916a, "max_revenue_events");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51928b(AbstractC4360fe abstractC4360fe, String str) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("max_ad_events")) {
            Bundle bundleM51916a = m51916a(abstractC4360fe);
            bundleM51916a.putString("type", str);
            this.f58281a.m52003I();
            if (C5030n.m52216a()) {
                this.f58281a.m52003I().m52227a("CommunicatorService", "Sending \"max_ad_events\" message: " + bundleM51916a);
            }
            m51918a(bundleM51916a, "max_ad_events");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51929b(String str, String str2) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("user_info")) {
            Bundle bundle = new Bundle(2);
            bundle.putString("user_id", StringUtils.emptyIfNull(str));
            bundle.putString("applovin_random_token", str2);
            m51918a(bundle, "user_info");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51930b(List list) {
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue() && this.f58282b.hasSubscriber("test_mode_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m51918a(Bundle.EMPTY, "test_mode_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("test_mode_networks", new ArrayList<>(list));
            m51918a(bundle, "test_mode_networks_updated");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        Map<String, Object> map;
        if (((Boolean) this.f58281a.m52027a(C5097sj.f58735B6)).booleanValue()) {
            if ("send_http_request".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                Map<String, String> stringMap = BundleUtils.toStringMap(messageData.getBundle("query_params"));
                Map<String, Object> map2 = BundleUtils.toMap(messageData.getBundle("post_body"));
                Map<String, String> stringMap2 = BundleUtils.toStringMap(messageData.getBundle("headers"));
                String string = messageData.getString("id", "");
                if (!map2.containsKey(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY)) {
                    map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f58281a.m52043a0());
                }
                this.f58281a.m52023W().m52322e(new C5055d.b().m52365d(messageData.getString("url")).m52355a(messageData.getString("backup_url")).m52360b(stringMap).m52363c(map2).m52356a(stringMap2).m52357a(((Boolean) this.f58281a.m52027a(C5097sj.f58910a5)).booleanValue()).m52359b(string).m52358a());
                return;
            }
            if (!"send_http_request_v2".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                if ("set_ad_request_query_params".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.f58281a.m52067j().addCustomQueryParams(AbstractC5325yp.m54216a((Map) BundleUtils.toMap(appLovinCommunicatorMessage.getMessageData())));
                    return;
                } else if ("set_ad_request_post_body".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.f58281a.m52067j().setCustomPostBody(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                    return;
                } else {
                    if ("set_mediate_request_post_body_data".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                        this.f58281a.m52011P().setCustomPostBodyData(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                        return;
                    }
                    return;
                }
            }
            Bundle messageData2 = appLovinCommunicatorMessage.getMessageData();
            String string2 = messageData2.getString("http_method", C13293am.f99295b);
            long millis = messageData2.containsKey("timeout_sec") ? TimeUnit.SECONDS.toMillis(messageData2.getLong("timeout_sec")) : ((Long) this.f58281a.m52027a(C5097sj.f58994l3)).longValue();
            int i3 = messageData2.getInt("retry_count", ((Integer) this.f58281a.m52027a(C5097sj.f59002m3)).intValue());
            long millis2 = messageData2.containsKey("retry_delay_sec") ? TimeUnit.SECONDS.toMillis(messageData2.getLong("retry_delay_sec")) : ((Long) this.f58281a.m52027a(C5097sj.f59010n3)).longValue();
            Map<String, String> stringMap3 = BundleUtils.toStringMap(messageData2.getBundle("query_params"));
            long j3 = millis2;
            if (C13293am.f99294a.equalsIgnoreCase(string2)) {
                if (messageData2.getBoolean("include_data_collector_info", true)) {
                    stringMap3.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(this.f58281a.m52092x().m52148a(null, false, false))));
                }
                millis = millis;
                i3 = i3;
                map = null;
            } else {
                map = BundleUtils.toMap(messageData2.getBundle("post_body"));
                if (messageData2.getBoolean("include_data_collector_info", true)) {
                    Map mapM52139B = this.f58281a.m52092x().m52139B();
                    Map mapM52154m = this.f58281a.m52092x().m52154m();
                    if (mapM52154m.containsKey("idfv") && mapM52154m.containsKey("idfv_scope")) {
                        String str = (String) mapM52154m.get("idfv");
                        Integer num = (Integer) mapM52154m.get("idfv_scope");
                        num.intValue();
                        mapM52154m.remove("idfv");
                        mapM52154m.remove("idfv_scope");
                        mapM52139B.put("idfv", str);
                        mapM52139B.put("idfv_scope", num);
                    }
                    mapM52139B.put("server_installed_at", this.f58281a.m52027a(C5097sj.f59022p));
                    mapM52139B.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f58281a.m52043a0());
                    map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, mapM52139B);
                    map.put(C14170v8.h.f104137G, mapM52154m);
                } else {
                    millis = millis;
                    i3 = i3;
                }
            }
            this.f58281a.m52066i0().m52699a((AbstractRunnableC5321yl) new C5192v3(appLovinCommunicatorMessage.getPublisherId(), C5052a.m52259a(this.f58281a).mo52290b(messageData2.getString("url")).mo52284a(messageData2.getString("backup_url")).mo52291b(stringMap3).mo52294c(string2).mo52285a((Map) BundleUtils.toStringMap(messageData2.getBundle("headers"))).mo52286a(map != null ? new JSONObject(map) : null).mo52293c((int) millis).mo52281a(i3).mo52289b((int) j3).mo52283a((Object) new JSONObject()).mo52287a(messageData2.getBoolean("is_encoding_enabled", false)).mo52288a(), this.f58281a), C5137tm.b.OTHER);
        }
    }
}
