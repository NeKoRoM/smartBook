package com.bytedance.sdk.openadsdk.AlY;

import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.InterfaceC6144Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AlY.p144Sg.C6230tN;
import com.bytedance.sdk.openadsdk.AlY.p144Sg.InterfaceC6229Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl implements InterfaceC6144Sg {
    private long AlY;
    private int DSW;

    /* JADX INFO: renamed from: EH */
    private String f64946EH;

    /* JADX INFO: renamed from: GA */
    private JSONObject f64947GA;

    /* JADX INFO: renamed from: Ne */
    private String f64948Ne;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    protected final JSONObject f64949Sg;
    private int VOe;
    private String Wwa;
    public final String YFl;
    private final AtomicBoolean YoT;
    private com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl aIu;

    /* JADX INFO: renamed from: bZ */
    private String f64950bZ;

    /* JADX INFO: renamed from: lG */
    private String f64951lG;
    private String pDU;

    /* JADX INFO: renamed from: qO */
    private String f64952qO;
    private int qsH;
    private String rkt;

    /* JADX INFO: renamed from: tN */
    private boolean f64953tN;

    /* JADX INFO: renamed from: vc */
    private final String f64954vc;

    /* JADX INFO: renamed from: wN */
    private long f64955wN;
    private String wXo;

    /* JADX INFO: renamed from: nc */
    private static final Set<String> f64945nc = new HashSet(Arrays.asList("insight_log"));

    /* JADX INFO: renamed from: eT */
    private static final Map<String, String> f64944eT = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.1
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", "error_code");
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl$YFl, reason: collision with other inner class name */
    public static final class C28291YFl {
        private String AlY;
        private String DSW;

        /* JADX INFO: renamed from: EH */
        private com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl f64956EH;

        /* JADX INFO: renamed from: GA */
        private String f64957GA;
        private String NjR;

        /* JADX INFO: renamed from: Sg */
        private String f64958Sg;
        private int Wwa;
        public int YFl;
        private final int YoT;
        private String aIu;

        /* JADX INFO: renamed from: eT */
        private String f64959eT;

        /* JADX INFO: renamed from: lG */
        private int f64960lG;

        /* JADX INFO: renamed from: nc */
        private JSONObject f64961nc;
        private InterfaceC6229Sg pDU;

        /* JADX INFO: renamed from: qO */
        private boolean f64962qO;
        private String qsH;
        private final long rkt;

        /* JADX INFO: renamed from: tN */
        private String f64963tN;

        /* JADX INFO: renamed from: vc */
        private String f64964vc;

        /* JADX INFO: renamed from: wN */
        private String f64965wN;

        public C28291YFl(long j3, Wwa wwa) {
            this.f64960lG = -1;
            this.Wwa = -1;
            this.YFl = -1;
            if (wwa != null) {
                this.f64962qO = C6711Ne.m59213Sg(wwa);
                this.f64960lG = wwa.mo59322lG();
                this.Wwa = wwa.rkt();
                this.YFl = wwa.ZLB();
            }
            this.rkt = j3;
            this.YoT = C6122EH.m57470tN(C6707lG.YFl());
        }

        public C28291YFl AlY(String str) {
            this.f64965wN = str;
            return this;
        }

        public C28291YFl DSW(String str) {
            this.DSW = str;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public C28291YFl m57856Sg(String str) {
            this.f64963tN = str;
            return this;
        }

        public C28291YFl YFl(String str) {
            this.f64957GA = str;
            return this;
        }

        public C28291YFl YFl(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.f64961nc = jSONObject;
            return this;
        }

        public void YFl(com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl yFl) {
            C6988Sg.YFl().YFl(this.AlY, this.aIu, this.DSW, this.f64963tN);
            this.f64956EH = yFl;
            final YFl yFl2 = new YFl(this);
            try {
                InterfaceC6229Sg interfaceC6229Sg = this.pDU;
                if (interfaceC6229Sg != null) {
                    interfaceC6229Sg.YFl(yFl2.f64949Sg, this.rkt);
                } else {
                    new C6230tN().YFl(yFl2.f64949Sg, this.rkt);
                }
            } catch (Throwable unused) {
            }
            if (C6863Sg.m59812tN()) {
                C6979mn.m60181tN(new com.bytedance.sdk.component.qsH.qsH("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(yFl2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(yFl2);
            }
        }

        public C28291YFl qsH(String str) {
            this.aIu = str;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public C28291YFl m57857tN(String str) {
            this.AlY = str;
            return this;
        }

        /* JADX INFO: renamed from: vc */
        public C28291YFl m57858vc(String str) {
            this.NjR = str;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public C28291YFl m57859wN(String str) {
            this.qsH = str;
            return this;
        }
    }

    YFl(C28291YFl c28291YFl) {
        this.f64954vc = "adiff";
        this.YoT = new AtomicBoolean(false);
        this.f64947GA = new JSONObject();
        if (TextUtils.isEmpty(c28291YFl.f64958Sg)) {
            this.YFl = C6958Ne.YFl();
        } else {
            this.YFl = c28291YFl.f64958Sg;
        }
        this.aIu = c28291YFl.f64956EH;
        this.f64948Ne = c28291YFl.f64964vc;
        this.pDU = c28291YFl.f64963tN;
        this.f64946EH = c28291YFl.AlY;
        if (TextUtils.isEmpty(c28291YFl.f64965wN)) {
            this.rkt = "app_union";
        } else {
            this.rkt = c28291YFl.f64965wN;
        }
        this.wXo = c28291YFl.f64959eT;
        this.f64951lG = c28291YFl.qsH;
        this.f64952qO = c28291YFl.NjR;
        this.Wwa = c28291YFl.DSW;
        this.VOe = c28291YFl.YoT;
        this.f64950bZ = c28291YFl.f64957GA;
        this.f64947GA = c28291YFl.f64961nc = c28291YFl.f64961nc != null ? c28291YFl.f64961nc : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f64949Sg = jSONObject;
        if (!TextUtils.isEmpty(c28291YFl.f64957GA)) {
            try {
                jSONObject.put("app_log_url", c28291YFl.f64957GA);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", e3.getMessage());
            }
        }
        this.DSW = c28291YFl.f64960lG;
        this.qsH = c28291YFl.Wwa;
        this.NjR = c28291YFl.YFl;
        this.f64953tN = c28291YFl.f64962qO;
        this.f64955wN = System.currentTimeMillis();
        m57845vc();
    }

    public YFl(String str, JSONObject jSONObject) {
        this.f64954vc = "adiff";
        this.YoT = new AtomicBoolean(false);
        this.f64947GA = new JSONObject();
        this.YFl = str;
        this.f64949Sg = jSONObject;
    }

    private void DSW() throws JSONException {
        this.f64949Sg.putOpt("app_log_url", this.f64950bZ);
        this.f64949Sg.putOpt("tag", this.pDU);
        this.f64949Sg.putOpt("label", this.f64946EH);
        this.f64949Sg.putOpt("category", this.rkt);
        if (!TextUtils.isEmpty(this.f64951lG)) {
            try {
                this.f64949Sg.putOpt("value", Long.valueOf(Long.parseLong(this.f64951lG)));
            } catch (NumberFormatException unused) {
                this.f64949Sg.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.f64952qO)) {
            try {
                this.f64949Sg.putOpt("ext_value", Long.valueOf(Long.parseLong(this.f64952qO)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.f64948Ne)) {
            this.f64949Sg.putOpt("log_extra", this.f64948Ne);
        }
        if (!TextUtils.isEmpty(this.wXo)) {
            try {
                this.f64949Sg.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.wXo)));
            } catch (NumberFormatException unused3) {
            }
        }
        YFl(this.f64949Sg, this.f64946EH);
        try {
            this.f64949Sg.putOpt("nt", Integer.valueOf(this.VOe));
        } catch (Exception unused4) {
        }
        Iterator<String> itKeys = this.f64947GA.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f64949Sg.putOpt(next, this.f64947GA.opt(next));
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m57843Sg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : f64944eT.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object objOpt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(f64944eT.get(str), objOpt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m57844Sg(String str) {
        str.hashCode();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    private JSONObject YFl(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.YFl);
            }
            if (this.f64953tN) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.DSW);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.qsH);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.NjR);
                }
            }
            if (com.bytedance.sdk.openadsdk.aIu.YFl.YFl("replace_log_extra_key", false)) {
                m57843Sg(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.YFl + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    private static void YFl(JSONObject jSONObject, String str) {
        try {
            Set<String> set = f64945nc;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", th);
        }
    }

    private boolean YFl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: vc */
    private void m57845vc() {
        JSONObject jSONObject = this.f64947GA;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("value");
            String strOptString2 = this.f64947GA.optString("category");
            String strOptString3 = this.f64947GA.optString("log_extra");
            if (YFl(this.f64951lG, this.rkt, this.f64948Ne)) {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(strOptString2) && !m57844Sg(strOptString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, "0")) && (TextUtils.isEmpty(this.f64951lG) || TextUtils.equals(this.f64951lG, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.rkt) || !m57844Sg(this.rkt)) && (TextUtils.isEmpty(strOptString2) || !m57844Sg(strOptString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.f64948Ne) && TextUtils.isEmpty(strOptString3)) {
                    return;
                }
            }
        } else if (!YFl(this.f64951lG, this.rkt, this.f64948Ne)) {
            return;
        }
        this.AlY = com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl.incrementAndGet();
    }

    public String AlY() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.InterfaceC6144Sg
    /* JADX INFO: renamed from: Sg */
    public long mo57539Sg() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.InterfaceC6144Sg
    public long YFl() {
        return this.f64955wN;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.InterfaceC6144Sg
    public JSONObject YFl(String str) {
        return mo57846tN();
    }

    public JSONObject YFl(boolean z2) {
        JSONObject jSONObjectMo57846tN = mo57846tN();
        try {
            if (!z2) {
                JSONObject jSONObject = new JSONObject(jSONObjectMo57846tN.toString());
                jSONObject.remove("app_log_url");
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObjectMo57846tN.toString());
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.remove("app_log_url");
            }
            return jSONObject2;
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", e3.getMessage());
            return jSONObjectMo57846tN;
        }
    }

    /* JADX INFO: renamed from: tN */
    public JSONObject mo57846tN() {
        if (this.YoT.get()) {
            return this.f64949Sg;
        }
        try {
            DSW();
            if (this.f64949Sg.has("ad_extra_data")) {
                Object objOpt = this.f64949Sg.opt("ad_extra_data");
                if (objOpt != null) {
                    try {
                        if (objOpt instanceof JSONObject) {
                            com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", "ad_extra_data is JSONObject");
                            this.f64949Sg.put("ad_extra_data", YFl((JSONObject) objOpt).toString());
                        } else if (objOpt instanceof String) {
                            this.f64949Sg.put("ad_extra_data", YFl(new JSONObject((String) objOpt)).toString());
                        }
                    } catch (JSONException e3) {
                        com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", "json error", e3.getMessage());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.YFl);
                    if (this.f64953tN) {
                        jSONObject.put("interaction_method", this.DSW);
                        jSONObject.put("real_interaction_method", this.qsH);
                        jSONObject.put("image_mode", this.NjR);
                    }
                    this.f64949Sg.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e4) {
                    com.bytedance.sdk.component.utils.YoT.YFl("AdEvent", "json error", e4.getMessage());
                }
            }
            this.YoT.set(true);
        } catch (Throwable unused) {
        }
        return this.f64949Sg;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m57847wN() {
        Set<String> setMo59627GA;
        if (this.f64949Sg == null || (setMo59627GA = C6707lG.AlY().mo59627GA()) == null) {
            return false;
        }
        String strOptString = this.f64949Sg.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return setMo59627GA.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.f64946EH)) {
            return false;
        }
        return setMo59627GA.contains(this.f64946EH);
    }
}
