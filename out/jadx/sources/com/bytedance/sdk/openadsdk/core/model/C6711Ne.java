package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.Ne */
/* JADX INFO: loaded from: classes3.dex */
public class C6711Ne {
    private int AlY;
    private int DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private int f66611Sg;
    private int YFl;

    /* JADX INFO: renamed from: nc */
    private boolean f66612nc;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private boolean f66613tN;

    /* JADX INFO: renamed from: vc */
    private String f66614vc;

    /* JADX INFO: renamed from: wN */
    private String f66615wN;

    public C6711Ne(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f66613tN = jSONObject.optBoolean("is_playable");
        this.AlY = jSONObject.optInt("playable_type", 0);
        this.f66615wN = jSONObject.optString("playable_style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
        if (jSONObjectOptJSONObject != null) {
            this.f66614vc = jSONObjectOptJSONObject.optString("playable_url", "");
            this.DSW = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
            this.f66611Sg = jSONObjectOptJSONObject.optInt("new_style", 0);
            this.YFl = jSONObjectOptJSONObject.optInt("close_2_app", 0);
            int iM59212Sg = m59212Sg(this.AlY);
            this.qsH = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iM59212Sg);
            this.NjR = jSONObjectOptJSONObject.optInt("playable_js_timeout", iM59212Sg);
            this.f66612nc = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
        }
    }

    public static boolean AlY(Wwa wwa) {
        return m59219tN(wwa) && !NjR(wwa);
    }

    public static boolean DSW(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        return (c6711NeM59214bZ == null || wwa.jqV() || !c6711NeM59214bZ.f66613tN || TextUtils.isEmpty(m59210GA(wwa))) ? false : true;
    }

    /* JADX INFO: renamed from: EH */
    public static boolean m59209EH(Wwa wwa) {
        return ((wwa == null || wwa.BPI() == null) ? 0 : wwa.BPI().m55740u()) != 1;
    }

    /* JADX INFO: renamed from: GA */
    public static String m59210GA(Wwa wwa) {
        if (wwa == null) {
            return null;
        }
        C6711Ne c6711NeMo59240EH = wwa.mo59240EH();
        if (c6711NeMo59240EH != null && c6711NeMo59240EH.f66613tN) {
            String str = c6711NeMo59240EH.f66614vc;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (wwa.rkt() == 20) {
            return wwa.Cqy();
        }
        if (wwa.BPI() != null) {
            return wwa.BPI().m55739t();
        }
        return null;
    }

    /* JADX INFO: renamed from: Ne */
    public static long m59211Ne(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return 5L;
        }
        return c6711NeM59214bZ.m59222Sg();
    }

    public static boolean NjR(Wwa wwa) {
        C6711Ne c6711NeMo59240EH = wwa.mo59240EH();
        return c6711NeMo59240EH != null && c6711NeMo59240EH.f66613tN && c6711NeMo59240EH.f66611Sg == 1;
    }

    /* JADX INFO: renamed from: Sg */
    private static int m59212Sg(int i3) {
        return i3 == 1 ? 10 : 5;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59213Sg(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        return (c6711NeM59214bZ == null || !c6711NeM59214bZ.f66613tN || TextUtils.isEmpty(m59210GA(wwa))) ? false : true;
    }

    private static int UZM(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return 0;
        }
        return c6711NeM59214bZ.AlY;
    }

    public static boolean VOe(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        return c6711NeM59214bZ != null && c6711NeM59214bZ.m59223tN();
    }

    public static boolean Wwa(Wwa wwa) {
        return DSW(wwa) && UZM(wwa) == 1;
    }

    public static int YFl(int i3) {
        return i3 + 10;
    }

    public static int YFl(Wwa wwa) {
        int i3;
        C6711Ne c6711NeMo59240EH = wwa.mo59240EH();
        if (c6711NeMo59240EH != null && (i3 = c6711NeMo59240EH.YFl) >= 0 && i3 <= 100) {
            return i3;
        }
        return 0;
    }

    public static String YoT(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return null;
        }
        return c6711NeM59214bZ.f66614vc;
    }

    public static long aIu(Wwa wwa) {
        return Math.max(wXo(wwa), m59211Ne(wwa));
    }

    /* JADX INFO: renamed from: bZ */
    private static C6711Ne m59214bZ(Wwa wwa) {
        if (wwa == null) {
            return null;
        }
        return wwa.mo59240EH();
    }

    /* JADX INFO: renamed from: eT */
    public static String m59215eT(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return null;
        }
        return c6711NeM59214bZ.f66615wN;
    }

    /* JADX INFO: renamed from: lG */
    public static int m59216lG(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return 0;
        }
        return c6711NeM59214bZ.DSW;
    }

    /* JADX INFO: renamed from: nc */
    public static boolean m59217nc(Wwa wwa) {
        C6711Ne c6711NeMo59240EH = wwa.mo59240EH();
        return c6711NeMo59240EH != null && wwa.jqV() && c6711NeMo59240EH.f66613tN && c6711NeMo59240EH.f66611Sg == 1;
    }

    public static boolean pDU(Wwa wwa) {
        return true;
    }

    /* JADX INFO: renamed from: qO */
    public static boolean m59218qO(Wwa wwa) {
        return DSW(wwa) && UZM(wwa) == 0;
    }

    public static boolean qsH(Wwa wwa) {
        C6711Ne c6711NeMo59240EH = wwa.mo59240EH();
        return c6711NeMo59240EH != null && !wwa.jqV() && c6711NeMo59240EH.f66613tN && c6711NeMo59240EH.f66611Sg == 1;
    }

    public static boolean rkt(Wwa wwa) {
        C5500Sg c5500SgBPI = wwa.BPI();
        return c5500SgBPI != null && c5500SgBPI.m55740u() == 1;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m59219tN(Wwa wwa) {
        return m59213Sg(wwa) && UZM(wwa) == 1;
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m59220vc(Wwa wwa) {
        return m59221wN(wwa) && UZM(wwa) == 1;
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m59221wN(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        return c6711NeM59214bZ != null && wwa.jqV() && c6711NeM59214bZ.f66613tN && !TextUtils.isEmpty(m59210GA(wwa));
    }

    public static long wXo(Wwa wwa) {
        C6711Ne c6711NeM59214bZ = m59214bZ(wwa);
        if (c6711NeM59214bZ == null) {
            return 5L;
        }
        return c6711NeM59214bZ.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public int m59222Sg() {
        return this.NjR;
    }

    public int YFl() {
        return this.qsH;
    }

    public void YFl(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.f66613tN);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("PlayableModel", e3.getMessage());
        }
        if (!TextUtils.isEmpty(this.f66614vc)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.f66614vc);
                jSONObject2.put("playable_orientation", this.DSW);
                jSONObject2.put("new_style", this.f66611Sg);
                jSONObject2.put("close_2_app", this.YFl);
                jSONObject2.put("playable_webview_timeout", this.qsH);
                jSONObject2.put("playable_js_timeout", this.NjR);
                jSONObject2.put("playable_backup_enable", this.f66612nc ? 1 : 0);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e4) {
                com.bytedance.sdk.component.utils.YoT.YFl("PlayableModel", e4.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.AlY);
        } catch (JSONException e5) {
            com.bytedance.sdk.component.utils.YoT.YFl("PlayableModel", e5.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.f66615wN);
        } catch (JSONException e6) {
            com.bytedance.sdk.component.utils.YoT.YFl("PlayableModel", e6.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m59223tN() {
        return this.f66612nc;
    }
}
