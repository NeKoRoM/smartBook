package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.k4 */
/* JADX INFO: loaded from: classes4.dex */
public class C4534k4 {

    /* JADX INFO: renamed from: a */
    private final C5018j f55688a;

    /* JADX INFO: renamed from: b */
    private final JSONObject f55689b;

    /* JADX INFO: renamed from: com.applovin.impl.k4$a */
    /* JADX INFO: loaded from: classes12.dex */
    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    private C4534k4(JSONObject jSONObject, C5018j c5018j) {
        this.f55688a = c5018j;
        this.f55689b = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static C4534k4 m49215a(JSONObject jSONObject, C5018j c5018j) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "title", (JSONObject) null), C14170v8.h.f104159W, null);
        if ("TOS".equalsIgnoreCase(string) && c5018j.m52087u().m48435h() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string) && c5018j.m52087u().m48434g() == null) {
            return null;
        }
        return new C4534k4(jSONObject, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public String m49216a() {
        return JsonUtils.getString(this.f55689b, "destination_state_id", null);
    }

    /* JADX INFO: renamed from: b */
    public String m49217b() {
        return JsonUtils.getString(this.f55689b, NotificationCompat.CATEGORY_EVENT, null);
    }

    /* JADX INFO: renamed from: c */
    public a m49218c() {
        String string = JsonUtils.getString(this.f55689b, TtmlNode.TAG_STYLE, null);
        if ("default".equalsIgnoreCase(string)) {
            return a.POSITIVE;
        }
        return ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) ? a.NEGATIVE : a.NEUTRAL;
    }

    /* JADX INFO: renamed from: d */
    public String m49219d() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f55689b, "title", (JSONObject) null);
        return C5018j.m51950a(JsonUtils.getString(jSONObject, C14170v8.h.f104159W, ""), JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", null), null));
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + m49219d() + "destinationStateId=" + m49216a() + "event=" + m49217b() + "}";
    }
}
