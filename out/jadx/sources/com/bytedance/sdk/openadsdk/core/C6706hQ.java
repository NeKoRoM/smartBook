package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT;
import com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6129eT;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6319tN;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6320vc;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.qsH.YFl.C6757Sg;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.p177eT.YFl.C6847Sg;
import com.bytedance.sdk.openadsdk.p177eT.YFl.C6850nc;
import com.bytedance.sdk.openadsdk.p177eT.YFl.C6851tN;
import com.bytedance.sdk.openadsdk.p177eT.YFl.C6852vc;
import com.bytedance.sdk.openadsdk.p177eT.YFl.C6853wN;
import com.bytedance.sdk.openadsdk.p182nc.InterfaceC6887Sg;
import com.bytedance.sdk.openadsdk.p182nc.InterfaceC6888tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6983qO;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13467f5;
import com.json.C14107tj;
import com.json.C14170v8;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.hQ */
/* JADX INFO: loaded from: classes2.dex */
public class C6706hQ implements InterfaceC6102Sg, HandlerC6128bZ.YFl, InterfaceC6887Sg {
    private static final Map<String, Boolean> qsH;
    private WeakReference<com.bytedance.sdk.component.NjR.AlY> AlY;
    private InterfaceC6320vc BPI;

    /* JADX INFO: renamed from: Bh */
    private YFl f66560Bh;
    private com.bytedance.sdk.openadsdk.YoT.NjR Cfr;
    private InterfaceC6844vc DSW;

    /* JADX INFO: renamed from: EH */
    private int f66561EH;

    /* JADX INFO: renamed from: GA */
    private int f66562GA;

    /* JADX INFO: renamed from: GS */
    private InterfaceC6225wN f66563GS;

    /* JADX INFO: renamed from: Ga */
    private com.bytedance.sdk.openadsdk.core.p165Sg.AlY f66564Ga;

    /* JADX INFO: renamed from: Ne */
    private com.bytedance.sdk.openadsdk.p182nc.AlY f66565Ne;
    private InterfaceC6888tN NjR;

    /* JADX INFO: renamed from: Sg */
    boolean f66566Sg;
    private com.bytedance.sdk.openadsdk.YoT.AlY UZM;
    private com.bytedance.sdk.openadsdk.YoT.YFl VOe;
    private JSONObject Wwa;
    protected Map<String, Object> YFl;

    /* JADX INFO: renamed from: YI */
    private JSONObject f66568YI;
    private String YoT;

    /* JADX INFO: renamed from: ZU */
    private com.bytedance.sdk.openadsdk.core.widget.YFl.YFl f66569ZU;
    private com.bytedance.sdk.openadsdk.core.qsH.pDU aIu;

    /* JADX INFO: renamed from: bZ */
    private InterfaceC6321wN f66570bZ;
    private tN dGX;
    private InterfaceC6318Sg dXO;

    /* JADX INFO: renamed from: eT */
    private WeakReference<View> f66571eT;
    private Context fIu;

    /* JADX INFO: renamed from: iY */
    private InterfaceC6596Sg f66573iY;

    /* JADX INFO: renamed from: ko */
    private boolean f66574ko;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.sdk.openadsdk.core.model.Wwa f66575lG;

    /* JADX INFO: renamed from: lu */
    private C5968lG f66576lu;

    /* JADX INFO: renamed from: mB */
    private String f66577mB;

    /* JADX INFO: renamed from: mn */
    private HashMap<String, C6737nc> f66578mn;

    /* JADX INFO: renamed from: nc */
    private String f66579nc;
    private String pDU;

    /* JADX INFO: renamed from: pq */
    private List<com.bytedance.sdk.openadsdk.core.model.Wwa> f66580pq;

    /* JADX INFO: renamed from: qO */
    private InterfaceC5984eT f66581qO;

    /* JADX INFO: renamed from: vc */
    private String f66583vc;
    private JSONObject wXo;

    /* JADX INFO: renamed from: zG */
    private boolean f66586zG;
    private boolean rkt = true;

    /* JADX INFO: renamed from: hQ */
    private boolean f66572hQ = true;

    /* JADX INFO: renamed from: zB */
    private boolean f66585zB = false;
    private boolean Sco = false;

    /* JADX INFO: renamed from: tN */
    boolean f66582tN = false;

    /* JADX INFO: renamed from: UI */
    private boolean f66567UI = false;

    /* JADX INFO: renamed from: wN */
    private final HandlerC6128bZ f66584wN = new HandlerC6128bZ(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.hQ$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    public static class Sg {
        public JSONObject AlY;

        /* JADX INFO: renamed from: Sg */
        public String f66596Sg;
        public String YFl;

        /* JADX INFO: renamed from: tN */
        public String f66597tN;

        /* JADX INFO: renamed from: wN */
        public int f66598wN;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.hQ$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    public interface YFl {
        void YFl();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.hQ$tN */
    /* JADX INFO: loaded from: classes7.dex */
    private static class tN implements Runnable {

        /* JADX INFO: renamed from: Sg */
        private final JSONObject f66599Sg;
        private final com.bytedance.sdk.openadsdk.core.qsH.pDU YFl;

        public tN(com.bytedance.sdk.openadsdk.core.qsH.pDU pdu, JSONObject jSONObject) {
            this.YFl = pdu;
            this.f66599Sg = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6706hQ.m59155Sg(this.YFl, this.f66599Sg);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        qsH = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public C6706hQ(Context context) {
        this.fIu = context;
    }

    private void DSW(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                Sg sg = new Sg();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        sg.YFl = jSONObjectOptJSONObject.optString("__msg_type", null);
                        sg.f66596Sg = jSONObjectOptJSONObject.optString("__callback_id", null);
                        sg.f66597tN = jSONObjectOptJSONObject.optString("func");
                        sg.AlY = jSONObjectOptJSONObject.optJSONObject("params");
                        sg.f66598wN = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(sg.YFl) && !TextUtils.isEmpty(sg.f66597tN)) {
                    Message messageObtainMessage = this.f66584wN.obtainMessage(11);
                    messageObtainMessage.obj = sg;
                    this.f66584wN.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: EH */
    private static List<String> m59146EH() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    /* JADX INFO: renamed from: EH */
    private boolean m59147EH(@NonNull JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* JADX INFO: renamed from: GA */
    private WebView m59148GA() {
        com.bytedance.sdk.component.NjR.AlY alY;
        WeakReference<com.bytedance.sdk.component.NjR.AlY> weakReference = this.AlY;
        if (weakReference == null || (alY = weakReference.get()) == null) {
            return null;
        }
        return alY.getWebView();
    }

    /* JADX INFO: renamed from: GA */
    private boolean m59149GA(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.qsH.pDU pdu = this.aIu;
        if (pdu != null && jSONObject != null) {
            double dMo58534tN = pdu.mo58534tN();
            int iAlY = this.aIu.AlY();
            try {
                jSONObject.put("currentTime", dMo58534tN / 1000.0d);
                jSONObject.put("state", iAlY);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ne */
    private boolean m59150Ne() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
        if (wwa == null || wwa.mo59318kA() == null || C6711Ne.m59213Sg(this.f66575lG) || this.f66585zB || this.f66575lG.mo59318kA().optInt("parent_type") != 2) {
            return false;
        }
        int iMo59283Uv = this.f66575lG.mo59283Uv();
        if (iMo59283Uv != 8 && iMo59283Uv != 7) {
            return false;
        }
        this.f66585zB = true;
        return true;
    }

    private void NjR(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewM59148GA = m59148GA();
                    if (webViewM59148GA != null) {
                        C6129eT.YFl(webViewM59148GA, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (iIndexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String strSubstring = str.substring(30, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                    return;
                }
                DSW(strSubstring2);
            } catch (Exception unused) {
            }
        }
    }

    private void NjR(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(C6711Ne.m59215eT(this.f66575lG))) {
            return;
        }
        jSONObject.put("playable_style", C6711Ne.m59215eT(this.f66575lG));
    }

    /* JADX INFO: renamed from: Sg */
    public static JSONArray m59152Sg(List<com.bytedance.sdk.openadsdk.core.model.Wwa> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            jSONArray.put(list.get(i3).mo59336ni());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: Sg */
    public static JSONObject m59154Sg(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        int iMo59319kU;
        JSONObject jSONObject = new JSONObject();
        if (C6707lG.AlY() == null) {
            return jSONObject;
        }
        int i3 = 0;
        if (wwa != null) {
            try {
                iMo59319kU = wwa.mo59319kU();
            } catch (Exception unused) {
            }
        } else {
            iMo59319kU = 0;
        }
        int iMo59283Uv = wwa != null ? wwa.mo59283Uv() : 0;
        int iMo59668nc = C6707lG.AlY().mo59668nc(String.valueOf(iMo59319kU));
        int iMo59674qO = C6707lG.AlY().mo59674qO(String.valueOf(iMo59319kU));
        boolean zMo59681vc = C6707lG.AlY().mo59681vc(String.valueOf(iMo59319kU));
        boolean z2 = C6707lG.AlY().mo59626GA(String.valueOf(iMo59319kU)) == 1;
        jSONObject.put("voice_control", (iMo59283Uv == 7 || iMo59283Uv == 8) ? C6707lG.AlY().mo59663lG(String.valueOf(iMo59319kU)) : C6707lG.AlY().mo59678tN(String.valueOf(iMo59319kU)));
        jSONObject.put("rv_skip_time", iMo59668nc);
        jSONObject.put("fv_skip_show", zMo59681vc);
        jSONObject.put("iv_skip_time", iMo59674qO);
        jSONObject.put("show_dislike", wwa != null && wwa.Gnp());
        jSONObject.put("video_adaptation", wwa != null ? wwa.dXO() : 0);
        jSONObject.put("skip_change_to_close", z2);
        if (wwa.blt() && com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().IXB()) {
            i3 = 1;
        }
        jSONObject.put("bar_render_platform", i3);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m59155Sg(com.bytedance.sdk.openadsdk.core.qsH.pDU pdu, JSONObject jSONObject) {
        if (pdu == null || jSONObject == null) {
            return;
        }
        try {
            pdu.YFl(jSONObject.optBoolean(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59156Sg(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m59164qO(jSONObject2);
        } catch (Exception unused) {
        }
    }

    @JProtect
    /* JADX INFO: renamed from: Sg */
    public static void m59157Sg(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = m59146EH().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.YFl.YFl());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.YFl.m58254wN());
        jSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, com.bytedance.sdk.openadsdk.common.YFl.m58251Sg());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.YFl.m58252tN());
        jSONObject.put(C14170v8.i.f104237W, com.bytedance.sdk.openadsdk.common.YFl.AlY());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.YFl.m58253vc());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.YFl.YFl(C6707lG.YFl()));
        if (DeviceUtils.m60057Sg(C6707lG.YFl())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", C14170v8.f103965d);
        }
        jSONObject.put(CommonUrlParts.DEVICE_TYPE, Build.VERSION.RELEASE);
    }

    private void VOe() {
        if (this.NjR == null) {
            this.NjR = com.bytedance.sdk.openadsdk.p182nc.YFl.YFl(this, this.f66575lG);
        }
    }

    private void Wwa() {
        com.bytedance.sdk.openadsdk.YoT.NjR njR = this.Cfr;
        if (njR == null) {
            return;
        }
        njR.mo58042Sg();
    }

    private boolean Wwa(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", m59152Sg(this.f66580pq));
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String YFl(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f66575lG)) {
            return C13467f5.f100134u.equals(str2) ? Sco.YFl(this.f66562GA) : "aggregate_page";
        }
        if (this.dXO != null) {
            return Sco.YFl(this.f66562GA);
        }
        return this.f66581qO == null ? Sco.m60107Sg(this.f66562GA) : str;
    }

    private void YFl(final Sg sg, final JSONObject jSONObject) {
        if (sg == null) {
            return;
        }
        try {
            YFl(sg.AlY, new InterfaceC6319tN() { // from class: com.bytedance.sdk.openadsdk.core.hQ.6
                @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6319tN
                public void YFl(boolean z2, List<com.bytedance.sdk.openadsdk.core.model.Wwa> list) {
                    if (!z2) {
                        C6706hQ.this.m59156Sg(sg.f66596Sg, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", C6706hQ.m59152Sg(list));
                        C6706hQ.this.m59156Sg(sg.f66596Sg, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, boolean z2) {
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(C6707lG.YFl(), wwa, str, this.f66562GA);
        yFl.YFl(com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(C6707lG.YFl(), wwa, str));
        if (!z2) {
            yFl.YFl(false);
        }
        yFl.onClick(null);
    }

    private void YFl(String str, boolean z2) {
        if (this.f66563GS == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z2) {
            this.f66563GS.YFl(str);
        } else {
            this.f66563GS.mo57831Sg(str);
        }
    }

    public static void YFl(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) throws Exception {
        String strMo59374zz = wwa.mo59374zz();
        if (!TextUtils.isEmpty(strMo59374zz)) {
            jSONObject.put(BidResponsedEx.KEY_CID, strMo59374zz);
        }
        String strUGS = wwa.uGS();
        if (!TextUtils.isEmpty(strUGS)) {
            jSONObject.put("log_extra", strUGS);
        }
        String strMo59299cC = wwa.mo59299cC();
        if (!TextUtils.isEmpty(strMo59299cC)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, strMo59299cC);
        }
        jSONObject.put("dc", TextUtils.isEmpty(C6707lG.AlY().mo59666mB()) ? C6707lG.AlY().mo59666mB() : "SG");
        jSONObject.put("language", YoT.YFl());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59688zz());
    }

    private void YFl(JSONObject jSONObject, boolean z2, String str) {
        InterfaceC6844vc interfaceC6844vc;
        if (z2) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString) || new JSONObject(strOptString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (interfaceC6844vc = this.DSW) == null) {
                    return;
                }
                interfaceC6844vc.YFl();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    @JProtect
    private boolean YFl(String str, int i3, com.bytedance.sdk.openadsdk.core.model.pDU pdu) {
        HashMap<String, C6737nc> map;
        if (TextUtils.isEmpty(str) || (map = this.f66578mn) == null || map.get(str) == null) {
            return false;
        }
        throw null;
    }

    private boolean YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        int iOptInt;
        String strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("landingStyle");
            strOptString = jSONObject.optString("url");
            strOptString2 = jSONObject.optString("fallback_url");
        } else {
            strOptString = null;
            iOptInt = -1;
            strOptString2 = null;
        }
        boolean z2 = false;
        if (iOptInt == 1) {
            if (!C6122EH.YFl(strOptString)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "handleUrl, EX1->: ", e3);
                }
            }
            return z2;
        }
        if (iOptInt == 2) {
            try {
                if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                    jSONObject2.put("empty_url", 1);
                } else if (!C6122EH.YFl(strOptString2)) {
                    jSONObject2.put("invalid_url", 1);
                }
            } catch (JSONException e4) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "handleUrl, EX2->: ", e4);
            }
        }
        return z2;
        z2 = true;
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YoT(JSONObject jSONObject) {
        if (this.aIu == null || jSONObject == null) {
            return;
        }
        try {
            this.aIu.YFl(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject aIu(JSONObject jSONObject) {
        if (this.YFl != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.YFl.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.toString());
            }
        }
        return jSONObject;
    }

    private void aIu() {
        if (this.fIu == null || TextUtils.isEmpty(C6707lG.AlY().Sco())) {
            return;
        }
        TTWebsiteActivity.YFl(this.fIu, this.f66575lG, this.f66577mB);
    }

    /* JADX INFO: renamed from: eT */
    private void m59159eT(JSONObject jSONObject) {
        InterfaceC6318Sg interfaceC6318Sg = this.dXO;
        if (interfaceC6318Sg == null || jSONObject == null) {
            return;
        }
        interfaceC6318Sg.YFl(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, ""));
    }

    /* JADX INFO: renamed from: lG */
    private void m59160lG() {
        com.bytedance.sdk.openadsdk.YoT.NjR njR = this.Cfr;
        if (njR == null) {
            return;
        }
        njR.YFl();
    }

    /* JADX INFO: renamed from: lG */
    private void m59161lG(JSONObject jSONObject) {
        if (jSONObject == null || this.f66565Ne == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                this.f66565Ne.YFl(false, null);
            } else {
                this.f66565Ne.YFl(true, jSONArrayOptJSONArray);
            }
        } catch (Exception unused) {
            this.f66565Ne.YFl(false, null);
        }
    }

    /* JADX INFO: renamed from: nc */
    private void m59162nc(JSONObject jSONObject) {
        InterfaceC6225wN interfaceC6225wN;
        if (jSONObject == null || (interfaceC6225wN = this.f66563GS) == null) {
            return;
        }
        interfaceC6225wN.mo57833Sg(jSONObject);
    }

    @JProtect
    private JSONObject pDU() {
        try {
            View view = this.f66571eT.get();
            com.bytedance.sdk.component.NjR.AlY alY = this.AlY.get();
            if (view == null || alY == null) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "setCloseButtonInfo error closeButton is null");
                return null;
            }
            int[] iArrM60086Sg = C6957GS.m60086Sg(view);
            int[] iArrM60086Sg2 = C6957GS.m60086Sg((View) alY);
            if (iArrM60086Sg != null && iArrM60086Sg2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", C6957GS.AlY(C6707lG.YFl(), iArrM60086Sg[0] - iArrM60086Sg2[0]));
                jSONObject.put("y", C6957GS.AlY(C6707lG.YFl(), iArrM60086Sg[1] - iArrM60086Sg2[1]));
                jSONObject.put("w", C6957GS.AlY(C6707lG.YFl(), view.getWidth()));
                jSONObject.put("h", C6957GS.AlY(C6707lG.YFl(), view.getHeight()));
                jSONObject.put("isExist", true);
                return jSONObject;
            }
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
            return null;
        } catch (Throwable unused) {
        }
    }

    @JProtect
    private void pDU(JSONObject jSONObject) {
        int i3;
        double dOptDouble;
        double dOptDouble2;
        InterfaceC6320vc interfaceC6320vc;
        C6706hQ c6706hQ = this;
        if (c6706hQ.f66581qO == null || jSONObject == null) {
            return;
        }
        InterfaceC6225wN interfaceC6225wN = c6706hQ.f66563GS;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.rkt();
        }
        com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu = new com.bytedance.sdk.component.adexpress.p116Sg.pDU();
        pdu.YFl(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            if (jSONObjectOptJSONObject != null) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                    double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                    double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                    double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                    if (c6706hQ.m59147EH(jSONObjectOptJSONObject2)) {
                        pdu.YFl((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                        pdu.m56997Sg((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                        pdu.m57003tN((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                        pdu.AlY((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                    }
                    pdu.m57002tN(dOptDouble3);
                    pdu.AlY(dOptDouble4);
                    pdu.m57008wN(dOptDouble5);
                    pdu.m57006vc(dOptDouble6);
                } catch (Exception unused) {
                    i3 = 101;
                    c6706hQ = this;
                }
            } else {
                dOptDouble2 = dOptDouble2;
            }
            try {
                String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, qsH.YFl(101));
                int iOptInt = jSONObject.optInt("code", 101);
                pdu.YFl(zOptBoolean);
                pdu.YFl(dOptDouble);
                pdu.m56996Sg(dOptDouble2);
                pdu.YFl(strOptString);
                pdu.m56998Sg(iOptInt);
                c6706hQ = this;
                c6706hQ.f66581qO.YFl(pdu);
                if (jSONObjectOptJSONObject2 == null || (interfaceC6320vc = c6706hQ.BPI) == null) {
                    return;
                }
                interfaceC6320vc.YFl(pdu);
                return;
            } catch (Exception unused2) {
                c6706hQ = this;
            }
        } catch (Exception unused3) {
        }
        i3 = 101;
        pdu.m56998Sg(i3);
        pdu.YFl(qsH.YFl(i3));
        c6706hQ.f66581qO.YFl(pdu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qO */
    public void m59163qO() {
        com.bytedance.sdk.openadsdk.core.qsH.pDU pdu = this.aIu;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    /* JADX INFO: renamed from: qO */
    private void m59164qO(JSONObject jSONObject) {
        WebView webViewM59148GA;
        if (jSONObject == null || (webViewM59148GA = m59148GA()) == null) {
            return;
        }
        C6129eT.YFl(webViewM59148GA, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    private void qsH(JSONObject jSONObject) throws Exception {
        if (this.f66586zG) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
            if ((wwa instanceof C6719qO) && ((C6719qO) wwa).m59469Wm()) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("adInfos", jSONArray);
                for (com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 : ((C6719qO) this.f66575lG).OIY()) {
                    JSONObject jSONObject2 = new JSONObject();
                    YFl(jSONObject2, wwa2);
                    jSONArray.put(jSONObject2);
                }
                return;
            }
        }
        YFl(jSONObject, this.f66575lG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean qsH(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return NjR();
        }
        return true;
    }

    private Context rkt() {
        WeakReference<com.bytedance.sdk.component.NjR.AlY> weakReference = this.AlY;
        Activity activityYFl = (weakReference == null || weakReference.get() == null) ? null : C6125Sg.YFl(this.AlY.get());
        return activityYFl == null ? this.fIu : activityYFl;
    }

    private void rkt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.rkt.YFl(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    private JSONObject m59167tN(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put(BidResponsedEx.KEY_CID, wwa.kYz());
        jSONObject2.put("req_id", wwa.ivp());
        jSONObject2.put("ad_id", wwa.mo59374zz());
        jSONObject2.put("log_extra", wwa.uGS());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59688zz());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", wwa.mo59294bT());
        return jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    private void m59168tN(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m59164qO(jSONObject2);
        } catch (Exception unused) {
        }
    }

    @JProtect
    private JSONObject wXo() {
        return m59154Sg(this.f66575lG);
    }

    public C6706hQ AlY(String str) {
        this.YoT = str;
        return this;
    }

    public void AlY(JSONObject jSONObject) {
        double d3;
        double d4;
        double dOptDouble;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.aIu.YFl("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String strOptString = jSONObject.optString(InterfaceC14040f.b.AD_ID);
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("clickInfo");
            double d11 = 0.0d;
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject2.optDouble("down_y", 0.0d);
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("up_x", 0.0d);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("up_y", 0.0d);
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("down_time", 0.0d);
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("up_time", 0.0d);
                double dOptDouble7 = jSONObjectOptJSONObject2.optDouble("button_x", 0.0d);
                double dOptDouble8 = jSONObjectOptJSONObject2.optDouble("button_y", 0.0d);
                double dOptDouble9 = jSONObjectOptJSONObject2.optDouble("button_width", 0.0d);
                double dOptDouble10 = jSONObjectOptJSONObject2.optDouble("button_height", 0.0d);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rectInfo");
                d10 = dOptDouble10;
                d11 = dOptDouble2;
                d4 = dOptDouble3;
                d5 = dOptDouble5;
                d6 = dOptDouble6;
                d7 = dOptDouble7;
                d8 = dOptDouble8;
                d9 = dOptDouble9;
                d3 = dOptDouble4;
            } else {
                d3 = 0.0d;
                d4 = 0.0d;
                dOptDouble = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                d7 = 0.0d;
                d8 = 0.0d;
                d9 = 0.0d;
                d10 = 0.0d;
                jSONObjectOptJSONObject = null;
            }
            com.bytedance.sdk.openadsdk.core.model.pDU pduYFl = new com.bytedance.sdk.openadsdk.core.model.pDU.YFl().AlY((float) d11).m59464tN((float) dOptDouble).m59459Sg((float) d4).YFl((float) d3).m59461Sg((long) d5).YFl((long) d6).m59465tN((int) d7).AlY((int) d8).m59467wN((int) d9).m59466vc((int) d10).YFl(strOptString2).YFl((SparseArray<AbstractViewOnClickListenerC6640tN.YFl>) null).YFl(true).m59460Sg(iOptInt).YFl(jSONObjectOptJSONObject).YFl(jSONObject.optInt("clickAreaCategory", -1)).m59462Sg(jSONObjectOptJSONObject2).YFl();
            InterfaceC5984eT interfaceC5984eT = this.f66581qO;
            if (interfaceC5984eT != null) {
                interfaceC5984eT.YFl(null, iOptInt, pduYFl);
            }
            YFl(strOptString, iOptInt, pduYFl);
        } catch (Exception unused) {
            InterfaceC5984eT interfaceC5984eT2 = this.f66581qO;
            if (interfaceC5984eT2 != null) {
                interfaceC5984eT2.YFl(null, -1, null);
            }
        }
    }

    public void AlY(boolean z2) {
        this.f66586zG = z2;
    }

    public boolean AlY() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
        return wwa != null && wwa.VOe();
    }

    public void DSW() {
        com.bytedance.sdk.openadsdk.core.qsH.pDU pdu = this.aIu;
        if (pdu != null) {
            pdu.mo58301Sg();
        }
    }

    public void DSW(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.YFl yFlM59471rQ;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
        if (!(wwa instanceof C6719qO) || (yFlM59471rQ = ((C6719qO) wwa).m59471rQ()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> listM59407tN = yFlM59471rQ.m59407tN();
        if (iOptInt < 0 || iOptInt >= listM59407tN.size()) {
            return;
        }
        YFl(listM59407tN.get(iOptInt), this.f66577mB, false);
        InterfaceC6596Sg interfaceC6596Sg = this.f66573iY;
        if (interfaceC6596Sg != null) {
            interfaceC6596Sg.AlY();
        }
    }

    boolean NjR() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
        return wwa != null && wwa.mo59291ZU() == 1;
    }

    /* JADX INFO: renamed from: Sg */
    public C6706hQ m59170Sg(int i3) {
        this.f66562GA = i3;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public C6706hQ m59171Sg(com.bytedance.sdk.component.NjR.AlY alY) {
        this.AlY = new WeakReference<>(alY);
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public C6706hQ m59172Sg(String str) {
        this.f66583vc = str;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public C6706hQ m59173Sg(boolean z2) {
        this.Sco = z2;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59174Sg() {
        C5968lG c5968lG = this.f66576lu;
        if (c5968lG == null) {
            return;
        }
        c5968lG.YFl();
        this.f66576lu = null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59175Sg(@NonNull final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    NjR(uri.toString());
                    return;
                }
                return;
            }
            C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.hQ.9
                @Override // java.lang.Runnable
                public void run() {
                    long j3;
                    String strYFl;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter("tag");
                    C6706hQ.this.f66577mB = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (C6706hQ.this.qsH(queryParameter3)) {
                        long j4 = 0;
                        try {
                            j3 = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception unused) {
                            j3 = 0;
                        }
                        try {
                            j4 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j5 = j4;
                        String queryParameter4 = uri.getQueryParameter("extra");
                        JSONObject jSONObjectAIu = null;
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            try {
                                JSONObject jSONObject = new JSONObject(queryParameter4);
                                try {
                                    jSONObject.putOpt("ua_policy", Integer.valueOf(C6706hQ.this.f66561EH));
                                } catch (Exception unused3) {
                                }
                                jSONObjectAIu = jSONObject;
                            } catch (Exception unused4) {
                            }
                        }
                        if ("click".equals(queryParameter3)) {
                            jSONObjectAIu = C6706hQ.this.aIu(jSONObjectAIu);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                for (String str : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(str)) {
                                            jSONObject2.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject2.put(str, uri.getQueryParameter(str));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                strYFl = C6706hQ.this.f66583vc;
                                jSONObjectAIu = jSONObject2;
                            } catch (Exception unused6) {
                                return;
                            }
                        } else {
                            strYFl = C6706hQ.this.YFl(queryParameter2, queryParameter3);
                        }
                        C6247tN.YFl(C6706hQ.this.f66575lG, queryParameter, strYFl, queryParameter3, j3, j5, jSONObjectAIu, com.bytedance.sdk.openadsdk.core.model.rkt.AlY(C6706hQ.this.f66575lG));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public C5968lG YFl() {
        return this.f66576lu;
    }

    public C6706hQ YFl(int i3) {
        this.f66561EH = i3;
        return this;
    }

    public C6706hQ YFl(View view) {
        this.f66571eT = new WeakReference<>(view);
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        WebView webView = alY.getWebView();
        if (webView == null) {
            return this;
        }
        try {
            C5968lG c5968lGM56879Sg = C5968lG.YFl(webView).YFl(new com.bytedance.sdk.openadsdk.p177eT.YFl()).YFl("ToutiaoJSBridge").YFl(new com.bytedance.sdk.component.YFl.YoT() { // from class: com.bytedance.sdk.openadsdk.core.hQ.1
                @Override // com.bytedance.sdk.component.YFl.YoT
                @NonNull
                public <T> T YFl(@NonNull String str, @NonNull Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.YFl.YoT
                @NonNull
                public <T> String YFl(@NonNull T t2) {
                    return null;
                }
            }).YFl(NjR.m58904Sg().m58916lG()).m56880Sg(true).YFl().m56879Sg();
            this.f66576lu = c5968lGM56879Sg;
            C6852vc.YFl(c5968lGM56879Sg, this);
            com.bytedance.sdk.openadsdk.p177eT.YFl.YFl.YFl(this.f66576lu, this);
            C6847Sg.YFl(this.f66576lu, this);
            C6851tN.YFl(this.f66576lu, this);
            C6853wN.YFl(this.f66576lu, this);
            com.bytedance.sdk.openadsdk.p177eT.YFl.qsH.YFl(this.f66576lu, this);
            C6850nc.YFl(this.f66576lu, this);
            com.bytedance.sdk.openadsdk.p177eT.YFl.NjR.YFl(this.f66576lu, alY);
            com.bytedance.sdk.openadsdk.p177eT.YFl.DSW.YFl(this.f66576lu, this);
            com.bytedance.sdk.openadsdk.p177eT.YFl.AlY.YFl(this.f66576lu, this.wXo);
        } catch (Exception unused) {
        }
        return this;
    }

    public C6706hQ YFl(InterfaceC5984eT interfaceC5984eT) {
        this.f66581qO = interfaceC5984eT;
        return this;
    }

    public C6706hQ YFl(InterfaceC6225wN interfaceC6225wN) {
        this.f66563GS = interfaceC6225wN;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.YoT.AlY alY) {
        this.UZM = alY;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.YoT.NjR njR) {
        this.Cfr = njR;
        return this;
    }

    public C6706hQ YFl(InterfaceC6318Sg interfaceC6318Sg) {
        this.dXO = interfaceC6318Sg;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.YoT.YFl yFl) {
        this.VOe = yFl;
        return this;
    }

    public C6706hQ YFl(InterfaceC6320vc interfaceC6320vc) {
        this.BPI = interfaceC6320vc;
        return this;
    }

    public C6706hQ YFl(InterfaceC6321wN interfaceC6321wN) {
        this.f66570bZ = interfaceC6321wN;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.core.p165Sg.AlY alY) {
        this.f66564Ga = alY;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        this.f66575lG = wwa;
        if (wwa != null) {
            this.Wwa = wwa.mo59318kA();
        }
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.core.qsH.pDU pdu) {
        this.aIu = pdu;
        return this;
    }

    public C6706hQ YFl(com.bytedance.sdk.openadsdk.core.widget.YFl.YFl yFl) {
        this.f66569ZU = yFl;
        return this;
    }

    public C6706hQ YFl(InterfaceC6844vc interfaceC6844vc) {
        this.DSW = interfaceC6844vc;
        return this;
    }

    public C6706hQ YFl(List<com.bytedance.sdk.openadsdk.core.model.Wwa> list) {
        this.f66580pq = list;
        return this;
    }

    public C6706hQ YFl(Map<String, Object> map) {
        this.YFl = map;
        return this;
    }

    public C6706hQ YFl(JSONObject jSONObject) {
        this.wXo = jSONObject;
        return this;
    }

    public C6706hQ YFl(boolean z2) {
        this.f66566Sg = z2;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x004e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0351 A[PHI: r3
      0x0351: PHI (r3v22 org.json.JSONObject) = (r3v15 org.json.JSONObject), (r3v23 org.json.JSONObject) binds: [B:226:0x039c, B:208:0x034f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @JProtect
    public JSONObject YFl(Sg sg, int i3) throws Exception {
        byte b3;
        JSONObject jSONObjectPDU;
        Context context;
        JSONObject jSONObject;
        if (!NotificationCompat.CATEGORY_CALL.equals(sg.YFl)) {
            return null;
        }
        if (NjR.m58904Sg().m58916lG()) {
            Log.d("TTAD.AndroidObject", "[JSB-REQ] version:" + i3 + " method:" + sg.f66597tN);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = sg.f66597tN;
        str.hashCode();
        switch (str.hashCode()) {
            case -2036781162:
                if (!str.equals("subscribe_app_ad")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1423303823:
                if (!str.equals("adInfo")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1330994877:
                if (!str.equals("pauseWebView")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1169135450:
                if (!str.equals("changeVideoState")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1023873614:
                if (!str.equals("openAdLandPageLinks")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -844321441:
                if (!str.equals("webview_time_track")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -800853518:
                if (!str.equals("clickEvent")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -794273169:
                if (!str.equals("appInfo")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -715147645:
                if (!str.equals("getScreenSize")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -511324706:
                if (!str.equals("openPrivacy")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -489318846:
                if (!str.equals("getMaterialMeta")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -278382602:
                if (!str.equals("send_temai_product_ids")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -173752734:
                if (!str.equals("getTeMaiAds")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 27837080:
                if (!str.equals("download_app_ad")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 94756344:
                if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 105049135:
                if (!str.equals("unsubscribe_app_ad")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 399543522:
                if (!str.equals("getCloseButtonInfo")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 402955465:
                if (!str.equals(C14170v8.h.f104190o)) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 425443791:
                if (!str.equals("getNativeSiteCustomData")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 442647767:
                if (!str.equals("sendReward")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 571273292:
                if (!str.equals("dynamicTrack")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 650209982:
                if (!str.equals("getTemplateInfo")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 672928467:
                if (!str.equals("cancel_download_app_ad")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 711635577:
                if (!str.equals("getCurrentVideoState")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 885131792:
                if (!str.equals("getVolume")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 1107374321:
                if (!str.equals("pauseWebViewTimers")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 1151744482:
                if (!str.equals("muteVideo")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 1237100796:
                if (!str.equals("renderDidFinish")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 1532142616:
                if (!str.equals("removeLoading")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 1634511418:
                if (!str.equals("endcard_load")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 1713585602:
                if (!str.equals("getNetworkData")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1731806400:
                if (!str.equals("playable_style")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 1979895452:
                if (!str.equals("sendLog")) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 2086000188:
                if (!str.equals("skipVideo")) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 2105008900:
                if (!str.equals("landscape_click")) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                VOe();
                C6247tN.m57907Sg(this.f66575lG, this.f66577mB, 0, (JSONObject) null);
                Context context2 = this.fIu;
                if (context2 == null) {
                    C6247tN.m57907Sg(this.f66575lG, this.f66577mB, -1, (JSONObject) null);
                } else {
                    this.NjR.YFl(context2, sg.AlY, this.YoT, this.f66562GA, this.rkt);
                }
                break;
            case 1:
                qsH(jSONObject2);
                break;
            case 2:
                m59160lG();
                break;
            case 3:
                YoT(sg.AlY);
                break;
            case 4:
                JSONObject jSONObject3 = sg.AlY;
                if (YFl(jSONObject3, jSONObject2)) {
                    m59181tN(jSONObject3);
                }
                break;
            case 5:
                m59162nc(sg.AlY);
                break;
            case 6:
                AlY(sg.AlY);
                break;
            case 7:
                m59157Sg(jSONObject2);
                break;
            case 8:
                com.bytedance.sdk.openadsdk.YoT.YFl yFl = this.VOe;
                if (yFl != null) {
                    int iMo58043Sg = yFl.mo58043Sg();
                    int iYFl = this.VOe.YFl();
                    jSONObject2.put("width", iMo58043Sg);
                    jSONObject2.put("height", iYFl);
                }
                break;
            case 9:
                aIu();
                break;
            case 10:
                Wwa(jSONObject2);
                break;
            case 11:
                m59161lG(sg.AlY);
                break;
            case 12:
                jSONObjectPDU = this.f66568YI;
                if (jSONObjectPDU != null) {
                    jSONObject2 = jSONObjectPDU;
                }
                break;
            case 13:
                this.f66567UI = true;
                C6247tN.m57907Sg(this.f66575lG, this.f66577mB, 1, (JSONObject) null);
                com.bytedance.sdk.openadsdk.core.p165Sg.AlY alY = this.f66564Ga;
                if (alY == null) {
                    InterfaceC6888tN interfaceC6888tN = this.NjR;
                    if (interfaceC6888tN == null || (context = this.fIu) == null) {
                        C6247tN.m57907Sg(this.f66575lG, this.f66577mB, -2, (JSONObject) null);
                    } else {
                        interfaceC6888tN.YFl(context, sg.AlY, this.f66577mB);
                        InterfaceC6596Sg interfaceC6596Sg = this.f66573iY;
                        if (interfaceC6596Sg != null) {
                            interfaceC6596Sg.AlY();
                        }
                    }
                } else {
                    alY.YFl(this.f66572hQ);
                }
                break;
            case 14:
                m59184vc();
                break;
            case 15:
                InterfaceC6888tN interfaceC6888tN2 = this.NjR;
                if (interfaceC6888tN2 != null) {
                    interfaceC6888tN2.YFl(sg.AlY);
                }
                break;
            case 16:
                jSONObjectPDU = pDU();
                if (jSONObjectPDU != null) {
                    jSONObject2 = jSONObjectPDU;
                }
                break;
            case 17:
                jSONObject2.put("viewStatus", this.Sco ? 1 : 0);
                break;
            case 18:
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
                if (wwa != null && !TextUtils.isEmpty(wwa.mo59369zB())) {
                    jSONObject2.put("data", this.f66575lG.mo59369zB());
                }
                break;
            case 19:
                this.f66582tN = true;
                InterfaceC6321wN interfaceC6321wN = this.f66570bZ;
                if (interfaceC6321wN != null) {
                    interfaceC6321wN.YFl();
                }
                break;
            case 20:
                rkt(sg.AlY);
                break;
            case 21:
                JSONObject jSONObject4 = this.wXo;
                if (jSONObject4 != null) {
                    jSONObject4.put("setting", wXo());
                    com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.f66575lG;
                    if (wwa2 != null) {
                        this.wXo.put("extension", wwa2.wqc());
                    }
                }
                jSONObject2 = this.wXo;
                break;
            case 23:
                m59149GA(jSONObject2);
                break;
            case 24:
                AudioManager audioManager = (AudioManager) C6707lG.YFl().getSystemService("audio");
                jSONObject2.put("endcard_mute", (audioManager != null ? audioManager.getStreamVolume(3) : -1) <= 0);
                break;
            case 25:
                Wwa();
                break;
            case 26:
                m59155Sg(this.aIu, sg.AlY);
                break;
            case 27:
                pDU(sg.AlY);
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                com.bytedance.sdk.openadsdk.YoT.AlY alY2 = this.UZM;
                if (alY2 != null) {
                    alY2.YFl();
                }
                break;
            case 29:
                m59159eT(sg.AlY);
                break;
            case 30:
                YFl(sg, jSONObject2);
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                NjR(jSONObject2);
                break;
            case 32:
                JSONObject jSONObject5 = sg.AlY;
                if (jSONObject5 != null && (jSONObject = jSONObject5.getJSONObject("extJson")) != null && jSONObject.has("category") && jSONObject.has("tag") && jSONObject.has("label")) {
                    String strOptString = jSONObject.optString("category");
                    String strOptString2 = jSONObject.optString("tag");
                    String strOptString3 = jSONObject.optString("label");
                    long jOptLong = jSONObject5.optLong("value");
                    long jOptLong2 = jSONObject5.optLong("extValue");
                    try {
                        jSONObject.putOpt("ua_policy", Integer.valueOf(this.f66561EH));
                        break;
                    } catch (Exception unused) {
                    }
                    if ("click".equals(strOptString3)) {
                        jSONObject = aIu(jSONObject);
                    }
                    String strYFl = YFl(strOptString2, strOptString3);
                    boolean zAlY = com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f66575lG);
                    YFl(jSONObject, zAlY, strOptString3);
                    C6247tN.YFl(this.f66575lG, strOptString, strYFl, strOptString3, jOptLong, jOptLong2, jSONObject, zAlY);
                }
                break;
            case 33:
                m59163qO();
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                Context context3 = this.fIu;
                if (context3 instanceof InterfaceC6596Sg) {
                    ((InterfaceC6596Sg) context3).AlY();
                }
                break;
        }
        if (i3 == 1 && !TextUtils.isEmpty(sg.f66596Sg)) {
            m59156Sg(sg.f66596Sg, jSONObject2);
            if (NjR.m58904Sg().m58916lG()) {
                Log.d("TTAD.AndroidObject", "[JSB-RSP] version:" + i3 + " data=" + jSONObject2);
            }
        }
        return jSONObject2;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof Sg) {
                try {
                    YFl((Sg) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void YFl(InterfaceC6596Sg interfaceC6596Sg) {
        this.f66573iY = interfaceC6596Sg;
    }

    public void YFl(YFl yFl) {
        this.f66560Bh = yFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    public void YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("time");
            String strOptString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.qsH.pDU pdu = this.aIu;
            if (pdu != null) {
                pdu.YFl(iOptInt, strOptString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p182nc.InterfaceC6887Sg
    public void YFl(String str, JSONObject jSONObject) {
        m59168tN(str, jSONObject);
    }

    @JProtect
    public void YFl(JSONObject jSONObject, final InterfaceC6319tN interfaceC6319tN) {
        if (interfaceC6319tN == null) {
            return;
        }
        try {
            final InterfaceC6319tN interfaceC6319tN2 = new InterfaceC6319tN() { // from class: com.bytedance.sdk.openadsdk.core.hQ.7
                @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6319tN
                public void YFl(final boolean z2, final List<com.bytedance.sdk.openadsdk.core.model.Wwa> list) {
                    C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hQ.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            interfaceC6319tN.YFl(z2, list);
                        }
                    });
                }
            };
            if (this.f66575lG != null && !TextUtils.isEmpty(this.YoT)) {
                int iMo59283Uv = this.f66575lG.mo59283Uv();
                AdSlot adSlotMo59342pq = this.f66575lG.mo59342pq();
                com.bytedance.sdk.openadsdk.core.model.aIu aiu = new com.bytedance.sdk.openadsdk.core.model.aIu();
                aiu.f66719vc = true;
                if (this.f66575lG.mo59327lu() != null || this.f66575lG.mo59280UI() != null) {
                    aiu.qsH = 2;
                }
                JSONObject jSONObject2 = this.Wwa;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                }
                aiu.DSW = jSONObject2;
                C6707lG.m59192tN().YFl(adSlotMo59342pq, aiu, iMo59283Uv, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.core.hQ.8
                    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
                    public void YFl(int i3, String str) {
                        interfaceC6319tN2.YFl(false, null);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
                    public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                        if (yFl.m59407tN() == null || yFl.m59407tN().isEmpty()) {
                            interfaceC6319tN2.YFl(false, null);
                            c6712Sg.YFl(-3);
                            C6712Sg.YFl(c6712Sg);
                        } else {
                            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl.m59407tN().get(0);
                            if (wwa != null) {
                                C6706hQ.this.Wwa = wwa.mo59318kA();
                            }
                            interfaceC6319tN2.YFl(true, yFl.m59407tN());
                        }
                    }
                });
                return;
            }
            interfaceC6319tN2.YFl(false, null);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "get ads error", e3);
        }
    }

    public boolean YFl(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (qsH.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void YoT() {
        YFl yFl = this.f66560Bh;
        if (yFl != null) {
            yFl.YFl();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            qsH(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            m59157Sg(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hQ.2
                @Override // java.lang.Runnable
                public void run() {
                    C6706hQ.this.YoT(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void chooseAdResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("video_choose");
            long jOptLong = jSONObject.optLong("video_choose_duration");
            InterfaceC6320vc interfaceC6320vc = this.BPI;
            if (interfaceC6320vc != null) {
                interfaceC6320vc.YFl(iOptInt, jOptLong);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hQ.3
                @Override // java.lang.Runnable
                public void run() {
                    C6706hQ.this.AlY(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            rkt(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m59176eT() {
        InterfaceC6888tN interfaceC6888tN = this.NjR;
        if (interfaceC6888tN != null) {
            interfaceC6888tN.YFl();
        }
        tN tNVar = this.dGX;
        if (tNVar != null) {
            C6979mn.m60176Sg(tNVar);
            this.dGX = null;
        }
        this.fIu = null;
        this.f66573iY = null;
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        m59149GA(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.wXo.toString();
        }
        try {
            JSONObject jSONObjectYFl = C6757Sg.YFl(this.wXo, new JSONObject(str));
            return jSONObjectYFl == null ? this.wXo.toString() : jSONObjectYFl.toString();
        } catch (Exception unused) {
            return this.wXo.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public String getTemplateInfo() {
        YFl("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.wXo;
            if (jSONObject != null) {
                jSONObject.put("setting", wXo());
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
                if (wwa != null) {
                    this.wXo.put("extension", wwa.wqc());
                }
            }
            YFl("getTemplateInfo", false);
            return this.wXo.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void initRenderFinish() {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hQ.5
            @Override // java.lang.Runnable
            public void run() {
                if (C6706hQ.this.f66569ZU != null) {
                    C6706hQ.this.f66569ZU.YFl();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            tN tNVar = this.dGX;
            if (tNVar != null) {
                C6979mn.m60176Sg(tNVar);
            }
            tN tNVar2 = new tN(this.aIu, jSONObject);
            this.dGX = tNVar2;
            C6979mn.YFl(tNVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AndroidObject", "");
        }
    }

    /* JADX INFO: renamed from: nc */
    public void m59177nc() {
        m59150Ne();
    }

    public boolean qsH() {
        return this.f66567UI;
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            pDU(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.InterfaceC6102Sg
    @JavascriptInterface
    public void skipVideo() {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hQ.4
            @Override // java.lang.Runnable
            public void run() {
                C6706hQ.this.m59163qO();
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public C6706hQ m59178tN(String str) {
        this.f66579nc = str;
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public com.bytedance.sdk.openadsdk.core.model.Wwa m59179tN() {
        return this.f66575lG;
    }

    /* JADX INFO: renamed from: tN */
    public void m59180tN(int i3) {
        com.bytedance.sdk.openadsdk.core.qsH.pDU pdu = this.aIu;
        if (pdu != null) {
            pdu.mo58533Sg(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m59181tN(JSONObject jSONObject) {
        Wwa.YFl(rkt(), this.fIu instanceof Activity, jSONObject, this.f66575lG, this.f66577mB, this.f66562GA, m59148GA(), this.DSW);
    }

    /* JADX INFO: renamed from: tN */
    public void m59182tN(boolean z2) {
        this.f66582tN = z2;
    }

    /* JADX INFO: renamed from: vc */
    public JSONObject m59183vc(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66575lG;
            if (wwa instanceof C6719qO) {
                List<com.bytedance.sdk.openadsdk.core.model.Wwa> listM59407tN = ((C6719qO) wwa).m59471rQ().m59407tN();
                for (int i3 = 0; i3 < listM59407tN.size(); i3++) {
                    jSONArray.put(m59167tN(listM59407tN.get(i3)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: vc */
    public void m59184vc() {
        InterfaceC6318Sg interfaceC6318Sg;
        if (this.f66574ko && (interfaceC6318Sg = this.dXO) != null) {
            interfaceC6318Sg.YFl();
            return;
        }
        Context context = this.fIu;
        if ((context instanceof Activity) && C6983qO.YFl((Activity) context)) {
            ((Activity) this.fIu).finish();
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m59185vc(String str) {
        this.f66577mB = str;
    }

    /* JADX INFO: renamed from: wN */
    public C6706hQ m59186wN(String str) {
        this.pDU = str;
        return this;
    }

    /* JADX INFO: renamed from: wN */
    public void m59187wN(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwaYFl = C6638Sg.YFl(jSONObject);
        if (wwaYFl != null) {
            boolean zAlY = com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f66575lG);
            YFl(wwaYFl, zAlY ? Sco.m60107Sg(this.f66562GA) : this.f66577mB, !zAlY);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m59188wN(boolean z2) {
        this.f66574ko = z2;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m59189wN() {
        return this.f66582tN;
    }
}
