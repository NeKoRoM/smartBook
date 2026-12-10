package com.bytedance.sdk.openadsdk.AlY;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.lG */
/* JADX INFO: loaded from: classes4.dex */
public class C6245lG implements InterfaceC6225wN {
    private Boolean AlY;
    private JSONArray DSW;

    /* JADX INFO: renamed from: Sg */
    private Wwa f65041Sg;
    private String YFl;
    private JSONArray qsH;

    /* JADX INFO: renamed from: tN */
    private Boolean f65042tN;

    /* JADX INFO: renamed from: vc */
    private JSONObject f65043vc;

    /* JADX INFO: renamed from: wN */
    private Boolean f65044wN;

    protected C6245lG() {
        this.YFl = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.f65042tN = bool;
        this.AlY = bool;
        this.f65044wN = bool;
    }

    public C6245lG(int i3, String str, Wwa wwa) {
        Boolean bool = Boolean.FALSE;
        this.f65042tN = bool;
        this.AlY = bool;
        this.f65044wN = bool;
        this.YFl = str;
        this.f65041Sg = wwa;
        this.f65043vc = new JSONObject();
        this.DSW = new JSONArray();
        this.qsH = new JSONArray();
        YFl(this.f65043vc, "webview_source", Integer.valueOf(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(JSONObject jSONObject, String str, Object obj) {
        YFl(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(JSONObject jSONObject, String str, Object obj, boolean z2) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public boolean m57894lG() {
        if (this.f65044wN.booleanValue()) {
            return true;
        }
        return this.AlY.booleanValue() && this.f65042tN.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6223tN
    public void AlY() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.26
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    public void AlY(final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.18
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6223tN
    public void DSW() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.30
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    public void DSW(final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.22
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.AlY
    /* JADX INFO: renamed from: EH */
    public void mo57821EH() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.16
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6222Sg
    /* JADX INFO: renamed from: GA */
    public void mo57823GA() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.14
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                C6245lG.this.YFl(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
                C6245lG c6245lG2 = C6245lG.this;
                c6245lG2.YFl(c6245lG2.f65043vc, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6223tN
    public void NjR() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.3
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "type", "native_enterBackground");
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.DSW, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.AlY
    /* JADX INFO: renamed from: Sg */
    public void mo57822Sg() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.12
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57825Sg(final int i3, final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.13
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "code", Integer.valueOf(i3));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    /* JADX INFO: renamed from: Sg */
    public void mo57831Sg(final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "jsb", str);
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    /* JADX INFO: renamed from: Sg */
    public void mo57832Sg(final String str, final long j3, final long j4, final int i3) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j4 < j3) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "start_ts", Long.valueOf(j3));
                C6245lG.this.YFl(jSONObject, "end_ts", Long.valueOf(j4));
                C6245lG.this.YFl(jSONObject, "intercept_type", Integer.valueOf(i3));
                C6245lG.this.YFl(jSONObject, "type", "intercept_js");
                C6245lG.this.YFl(jSONObject, "url", str);
                C6245lG.this.YFl(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j4 - j3));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.qsH, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    /* JADX INFO: renamed from: Sg */
    public void mo57833Sg(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (C6245lG.this.f65043vc == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C6245lG c6245lG = C6245lG.this;
                    c6245lG.YFl(c6245lG.f65043vc, next, jSONObject.opt(next));
                }
                C6245lG.this.AlY = Boolean.TRUE;
                C6245lG.this.YoT();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.AlY
    public void YFl() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(jSONObject, "render_sequence", Integer.valueOf(c6245lG.f65041Sg.UZM()));
                if (C6245lG.this.f65041Sg != null) {
                    if (C6245lG.this.f65041Sg.mo59327lu() != null) {
                        if (C6245lG.this.f65041Sg.mo59327lu().pDU()) {
                            C6245lG.this.YFl(jSONObject, "webview_count", Integer.valueOf(C6105wN.YFl().AlY()));
                            C6245lG.this.YFl(jSONObject, "available_cache_count", Integer.valueOf(C6105wN.YFl().AlY()));
                        } else {
                            C6245lG.this.YFl(jSONObject, "webview_count", Integer.valueOf(C6105wN.YFl().m57409tN()));
                            C6245lG.this.YFl(jSONObject, "available_cache_count", Integer.valueOf(C6105wN.YFl().m57409tN()));
                        }
                    } else if (C6245lG.this.f65041Sg.mo59280UI() != null) {
                        C6245lG.this.YFl(jSONObject, "webview_count", Integer.valueOf(C6105wN.YFl().AlY()));
                        C6245lG.this.YFl(jSONObject, "available_cache_count", Integer.valueOf(C6105wN.YFl().AlY()));
                    }
                }
                C6245lG c6245lG2 = C6245lG.this;
                c6245lG2.YFl(c6245lG2.f65043vc, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    public void YFl(final int i3) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.24
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "isWebViewCache", Integer.valueOf(i3));
                if (C6245lG.this.f65041Sg != null) {
                    if (C6245lG.this.f65041Sg.mo59330mB()) {
                        C6245lG.this.YFl(jSONObject, "engine_version", "v3");
                    } else {
                        C6245lG.this.YFl(jSONObject, "engine_version", "v1");
                    }
                }
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "before_webview_request", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.AlY
    public void YFl(final int i3, final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.23
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "code", Integer.valueOf(i3));
                String str2 = str;
                if (str2 != null) {
                    C6245lG.this.YFl(jSONObject, "reason", str2);
                }
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    public void YFl(final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "jsb", str);
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "webview_jsb_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    public void YFl(final String str, final long j3, final long j4, final int i3) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j4 < j3) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "start_ts", Long.valueOf(j3));
                C6245lG.this.YFl(jSONObject, "end_ts", Long.valueOf(j4));
                C6245lG.this.YFl(jSONObject, "intercept_type", Integer.valueOf(i3));
                C6245lG.this.YFl(jSONObject, "type", "intercept_html");
                C6245lG.this.YFl(jSONObject, "url", str);
                C6245lG.this.YFl(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j4 - j3));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.qsH, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    public void YFl(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.29
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                C6245lG.this.YFl(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN
    public void YFl(boolean z2) {
        this.f65044wN = Boolean.valueOf(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN
    public void YoT() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.10
            @Override // java.lang.Runnable
            public void run() {
                if (C6245lG.this.m57894lG()) {
                    if (C6245lG.this.DSW != null && C6245lG.this.DSW.length() != 0) {
                        try {
                            C6245lG.this.f65043vc.put("native_switchBackgroundAndForeground", C6245lG.this.DSW);
                        } catch (Exception unused) {
                        }
                    }
                    if (C6245lG.this.qsH != null && C6245lG.this.qsH.length() != 0) {
                        try {
                            C6245lG.this.f65043vc.put("intercept_source", C6245lG.this.qsH);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", C6245lG.this.f65043vc);
                    } catch (JSONException e3) {
                        com.bytedance.sdk.component.utils.YoT.YFl("WebviewTimeTrack", "trySendTrackInfo json error", e3);
                    }
                    if (com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58916lG() && C6245lG.this.f65043vc != null) {
                        JSONObject unused3 = C6245lG.this.f65043vc;
                    }
                    C6247tN.m57909Sg(C6245lG.this.f65041Sg, C6245lG.this.YFl, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN
    /* JADX INFO: renamed from: eT */
    public void mo57836eT() {
        this.f65042tN = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6223tN
    /* JADX INFO: renamed from: nc */
    public void mo57830nc() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.4
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG.this.YFl(jSONObject, "type", "native_enterForeground");
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.DSW, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6222Sg
    public void pDU() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.15
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6223tN
    public void qsH() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.AlY
    public void rkt() {
        try {
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.17
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    C6245lG c6245lG = C6245lG.this;
                    c6245lG.YFl(c6245lG.f65043vc, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6222Sg
    /* JADX INFO: renamed from: tN */
    public void mo57824tN() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.25
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    /* JADX INFO: renamed from: tN */
    public void mo57826tN(final int i3, final String str) {
        try {
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    C6245lG.this.YFl(jSONObject, "code", Integer.valueOf(i3));
                    C6245lG c6245lG = C6245lG.this;
                    c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    /* JADX INFO: renamed from: tN */
    public void mo57827tN(final String str) {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.11
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    /* JADX INFO: renamed from: vc */
    public void mo57834vc() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.28
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    /* JADX INFO: renamed from: vc */
    public void mo57828vc(final String str) {
        try {
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.20
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    C6245lG c6245lG = C6245lG.this;
                    c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6224vc
    /* JADX INFO: renamed from: wN */
    public void mo57835wN() {
        com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.27
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                C6245lG c6245lG = C6245lG.this;
                c6245lG.YFl(c6245lG.f65043vc, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.AlY.YFl
    /* JADX INFO: renamed from: wN */
    public void mo57829wN(final String str) {
        try {
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.lG.19
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C6245lG.this.YFl(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    C6245lG c6245lG = C6245lG.this;
                    c6245lG.YFl(c6245lG.f65043vc, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
