package com.bytedance.sdk.openadsdk.p177eT.YFl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.eT.YFl.vc */
/* JADX INFO: loaded from: classes10.dex */
public class C6852vc extends AbstractC5974wN<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: Sg */
    private final C6706hQ f67158Sg;
    private final String YFl;

    public C6852vc(String str, C6706hQ c6706hQ) {
        this.f67158Sg = c6706hQ;
        this.YFl = str;
    }

    public static void YFl(C5968lG c5968lG, C6706hQ c6706hQ) {
        c5968lG.YFl("appInfo", new C6852vc("appInfo", c6706hQ));
        c5968lG.YFl("adInfo", new C6852vc("adInfo", c6706hQ));
        c5968lG.YFl("sendLog", new C6852vc("sendLog", c6706hQ));
        c5968lG.YFl("playable_style", new C6852vc("playable_style", c6706hQ));
        c5968lG.YFl("getTemplateInfo", new C6852vc("getTemplateInfo", c6706hQ));
        c5968lG.YFl("getTeMaiAds", new C6852vc("getTeMaiAds", c6706hQ));
        c5968lG.YFl(C14170v8.h.f104190o, new C6852vc(C14170v8.h.f104190o, c6706hQ));
        c5968lG.YFl("getScreenSize", new C6852vc("getScreenSize", c6706hQ));
        c5968lG.YFl("getCloseButtonInfo", new C6852vc("getCloseButtonInfo", c6706hQ));
        c5968lG.YFl("getVolume", new C6852vc("getVolume", c6706hQ));
        c5968lG.YFl("removeLoading", new C6852vc("removeLoading", c6706hQ));
        c5968lG.YFl("sendReward", new C6852vc("sendReward", c6706hQ));
        c5968lG.YFl("subscribe_app_ad", new C6852vc("subscribe_app_ad", c6706hQ));
        c5968lG.YFl("download_app_ad", new C6852vc("download_app_ad", c6706hQ));
        c5968lG.YFl("cancel_download_app_ad", new C6852vc("cancel_download_app_ad", c6706hQ));
        c5968lG.YFl("unsubscribe_app_ad", new C6852vc("unsubscribe_app_ad", c6706hQ));
        c5968lG.YFl("landscape_click", new C6852vc("landscape_click", c6706hQ));
        c5968lG.YFl("clickEvent", new C6852vc("clickEvent", c6706hQ));
        c5968lG.YFl("renderDidFinish", new C6852vc("renderDidFinish", c6706hQ));
        c5968lG.YFl("dynamicTrack", new C6852vc("dynamicTrack", c6706hQ));
        c5968lG.YFl("skipVideo", new C6852vc("skipVideo", c6706hQ));
        c5968lG.YFl("muteVideo", new C6852vc("muteVideo", c6706hQ));
        c5968lG.YFl("changeVideoState", new C6852vc("changeVideoState", c6706hQ));
        c5968lG.YFl("getCurrentVideoState", new C6852vc("getCurrentVideoState", c6706hQ));
        c5968lG.YFl("send_temai_product_ids", new C6852vc("send_temai_product_ids", c6706hQ));
        c5968lG.YFl("getMaterialMeta", new C6852vc("getMaterialMeta", c6706hQ));
        c5968lG.YFl("endcard_load", new C6852vc("endcard_load", c6706hQ));
        c5968lG.YFl("pauseWebView", new C6852vc("pauseWebView", c6706hQ));
        c5968lG.YFl("pauseWebViewTimers", new C6852vc("pauseWebViewTimers", c6706hQ));
        c5968lG.YFl("webview_time_track", new C6852vc("webview_time_track", c6706hQ));
        c5968lG.YFl("openPrivacy", new C6852vc("openPrivacy", c6706hQ));
        c5968lG.YFl("openAdLandPageLinks", new C6852vc("openAdLandPageLinks", c6706hQ));
        c5968lG.YFl("getNativeSiteCustomData", new C6852vc("getNativeSiteCustomData", c6706hQ));
        c5968lG.YFl(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new C6852vc(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, c6706hQ));
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
    @Nullable
    public JSONObject YFl(@NonNull JSONObject jSONObject, @NonNull C5973vc c5973vc) throws Exception {
        C6706hQ.Sg sg = new C6706hQ.Sg();
        sg.YFl = NotificationCompat.CATEGORY_CALL;
        sg.f66597tN = this.YFl;
        sg.AlY = jSONObject;
        return this.f67158Sg.YFl(sg, 3);
    }
}
