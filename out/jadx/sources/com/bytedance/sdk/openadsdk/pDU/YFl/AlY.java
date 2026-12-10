package com.bytedance.sdk.openadsdk.pDU.YFl;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class AlY<T extends AlY> implements InterfaceC6895tN {
    private String DSW;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private String f67213Sg;
    private String YFl;
    private String YoT;

    /* JADX INFO: renamed from: eT */
    private String f67214eT;

    /* JADX INFO: renamed from: nc */
    private String f67215nc;

    /* JADX INFO: renamed from: tN */
    private String f67216tN;
    private final String AlY = BuildConfig.VERSION_NAME;

    /* JADX INFO: renamed from: wN */
    private long f67218wN = System.currentTimeMillis() / 1000;

    /* JADX INFO: renamed from: vc */
    private int f67217vc = 0;
    private int qsH = 0;

    @JProtect
    /* JADX INFO: renamed from: EH */
    private JSONObject m59838EH() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C12918ad.f95495y, 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", Sco.m60132wN());
            jSONObject.put(C12918ad.f95425U, Sco.m60122tN());
            jSONObject.put(C12918ad.f95392D0, com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: Sg */
    public static AlY<AlY> m59839Sg() {
        return new AlY<>();
    }

    private T rkt() {
        return this;
    }

    public T AlY(String str) {
        this.f67216tN = str;
        return (T) rkt();
    }

    public String AlY() {
        return this.f67214eT;
    }

    public T DSW(String str) {
        this.f67215nc = str;
        return (T) rkt();
    }

    public String DSW() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    /* JADX INFO: renamed from: GA */
    public String m59840GA() {
        return this.f67215nc;
    }

    public int NjR() {
        return this.f67217vc;
    }

    /* JADX INFO: renamed from: Sg */
    public T m59841Sg(int i3) {
        this.qsH = i3;
        return (T) rkt();
    }

    /* JADX INFO: renamed from: Sg */
    public T m59842Sg(String str) {
        this.f67214eT = str;
        return (T) rkt();
    }

    public T YFl(int i3) {
        this.f67217vc = i3;
        return (T) rkt();
    }

    public T YFl(String str) {
        this.YFl = str;
        return (T) rkt();
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN
    @JProtect
    public JSONObject YFl() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", DSW());
            jSONObject2.put("app_version", Sco.DSW());
            jSONObject2.put("timestamp", qsH());
            jSONObject2.put("conn_type", C6122EH.m57469Sg(C6707lG.YFl()));
            jSONObject2.put("appid", TextUtils.isEmpty(NjR.m58904Sg().AlY()) ? "" : NjR.m58904Sg().AlY());
            jSONObject2.put("device_info", m59838EH());
            if (!TextUtils.isEmpty(m59846tN())) {
                jSONObject2.put("type", m59846tN());
            }
            jSONObject2.put("error_code", m59843eT());
            if (!TextUtils.isEmpty(YoT())) {
                jSONObject2.put("error_msg", YoT());
            }
            if (!TextUtils.isEmpty(m59850wN())) {
                jSONObject2.put("rit", m59850wN());
            }
            if (!TextUtils.isEmpty(m59848vc())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, m59848vc());
            }
            if (NjR() > 0) {
                jSONObject2.put("adtype", NjR());
            }
            if (!TextUtils.isEmpty(m59844nc())) {
                jSONObject2.put("req_id", m59844nc());
            }
            if (!TextUtils.isEmpty(m59840GA())) {
                jSONObject2.put("extra", m59840GA());
            }
            String strAlY = AlY();
            if (TextUtils.isEmpty(strAlY)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(strAlY);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(strAlY)) {
                jSONObject2.put("event_extra", strAlY);
            }
            if (!TextUtils.isEmpty(pDU())) {
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, pDU());
            }
        } catch (Throwable th) {
            YoT.YFl("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    public String YoT() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: eT */
    public int m59843eT() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: nc */
    public String m59844nc() {
        return this.DSW;
    }

    public String pDU() {
        return this.YoT;
    }

    public long qsH() {
        return this.f67218wN;
    }

    public T qsH(String str) {
        this.YoT = str;
        return (T) rkt();
    }

    /* JADX INFO: renamed from: tN */
    public T m59845tN(String str) {
        this.f67213Sg = str;
        return (T) rkt();
    }

    /* JADX INFO: renamed from: tN */
    public String m59846tN() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: vc */
    public T m59847vc(String str) {
        this.NjR = str;
        return (T) rkt();
    }

    /* JADX INFO: renamed from: vc */
    public String m59848vc() {
        return this.f67216tN;
    }

    /* JADX INFO: renamed from: wN */
    public T m59849wN(String str) {
        this.DSW = str;
        return (T) rkt();
    }

    /* JADX INFO: renamed from: wN */
    public String m59850wN() {
        return this.f67213Sg;
    }
}
