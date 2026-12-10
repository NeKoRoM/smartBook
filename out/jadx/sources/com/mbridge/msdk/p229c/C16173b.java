package com.mbridge.msdk.p229c;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.p233b.C16190a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.C16377a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.b */
/* JADX INFO: loaded from: classes12.dex */
public class C16173b {

    /* JADX INFO: renamed from: a */
    public static int f121699a = 1500;

    /* JADX INFO: renamed from: G */
    private long f121706G;

    /* JADX INFO: renamed from: I */
    private ArrayList<Integer> f121708I;

    /* JADX INFO: renamed from: J */
    private C16177d f121709J;

    /* JADX INFO: renamed from: K */
    private b f121710K;

    /* JADX INFO: renamed from: P */
    private HashMap<String, String> f121715P;

    /* JADX INFO: renamed from: Q */
    private String f121716Q;

    /* JADX INFO: renamed from: V */
    private int f121721V;

    /* JADX INFO: renamed from: Y */
    private String f121724Y;

    /* JADX INFO: renamed from: Z */
    private Map<String, String> f121725Z;

    /* JADX INFO: renamed from: aE */
    private boolean f121730aE;

    /* JADX INFO: renamed from: aG */
    private JSONArray f121732aG;

    /* JADX INFO: renamed from: aH */
    private JSONObject f121733aH;

    /* JADX INFO: renamed from: aJ */
    private long f121735aJ;

    /* JADX INFO: renamed from: aO */
    private long f121740aO;

    /* JADX INFO: renamed from: aP */
    private boolean f121741aP;

    /* JADX INFO: renamed from: aV */
    private String f121747aV;

    /* JADX INFO: renamed from: ai */
    private int f121760ai;

    /* JADX INFO: renamed from: al */
    private String f121763al;

    /* JADX INFO: renamed from: am */
    private String f121764am;

    /* JADX INFO: renamed from: ap */
    private int f121767ap;

    /* JADX INFO: renamed from: aq */
    private int f121768aq;

    /* JADX INFO: renamed from: ar */
    private int f121769ar;

    /* JADX INFO: renamed from: as */
    private int f121770as;

    /* JADX INFO: renamed from: av */
    private long f121773av;

    /* JADX INFO: renamed from: aw */
    private long f121774aw;

    /* JADX INFO: renamed from: bb */
    private int f121780bb;

    /* JADX INFO: renamed from: bc */
    private String f121781bc;

    /* JADX INFO: renamed from: m */
    private int f121792m;

    /* JADX INFO: renamed from: o */
    private List<C16377a> f121794o;

    /* JADX INFO: renamed from: q */
    private long f121796q;

    /* JADX INFO: renamed from: r */
    private C16168a f121797r;

    /* JADX INFO: renamed from: s */
    private String f121798s;

    /* JADX INFO: renamed from: t */
    private Map<String, a> f121799t;

    /* JADX INFO: renamed from: u */
    private boolean f121800u;

    /* JADX INFO: renamed from: v */
    private int f121801v;

    /* JADX INFO: renamed from: b */
    private boolean f121778b = false;

    /* JADX INFO: renamed from: c */
    private JSONArray f121782c = new JSONArray();

    /* JADX INFO: renamed from: d */
    private JSONArray f121783d = new JSONArray();

    /* JADX INFO: renamed from: e */
    private String f121784e = "";

    /* JADX INFO: renamed from: f */
    private int f121785f = 0;

    /* JADX INFO: renamed from: g */
    private int f121786g = 0;

    /* JADX INFO: renamed from: h */
    private int f121787h = 2;

    /* JADX INFO: renamed from: i */
    private int f121788i = 0;

    /* JADX INFO: renamed from: j */
    private String f121789j = "";

    /* JADX INFO: renamed from: k */
    private String f121790k = "";

    /* JADX INFO: renamed from: l */
    private String f121791l = "";

    /* JADX INFO: renamed from: n */
    private int f121793n = 0;

    /* JADX INFO: renamed from: p */
    private int f121795p = 0;

    /* JADX INFO: renamed from: w */
    private int f121802w = 1;

    /* JADX INFO: renamed from: x */
    private boolean f121803x = false;

    /* JADX INFO: renamed from: y */
    private String f121804y = "";

    /* JADX INFO: renamed from: z */
    private String f121805z = "";

    /* JADX INFO: renamed from: A */
    private String f121700A = "";

    /* JADX INFO: renamed from: B */
    private String f121701B = "";

    /* JADX INFO: renamed from: C */
    private String f121702C = "";

    /* JADX INFO: renamed from: D */
    private int f121703D = 120;

    /* JADX INFO: renamed from: E */
    private String f121704E = C16431d.m112589f().f123275h;

    /* JADX INFO: renamed from: F */
    private String f121705F = C16431d.m112589f().f123279l;

    /* JADX INFO: renamed from: H */
    private int f121707H = f121699a;

    /* JADX INFO: renamed from: L */
    private int f121711L = 0;

    /* JADX INFO: renamed from: M */
    private long f121712M = 86400;

    /* JADX INFO: renamed from: N */
    private int f121713N = 0;

    /* JADX INFO: renamed from: O */
    private int f121714O = 3;

    /* JADX INFO: renamed from: R */
    private boolean f121717R = true;

    /* JADX INFO: renamed from: S */
    private int f121718S = 0;

    /* JADX INFO: renamed from: T */
    private boolean f121719T = false;

    /* JADX INFO: renamed from: U */
    private boolean f121720U = false;

    /* JADX INFO: renamed from: W */
    private int f121722W = 0;

    /* JADX INFO: renamed from: X */
    private int f121723X = 0;

    /* JADX INFO: renamed from: aa */
    private String f121752aa = BuildConfig.VERSION_NAME;

    /* JADX INFO: renamed from: ab */
    private int f121753ab = 30;

    /* JADX INFO: renamed from: ac */
    private int f121754ac = 9377;

    /* JADX INFO: renamed from: ad */
    private int f121755ad = 0;

    /* JADX INFO: renamed from: ae */
    private int f121756ae = 5;

    /* JADX INFO: renamed from: af */
    private int f121757af = 1;

    /* JADX INFO: renamed from: ag */
    private int f121758ag = 8000;

    /* JADX INFO: renamed from: ah */
    private String f121759ah = "";

    /* JADX INFO: renamed from: aj */
    private int f121761aj = 10;

    /* JADX INFO: renamed from: ak */
    private int f121762ak = 120;

    /* JADX INFO: renamed from: an */
    private String f121765an = "";

    /* JADX INFO: renamed from: ao */
    private String f121766ao = "";

    /* JADX INFO: renamed from: at */
    private String f121771at = "";

    /* JADX INFO: renamed from: au */
    private String f121772au = "";

    /* JADX INFO: renamed from: ax */
    private List<Integer> f121775ax = new ArrayList();

    /* JADX INFO: renamed from: ay */
    private int f121776ay = 3;

    /* JADX INFO: renamed from: az */
    private int f121777az = 0;

    /* JADX INFO: renamed from: aA */
    private int f121726aA = 3;

    /* JADX INFO: renamed from: aB */
    private int f121727aB = 0;

    /* JADX INFO: renamed from: aC */
    private int f121728aC = 10;

    /* JADX INFO: renamed from: aD */
    private int f121729aD = 600;

    /* JADX INFO: renamed from: aF */
    private int f121731aF = 0;

    /* JADX INFO: renamed from: aI */
    private String f121734aI = "";

    /* JADX INFO: renamed from: aK */
    private int f121736aK = 8000;

    /* JADX INFO: renamed from: aL */
    private int f121737aL = 1;

    /* JADX INFO: renamed from: aM */
    private long f121738aM = 10;

    /* JADX INFO: renamed from: aN */
    private int f121739aN = 3;

    /* JADX INFO: renamed from: aQ */
    private int f121742aQ = 1;

    /* JADX INFO: renamed from: aR */
    private int f121743aR = 1;

    /* JADX INFO: renamed from: aS */
    private int f121744aS = 1;

    /* JADX INFO: renamed from: aT */
    private int f121745aT = 1;

    /* JADX INFO: renamed from: aU */
    private String f121746aU = "";

    /* JADX INFO: renamed from: aW */
    private int f121748aW = IronSourceConstants.RV_AUCTION_REQUEST;

    /* JADX INFO: renamed from: aX */
    private int f121749aX = 0;

    /* JADX INFO: renamed from: aY */
    private int f121750aY = 0;

    /* JADX INFO: renamed from: aZ */
    private long f121751aZ = 3600;

    /* JADX INFO: renamed from: ba */
    private String f121779ba = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.c.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private List<String> f121806a;

        /* JADX INFO: renamed from: b */
        private List<String> f121807b;

        /* JADX INFO: renamed from: c */
        private List<String> f121808c;

        /* JADX INFO: renamed from: d */
        private List<String> f121809d;

        /* JADX INFO: renamed from: a */
        public final List<String> m111393a() {
            return this.f121806a;
        }

        /* JADX INFO: renamed from: a */
        public final void m111394a(JSONObject jSONObject) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("x");
                if (jSONArrayOptJSONArray != null) {
                    this.f121808c = C16521s.m113170a(jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("y");
                if (jSONArrayOptJSONArray2 != null) {
                    this.f121809d = C16521s.m113170a(jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("width");
                if (jSONArrayOptJSONArray3 != null) {
                    this.f121807b = C16521s.m113170a(jSONArrayOptJSONArray3);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("height");
                if (jSONArrayOptJSONArray4 != null) {
                    this.f121806a = C16521s.m113170a(jSONArrayOptJSONArray4);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m111395b() {
            return this.f121807b;
        }

        /* JADX INFO: renamed from: c */
        public final List<String> m111396c() {
            return this.f121808c;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m111397d() {
            return this.f121809d;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.c.b$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f121810a;

        /* JADX INFO: renamed from: b */
        private JSONArray f121811b;

        /* JADX INFO: renamed from: c */
        private String f121812c;

        /* JADX INFO: renamed from: d */
        private String f121813d;

        /* JADX INFO: renamed from: e */
        private String f121814e;

        /* JADX INFO: renamed from: f */
        private String f121815f;

        /* JADX INFO: renamed from: a */
        public static b m111398a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            b bVar = new b();
            Context contextM111984c = C16315c.m112030m().m111984c();
            bVar.f121815f = jSONObject.optString("title", contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_title", "string")));
            bVar.f121810a = jSONObject.optString("cancel", contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_close_close", "string")));
            bVar.f121813d = jSONObject.optString("submit", contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_close_submit", "string")));
            bVar.f121814e = jSONObject.optString("submit_notice", contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            bVar.f121812c = jSONObject.optString("privacy", contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            bVar.f121811b = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                bVar.f121811b = jSONArray;
                jSONArray.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                bVar.f121811b.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                bVar.f121811b.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                bVar.f121811b.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                bVar.f121811b.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                bVar.f121811b.put(contextM111984c.getString(C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return bVar;
        }

        /* JADX INFO: renamed from: a */
        public final String m111399a() {
            return this.f121810a;
        }

        /* JADX INFO: renamed from: b */
        public final JSONArray m111400b() {
            return this.f121811b;
        }

        /* JADX INFO: renamed from: c */
        public final String m111401c() {
            return this.f121812c;
        }

        /* JADX INFO: renamed from: d */
        public final String m111402d() {
            return this.f121813d;
        }

        /* JADX INFO: renamed from: e */
        public final String m111403e() {
            return this.f121814e;
        }

        /* JADX INFO: renamed from: f */
        public final String m111404f() {
            return this.f121815f;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a */
    public static C16180g m111258a(JSONObject jSONObject) {
        C16180g c16180g;
        FastKV fastKVBuild;
        ArrayList arrayList;
        if (jSONObject == null) {
            return null;
        }
        try {
            C16180g c16180g2 = new C16180g();
            try {
                ((C16173b) c16180g2).f121733aH = jSONObject;
                ((C16173b) c16180g2).f121798s = jSONObject.optString("cc");
                ((C16173b) c16180g2).f121764am = jSONObject.optString("mv_wildcard", "<mvpackage>mbridge</mvpackage>");
                ((C16173b) c16180g2).f121801v = jSONObject.optInt("cfc");
                ((C16173b) c16180g2).f121712M = jSONObject.optLong("getpf");
                ((C16173b) c16180g2).f121706G = jSONObject.optLong("current_time");
                ((C16173b) c16180g2).f121800u = jSONObject.optBoolean("cfb");
                ((C16173b) c16180g2).f121796q = jSONObject.optLong("awct");
                ((C16173b) c16180g2).f121773av = jSONObject.optLong(CampaignEx.JSON_KEY_PLCT) == 0 ? 3600L : jSONObject.optLong(CampaignEx.JSON_KEY_PLCT);
                ((C16173b) c16180g2).f121730aE = jSONObject.optBoolean("rurl");
                ((C16173b) c16180g2).f121740aO = jSONObject.optLong("uct");
                ((C16173b) c16180g2).f121741aP = jSONObject.optBoolean("ujds");
                ((C16173b) c16180g2).f121769ar = jSONObject.optInt("n2");
                ((C16173b) c16180g2).f121770as = jSONObject.optInt("n3");
                ((C16173b) c16180g2).f121721V = jSONObject.optInt("is_startup_crashsystem", 1);
                ((C16173b) c16180g2).f121768aq = jSONObject.optInt("pcrn");
                ((C16173b) c16180g2).f121774aw = jSONObject.optLong(CampaignEx.JSON_KEY_PLCTB) == 0 ? 7200L : jSONObject.optLong(CampaignEx.JSON_KEY_PLCTB);
                ((C16173b) c16180g2).f121768aq = jSONObject.optInt("pcrn", 100);
                ((C16173b) c16180g2).f121767ap = jSONObject.optInt("opent", 1);
                ((C16173b) c16180g2).f121735aJ = jSONObject.optLong("sfct", 1800L);
                ((C16173b) c16180g2).f121744aS = jSONObject.optInt("upgd", 1);
                ((C16173b) c16180g2).f121745aT = jSONObject.optInt("upsrl", 1);
                ((C16173b) c16180g2).f121743aR = jSONObject.optInt("updevid", 1);
                ((C16173b) c16180g2).f121731aF = jSONObject.optInt("sc", 0);
                ((C16173b) c16180g2).f121742aQ = jSONObject.optInt("up_tips", 1);
                ((C16173b) c16180g2).f121722W = jSONObject.optInt("iseu", -1);
                ((C16173b) c16180g2).f121724Y = jSONObject.optString("jm_unit");
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("atf");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i3);
                            if (C16499ap.m113096b(strOptString)) {
                                JSONObject jSONObject2 = new JSONObject(strOptString);
                                arrayList.add(new C16377a(jSONObject2.optInt("adtype"), jSONObject2.optString("unitid")));
                            }
                        }
                    }
                    if (arrayList != null) {
                        ((C16173b) c16180g2).f121794o = arrayList;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                ((C16173b) c16180g2).f121792m = jSONObject.optInt("adct", 259200);
                ((C16173b) c16180g2).f121702C = jSONObject.optString("confirm_title", "");
                ((C16173b) c16180g2).f121700A = jSONObject.optString("confirm_description", "");
                ((C16173b) c16180g2).f121701B = jSONObject.optString("confirm_t", "");
                ((C16173b) c16180g2).f121805z = jSONObject.optString("confirm_c_rv", "");
                ((C16173b) c16180g2).f121804y = jSONObject.optString("confirm_c_play", "");
                ((C16173b) c16180g2).f121789j = jSONObject.optString("adchoice_icon", "");
                ((C16173b) c16180g2).f121790k = jSONObject.optString("adchoice_link", "");
                ((C16173b) c16180g2).f121791l = jSONObject.optString("adchoice_size", "");
                ((C16173b) c16180g2).f121771at = jSONObject.optString("platform_logo", "");
                ((C16173b) c16180g2).f121772au = jSONObject.optString("platform_name", "");
                ((C16173b) c16180g2).f121799t = m111260e(jSONObject.optString("cdnate_cfg", ""));
                ((C16173b) c16180g2).f121795p = jSONObject.optInt("atrqt", 0);
                ((C16173b) c16180g2).f121723X = jSONObject.optInt("iupdid", 0);
                ((C16173b) c16180g2).f121762ak = jSONObject.optInt("mcs", 120);
                ((C16173b) c16180g2).f121784e = jSONObject.optString("ab_id", "");
                ((C16173b) c16180g2).f121734aI = jSONObject.optString("rid", "");
                ((C16173b) c16180g2).f121752aa = jSONObject.optString("log_rate", "-1");
                ((C16173b) c16180g2).f121766ao = jSONObject.optString("omsdkjs_url", "");
                ((C16173b) c16180g2).f121765an = jSONObject.optString("omsdkjs_h5_url", "");
                ((C16173b) c16180g2).f121777az = jSONObject.optInt("rty_tk_clk", 0);
                ((C16173b) c16180g2).f121727aB = jSONObject.optInt("rty_tk_imp", 0);
                ((C16173b) c16180g2).f121726aA = jSONObject.optInt("rty_cnt", 3);
                ((C16173b) c16180g2).f121729aD = jSONObject.optInt("rty_to", 600);
                ((C16173b) c16180g2).f121728aC = jSONObject.optInt("rty_inr", 10);
                String strOptString2 = jSONObject.optString("dns");
                ((C16173b) c16180g2).f121781bc = strOptString2;
                if (!TextUtils.isEmpty(strOptString2)) {
                    C16178e.a.f121882a.m111473b(C16528z.m113184a(strOptString2));
                }
                ((C16173b) c16180g2).f121766ao = jSONObject.optString("omsdkjs_url", "");
                ((C16173b) c16180g2).f121765an = jSONObject.optString("omsdkjs_h5_url", "");
                long jOptLong = jSONObject.optLong("tcto");
                if (jOptLong == 0) {
                    ((C16173b) c16180g2).f121738aM = 10L;
                } else {
                    ((C16173b) c16180g2).f121738aM = jOptLong;
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("jt");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        HashMap map = new HashMap();
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i4);
                            map.put(jSONObjectOptJSONObject.optString(C14170v8.i.f104218D), jSONObjectOptJSONObject.optString("format"));
                        }
                        ((C16173b) c16180g2).f121725Z = map;
                    }
                }
                ((C16173b) c16180g2).f121763al = jSONObject.optString("mraid_js");
                ((C16173b) c16180g2).f121747aV = jSONObject.optString("web_env_url");
                int iOptInt = jSONObject.optInt("alrbs", 0);
                if (iOptInt > 2 || iOptInt < 0) {
                    iOptInt = 0;
                }
                ((C16173b) c16180g2).f121793n = iOptInt;
                ((C16173b) c16180g2).f121778b = jSONObject.optBoolean("GDPR_area", false);
                ((C16173b) c16180g2).f121703D = jSONObject.optInt("ct", 120);
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ercd");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    ArrayList<Integer> arrayList2 = new ArrayList<>();
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                        int iOptInt2 = jSONArrayOptJSONArray3.optInt(i5);
                        if (iOptInt2 != 0) {
                            arrayList2.add(Integer.valueOf(iOptInt2));
                        }
                    }
                    if (arrayList2.size() > 0) {
                        arrayList2.add(-1);
                        ((C16173b) c16180g2).f121708I = arrayList2;
                    }
                }
                String strOptString3 = jSONObject.optString("hst");
                if (!TextUtils.isEmpty(strOptString3)) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(C16528z.m113184a(strOptString3));
                        Iterator<String> itKeys = jSONObject3.keys();
                        HashMap<String, String> map2 = new HashMap<>();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(jSONObject3.optString(next)) && !TextUtils.isEmpty(C16528z.m113184a(jSONObject3.optString(next)))) {
                                map2.put(next, jSONObject3.optString(next));
                            }
                        }
                        if (map2.size() > 0) {
                            ((C16173b) c16180g2).f121715P = map2;
                        }
                    } catch (Exception e4) {
                        C16489af.m112967b("SETTING", e4.getMessage());
                    }
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("refactor_switch");
                if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray4.length(); i6++) {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray4.getJSONObject(i6);
                        Iterator<String> itKeys2 = jSONObject4.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            if (!TextUtils.isEmpty(next2) && jSONObject4.getBoolean(next2)) {
                                ((C16173b) c16180g2).f121775ax.add(Integer.valueOf(Integer.parseInt(next2)));
                            }
                        }
                    }
                }
                try {
                    int iOptInt3 = jSONObject.optInt("lqcnt", 30);
                    int iOptInt4 = jSONObject.optInt("lqto", 5);
                    int iOptInt5 = jSONObject.optInt("lqswt", 0);
                    int iOptInt6 = jSONObject.optInt("lqtype", 1);
                    ((C16173b) c16180g2).f121756ae = iOptInt4;
                    ((C16173b) c16180g2).f121753ab = iOptInt3;
                    ((C16173b) c16180g2).f121755ad = iOptInt5;
                    ((C16173b) c16180g2).f121757af = iOptInt6;
                    JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("lg_bl");
                    if (jSONArrayOptJSONArray5 == null) {
                        jSONArrayOptJSONArray5 = new JSONArray();
                        jSONArrayOptJSONArray5.put("2000088");
                    }
                    ((C16173b) c16180g2).f121782c = jSONArrayOptJSONArray5;
                    JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("lg_wl");
                    if (jSONArrayOptJSONArray6 == null) {
                        jSONArrayOptJSONArray6 = new JSONArray();
                        jSONArrayOptJSONArray6.put("2000041");
                        jSONArrayOptJSONArray6.put("2000042");
                        jSONArrayOptJSONArray6.put("2000032");
                        jSONArrayOptJSONArray6.put("2000079");
                    }
                    ((C16173b) c16180g2).f121783d = jSONArrayOptJSONArray6;
                    ((C16173b) c16180g2).f121749aX = jSONObject.optInt("lg_wl_rt");
                    ((C16173b) c16180g2).f121736aK = jSONObject.optInt("srml", 8000);
                    ((C16173b) c16180g2).f121758ag = jSONObject.optInt("lrml", 8000);
                    ((C16173b) c16180g2).f121748aW = jSONObject.optInt("wgl_d_ms", IronSourceConstants.RV_AUCTION_REQUEST);
                    int iOptInt7 = jSONObject.optInt("dp_ct", f121699a);
                    ((C16173b) c16180g2).f121707H = iOptInt7;
                    C16190a.f121974c = iOptInt7;
                    int i7 = Integer.parseInt(C16528z.m113184a(jSONObject.optString("lqpt")));
                    if (i7 > 0 && i7 < 65535) {
                        ((C16173b) c16180g2).f121754ac = i7;
                        C16431d.m112589f().f123280m = i7;
                        C16431d.m112589f().f123283p = i7;
                    }
                } catch (Exception unused) {
                }
                ((C16173b) c16180g2).f121750aY = jSONObject.optInt("wvddt", 0);
                ((C16173b) c16180g2).f121704E = jSONObject.optString("hst_st", "");
                ((C16173b) c16180g2).f121705F = jSONObject.optString("hst_st_t", "");
                try {
                    int iOptInt8 = jSONObject.optInt("l", 3);
                    boolean z2 = jSONObject.optInt(CampaignEx.JSON_KEY_AD_K, 0) == 1;
                    boolean z3 = jSONObject.optInt("m", 1) == 1;
                    ((C16173b) c16180g2).f121776ay = iOptInt8;
                    ((C16173b) c16180g2).f121720U = z2;
                    ((C16173b) c16180g2).f121717R = z3;
                } catch (Exception e5) {
                    C16489af.m112967b("Setting", e5.getMessage());
                }
                ((C16173b) c16180g2).f121711L = jSONObject.optInt("fbk_swt", 0);
                ((C16173b) c16180g2).f121710K = b.m111398a(jSONObject.optJSONObject("fbk"));
                try {
                    int iOptInt9 = jSONObject.optInt("ad_connection_timeout", C16393a.f123091o);
                    int iOptInt10 = jSONObject.optInt("ad_read_timeout", C16393a.f123093q);
                    int iOptInt11 = jSONObject.optInt("ad_write_timeout", C16393a.f123095s);
                    int iOptInt12 = jSONObject.optInt("ad_retry_count", C16393a.f123094r);
                    if (iOptInt9 <= 0) {
                        iOptInt9 = C16393a.f123091o;
                    }
                    ((C16173b) c16180g2).f121785f = iOptInt9;
                    if (iOptInt10 <= 0) {
                        iOptInt10 = C16393a.f123093q;
                    }
                    ((C16173b) c16180g2).f121786g = iOptInt10;
                    if (iOptInt11 <= 0) {
                        iOptInt11 = C16393a.f123095s;
                    }
                    ((C16173b) c16180g2).f121788i = iOptInt11;
                    if (iOptInt12 < 0) {
                        iOptInt12 = C16393a.f123094r;
                    }
                    ((C16173b) c16180g2).f121787h = iOptInt12;
                    int iOptInt13 = jSONObject.optInt("max_download_task_size", 10);
                    if (iOptInt13 <= 0) {
                        iOptInt13 = 10;
                    }
                    ((C16173b) c16180g2).f121760ai = iOptInt13;
                    c16180g2.m111372p(jSONObject.optInt("max_bitmap_cache_size", 10));
                    ((C16173b) c16180g2).f121739aN = jSONObject.optInt("t_t", 3);
                    ((C16173b) c16180g2).f121714O = jSONObject.optInt("h_t", 3);
                    int iOptInt14 = jSONObject.optInt("gtp");
                    ((C16173b) c16180g2).f121713N = iOptInt14;
                    C16431d.m112589f().m112593a(iOptInt14);
                    ((C16173b) c16180g2).f121751aZ = jSONObject.optLong("i_i_t", 3600L);
                    ((C16173b) c16180g2).f121779ba = jSONObject.optString(AbstractC16378b.JSON_KEY_C_I, "");
                    ((C16173b) c16180g2).f121780bb = jSONObject.optInt("n_c_u_p", 0);
                } catch (Exception unused2) {
                }
                try {
                    ((C16173b) c16180g2).f121716Q = jSONObject.optString("http_track_url", "");
                } catch (Exception unused3) {
                }
                ((C16173b) c16180g2).f121737aL = jSONObject.optInt("st_net", 1);
                ((C16173b) c16180g2).f121746aU = jSONObject.optString("vtag", "");
                try {
                    ((C16173b) c16180g2).f121803x = jSONObject.optInt("check_webview", 0) != 0;
                } catch (Exception unused4) {
                    ((C16173b) c16180g2).f121803x = false;
                }
                String strOptString4 = jSONObject.optString("swxid");
                if (!TextUtils.isEmpty(((C16173b) c16180g2).f121759ah)) {
                    ((C16173b) c16180g2).f121759ah = strOptString4;
                    if (TextUtils.isEmpty(C16315c.m112030m().m111994h())) {
                        C16315c.m112030m().m111976a(((C16173b) c16180g2).f121759ah);
                    }
                }
                ((C16173b) c16180g2).f121732aG = jSONObject.optJSONArray("sdk_filters");
                try {
                    ((C16173b) c16180g2).f121802w = jSONObject.optInt("ch_nv_im_cb", 1);
                } catch (Exception unused5) {
                    ((C16173b) c16180g2).f121802w = 1;
                }
                try {
                    ((C16173b) c16180g2).f121719T = jSONObject.optInt("do_us_fi_re", 1) != 0;
                } catch (Exception unused6) {
                    ((C16173b) c16180g2).f121719T = true;
                }
                try {
                    C16316d.m112031a();
                    try {
                        fastKVBuild = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), C16528z.m113184a("H+tU+FeXHM==")).build();
                    } catch (Exception unused7) {
                        fastKVBuild = null;
                    }
                    if (fastKVBuild != null) {
                        try {
                            if (C16315c.m112030m().m111984c() != null) {
                                String strOptString5 = jSONObject.optString(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                                if (!TextUtils.isEmpty(strOptString5) && !TextUtils.equals(C16393a.f123074V, strOptString5)) {
                                    C16393a.f123074V = strOptString5;
                                    C16303a.m111877a().m111882a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                                    try {
                                        fastKVBuild.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                                    } catch (Exception unused8) {
                                    }
                                }
                                String strOptString6 = jSONObject.optString("c");
                                if (!TextUtils.isEmpty(strOptString6) && !TextUtils.equals(C16393a.f123083g, strOptString6)) {
                                    C16393a.f123083g = strOptString6;
                                    C16303a.m111877a().m111882a("c", C16393a.f123083g);
                                    try {
                                        fastKVBuild.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                                    } catch (Exception unused9) {
                                    }
                                }
                            }
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    } else {
                        try {
                            Context contextM111984c = C16315c.m112030m().m111984c();
                            if (contextM111984c != null) {
                                String strOptString7 = jSONObject.optString(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                                if (!TextUtils.isEmpty(strOptString7) && !TextUtils.equals(C16393a.f123074V, strOptString7)) {
                                    C16393a.f123074V = strOptString7;
                                    C16303a.m111877a().m111882a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                                    SharedPreferences sharedPreferences = contextM111984c.getSharedPreferences(C16528z.m113184a("H+tU+FeXHM=="), 0);
                                    if (sharedPreferences != null) {
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                                        editorEdit.apply();
                                    }
                                }
                                String strOptString8 = jSONObject.optString("c");
                                if (!TextUtils.isEmpty(strOptString8) && !TextUtils.equals(C16393a.f123083g, strOptString8)) {
                                    C16393a.f123083g = strOptString8;
                                    C16303a.m111877a().m111882a("c", C16393a.f123083g);
                                    SharedPreferences sharedPreferences2 = contextM111984c.getSharedPreferences(C16528z.m113184a("H+tU+FeXHM=="), 0);
                                    if (sharedPreferences2 != null) {
                                        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                        editorEdit2.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                                        editorEdit2.apply();
                                    }
                                }
                            }
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                String strOptString9 = jSONObject.optString("bcp");
                if (!TextUtils.isEmpty(strOptString9)) {
                    ((C16173b) c16180g2).f121797r = C16168a.m111248a(C16528z.m113184a(strOptString9));
                }
                String strOptString10 = jSONObject.optString("monitor");
                if (!TextUtils.isEmpty(strOptString10)) {
                    ((C16173b) c16180g2).f121709J = C16177d.m111465a(C16528z.m113184a(strOptString10));
                }
                return c16180g2;
            } catch (Exception e9) {
                e = e9;
                c16180g = c16180g2;
                e.printStackTrace();
                return c16180g;
            }
        } catch (Exception e10) {
            e = e10;
            c16180g = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m111259a(Context context, String str) {
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null && ((C16173b) c16180gM111490b).f121725Z != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = ((C16173b) c16180gM111490b).f121725Z.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = ((C16173b) c16180gM111490b).f121725Z.get(key);
                        return TextUtils.isEmpty(str2) ? "" : str2.replace("{gaid}", C16508f.m113135c());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static Map<String, a> m111260e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    aVar.m111394a(jSONObjectOptJSONObject);
                }
                map.put(next, aVar);
            }
            return map;
        } catch (JSONException e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return null;
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final int m111261A() {
        return this.f121703D;
    }

    /* JADX INFO: renamed from: B */
    public final String m111262B() {
        return this.f121704E;
    }

    /* JADX INFO: renamed from: C */
    public final String m111263C() {
        return this.f121705F;
    }

    /* JADX INFO: renamed from: D */
    public final long m111264D() {
        return this.f121706G;
    }

    /* JADX INFO: renamed from: E */
    public final ArrayList<Integer> m111265E() {
        return this.f121708I;
    }

    /* JADX INFO: renamed from: F */
    public final C16177d m111266F() {
        return this.f121709J;
    }

    /* JADX INFO: renamed from: G */
    public final b m111267G() {
        return this.f121710K;
    }

    /* JADX INFO: renamed from: H */
    public final long m111268H() {
        return this.f121712M;
    }

    /* JADX INFO: renamed from: I */
    public final int m111269I() {
        return this.f121714O;
    }

    /* JADX INFO: renamed from: J */
    public final HashMap<String, String> m111270J() {
        return this.f121715P;
    }

    /* JADX INFO: renamed from: K */
    public final int m111271K() {
        return this.f121718S;
    }

    /* JADX INFO: renamed from: L */
    public final int m111272L() {
        return this.f121721V;
    }

    /* JADX INFO: renamed from: M */
    public final int m111273M() {
        return this.f121722W;
    }

    /* JADX INFO: renamed from: N */
    public final JSONArray m111274N() {
        return this.f121782c;
    }

    /* JADX INFO: renamed from: O */
    public final JSONArray m111275O() {
        return this.f121783d;
    }

    /* JADX INFO: renamed from: P */
    public final String m111276P() {
        return this.f121752aa;
    }

    /* JADX INFO: renamed from: Q */
    public final int m111277Q() {
        return this.f121757af;
    }

    /* JADX INFO: renamed from: R */
    public final int m111278R() {
        return this.f121758ag;
    }

    /* JADX INFO: renamed from: S */
    public final int m111279S() {
        return this.f121760ai;
    }

    /* JADX INFO: renamed from: T */
    public final int m111280T() {
        return this.f121762ak;
    }

    /* JADX INFO: renamed from: U */
    public final String m111281U() {
        return this.f121763al;
    }

    /* JADX INFO: renamed from: V */
    public final String m111282V() {
        return this.f121764am;
    }

    /* JADX INFO: renamed from: W */
    public final String m111283W() {
        return this.f121765an;
    }

    /* JADX INFO: renamed from: X */
    public final String m111284X() {
        return this.f121766ao;
    }

    /* JADX INFO: renamed from: Y */
    public final int m111285Y() {
        return this.f121767ap;
    }

    /* JADX INFO: renamed from: Z */
    public final int m111286Z() {
        return this.f121768aq;
    }

    /* JADX INFO: renamed from: a */
    public final int m111287a() {
        return this.f121780bb;
    }

    /* JADX INFO: renamed from: a */
    public final void m111288a(int i3) {
        this.f121780bb = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111289a(long j3) {
        this.f121751aZ = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111290a(String str) {
        this.f121716Q = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m111291a(boolean z2) {
        this.f121800u = z2;
    }

    /* JADX INFO: renamed from: aA */
    public final int m111292aA() {
        return this.f121748aW;
    }

    /* JADX INFO: renamed from: aB */
    public final int m111293aB() {
        return this.f121749aX;
    }

    /* JADX INFO: renamed from: aC */
    public final int m111294aC() {
        return this.f121750aY;
    }

    /* JADX INFO: renamed from: aD */
    public final boolean m111295aD() {
        return this.f121717R;
    }

    /* JADX INFO: renamed from: aE */
    public final boolean m111296aE() {
        return this.f121800u;
    }

    /* JADX INFO: renamed from: aF */
    public final boolean m111297aF() {
        return this.f121803x;
    }

    /* JADX INFO: renamed from: aG */
    public final boolean m111298aG() {
        return this.f121719T;
    }

    /* JADX INFO: renamed from: aH */
    public final boolean m111299aH() {
        return this.f121778b;
    }

    /* JADX INFO: renamed from: aI */
    public final boolean m111300aI() {
        return this.f121720U;
    }

    /* JADX INFO: renamed from: aJ */
    public final boolean m111301aJ() {
        return this.f121730aE;
    }

    /* JADX INFO: renamed from: aK */
    public final boolean m111302aK() {
        return this.f121741aP;
    }

    /* JADX INFO: renamed from: aL */
    public final void m111303aL() {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(this.f121702C) || TextUtils.isEmpty(this.f121700A) || TextUtils.isEmpty(this.f121701B) || TextUtils.isEmpty(this.f121805z)) {
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f121702C = "Confirm to close? ";
                this.f121700A = "You will not be rewarded after closing the window";
                this.f121701B = "Close it";
                this.f121805z = "Continue";
            } else {
                this.f121702C = "确认关闭？";
                this.f121700A = "关闭后您将不会获得任何奖励噢~ ";
                this.f121701B = "确认关闭";
                this.f121805z = "继续观看";
            }
        }
        if (TextUtils.isEmpty(this.f121702C) || TextUtils.isEmpty(this.f121700A) || TextUtils.isEmpty(this.f121701B) || TextUtils.isEmpty(this.f121804y)) {
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f121702C = "Confirm to close? ";
                this.f121700A = "You will not be rewarded after closing the window";
                this.f121701B = "Close it";
                this.f121804y = "Continue";
                return;
            }
            this.f121702C = "确认关闭？";
            this.f121700A = "关闭后您将不会获得任何奖励噢~ ";
            this.f121701B = "确认关闭";
            this.f121804y = "继续试玩";
        }
    }

    /* JADX INFO: renamed from: aa */
    public final int m111304aa() {
        return this.f121769ar;
    }

    /* JADX INFO: renamed from: ab */
    public final int m111305ab() {
        return this.f121770as;
    }

    /* JADX INFO: renamed from: ac */
    public final long m111306ac() {
        return this.f121773av;
    }

    /* JADX INFO: renamed from: ad */
    public final long m111307ad() {
        if (this.f121774aw <= 0) {
            this.f121774aw = 7200L;
        }
        return this.f121774aw;
    }

    /* JADX INFO: renamed from: ae */
    public final int m111308ae() {
        return this.f121776ay;
    }

    /* JADX INFO: renamed from: af */
    public final int m111309af() {
        return this.f121777az;
    }

    /* JADX INFO: renamed from: ag */
    public final int m111310ag() {
        return this.f121726aA;
    }

    /* JADX INFO: renamed from: ah */
    public final int m111311ah() {
        return this.f121727aB;
    }

    /* JADX INFO: renamed from: ai */
    public final int m111312ai() {
        return this.f121728aC;
    }

    /* JADX INFO: renamed from: aj */
    public final int m111313aj() {
        return this.f121729aD;
    }

    /* JADX INFO: renamed from: ak */
    public final int m111314ak() {
        return this.f121731aF;
    }

    /* JADX INFO: renamed from: al */
    public final JSONArray m111315al() {
        return this.f121732aG;
    }

    /* JADX INFO: renamed from: am */
    public final JSONObject m111316am() {
        return this.f121733aH;
    }

    /* JADX INFO: renamed from: an */
    public final String m111317an() {
        return this.f121734aI;
    }

    /* JADX INFO: renamed from: ao */
    public final long m111318ao() {
        return this.f121735aJ;
    }

    /* JADX INFO: renamed from: ap */
    public final int m111319ap() {
        return this.f121736aK;
    }

    /* JADX INFO: renamed from: aq */
    public final int m111320aq() {
        return this.f121737aL;
    }

    /* JADX INFO: renamed from: ar */
    public final long m111321ar() {
        return this.f121738aM * 1000;
    }

    /* JADX INFO: renamed from: as */
    public final int m111322as() {
        return this.f121739aN;
    }

    /* JADX INFO: renamed from: at */
    public final long m111323at() {
        return this.f121740aO;
    }

    /* JADX INFO: renamed from: au */
    public final int m111324au() {
        return this.f121742aQ;
    }

    /* JADX INFO: renamed from: av */
    public final int m111325av() {
        return this.f121743aR;
    }

    /* JADX INFO: renamed from: aw */
    public final int m111326aw() {
        return this.f121744aS;
    }

    /* JADX INFO: renamed from: ax */
    public final int m111327ax() {
        return this.f121745aT;
    }

    /* JADX INFO: renamed from: ay */
    public final String m111328ay() {
        return this.f121746aU;
    }

    /* JADX INFO: renamed from: az */
    public final String m111329az() {
        return this.f121747aV;
    }

    /* JADX INFO: renamed from: b */
    public final String m111330b() {
        return this.f121779ba;
    }

    /* JADX INFO: renamed from: b */
    public final void m111331b(int i3) {
        this.f121785f = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111332b(long j3) {
        this.f121796q = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111333b(String str) {
        this.f121764am = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m111334b(boolean z2) {
        this.f121803x = z2;
    }

    /* JADX INFO: renamed from: c */
    public final long m111335c() {
        return this.f121751aZ;
    }

    /* JADX INFO: renamed from: c */
    public final void m111336c(int i3) {
        this.f121786g = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m111337c(long j3) {
        this.f121773av = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m111338c(String str) {
        this.f121765an = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m111339c(boolean z2) {
        this.f121719T = z2;
    }

    /* JADX INFO: renamed from: d */
    public final String m111340d() {
        return this.f121784e;
    }

    /* JADX INFO: renamed from: d */
    public final void m111341d(int i3) {
        this.f121787h = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m111342d(long j3) {
        this.f121774aw = j3;
    }

    /* JADX INFO: renamed from: d */
    public final void m111343d(String str) {
        this.f121766ao = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m111344d(boolean z2) {
        this.f121778b = z2;
    }

    /* JADX INFO: renamed from: e */
    public final int m111345e() {
        return this.f121785f;
    }

    /* JADX INFO: renamed from: e */
    public final void m111346e(int i3) {
        this.f121788i = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m111347e(long j3) {
        this.f121735aJ = j3;
    }

    /* JADX INFO: renamed from: e */
    public final void m111348e(boolean z2) {
        this.f121730aE = z2;
    }

    /* JADX INFO: renamed from: f */
    public final int m111349f() {
        return this.f121786g;
    }

    /* JADX INFO: renamed from: f */
    public final void m111350f(int i3) {
        this.f121792m = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m111351f(long j3) {
        this.f121738aM = j3;
    }

    /* JADX INFO: renamed from: f */
    public final void m111352f(boolean z2) {
        this.f121741aP = z2;
    }

    /* JADX INFO: renamed from: g */
    public final int m111353g() {
        return this.f121787h;
    }

    /* JADX INFO: renamed from: g */
    public final void m111354g(int i3) {
        this.f121793n = i3;
    }

    /* JADX INFO: renamed from: h */
    public final int m111355h() {
        return this.f121788i;
    }

    /* JADX INFO: renamed from: h */
    public final void m111356h(int i3) {
        this.f121795p = i3;
    }

    /* JADX INFO: renamed from: i */
    public final String m111357i() {
        return this.f121789j;
    }

    /* JADX INFO: renamed from: i */
    public final void m111358i(int i3) {
        this.f121801v = i3;
    }

    /* JADX INFO: renamed from: j */
    public final String m111359j() {
        return this.f121790k;
    }

    /* JADX INFO: renamed from: j */
    public final void m111360j(int i3) {
        this.f121802w = i3;
    }

    /* JADX INFO: renamed from: k */
    public final String m111361k() {
        return this.f121791l;
    }

    /* JADX INFO: renamed from: k */
    public final void m111362k(int i3) {
        this.f121703D = i3;
    }

    /* JADX INFO: renamed from: l */
    public final int m111363l() {
        return this.f121792m;
    }

    /* JADX INFO: renamed from: l */
    public final void m111364l(int i3) {
        this.f121714O = i3;
    }

    /* JADX INFO: renamed from: m */
    public final int m111365m() {
        return this.f121793n;
    }

    /* JADX INFO: renamed from: m */
    public final void m111366m(int i3) {
        this.f121718S = i3;
    }

    /* JADX INFO: renamed from: n */
    public final List<C16377a> m111367n() {
        return this.f121794o;
    }

    /* JADX INFO: renamed from: n */
    public final void m111368n(int i3) {
        this.f121721V = i3;
    }

    /* JADX INFO: renamed from: o */
    public final int m111369o() {
        return this.f121795p;
    }

    /* JADX INFO: renamed from: o */
    public final void m111370o(int i3) {
        this.f121722W = i3;
    }

    /* JADX INFO: renamed from: p */
    public final long m111371p() {
        return this.f121796q;
    }

    /* JADX INFO: renamed from: p */
    public final void m111372p(int i3) {
        if (i3 > 0) {
            this.f121761aj = i3;
        }
    }

    /* JADX INFO: renamed from: q */
    public final C16168a m111373q() {
        return this.f121797r;
    }

    /* JADX INFO: renamed from: q */
    public final void m111374q(int i3) {
        this.f121760ai = i3;
    }

    /* JADX INFO: renamed from: r */
    public final String m111375r() {
        return this.f121798s;
    }

    /* JADX INFO: renamed from: r */
    public final void m111376r(int i3) {
        this.f121762ak = i3;
    }

    /* JADX INFO: renamed from: s */
    public final Map<String, a> m111377s() {
        return this.f121799t;
    }

    /* JADX INFO: renamed from: s */
    public final void m111378s(int i3) {
        this.f121731aF = i3;
    }

    /* JADX INFO: renamed from: t */
    public final int m111379t() {
        return this.f121801v;
    }

    /* JADX INFO: renamed from: t */
    public final void m111380t(int i3) {
        this.f121737aL = i3;
    }

    public String toString() {
        return " cfc=" + this.f121801v + " getpf=" + this.f121712M + " rurl=" + this.f121730aE;
    }

    /* JADX INFO: renamed from: u */
    public final int m111381u() {
        return this.f121802w;
    }

    /* JADX INFO: renamed from: u */
    public final void m111382u(int i3) {
        this.f121739aN = i3;
    }

    /* JADX INFO: renamed from: v */
    public final String m111383v() {
        return this.f121804y;
    }

    /* JADX INFO: renamed from: v */
    public final void m111384v(int i3) {
        this.f121742aQ = i3;
    }

    /* JADX INFO: renamed from: w */
    public final String m111385w() {
        return this.f121805z;
    }

    /* JADX INFO: renamed from: w */
    public final void m111386w(int i3) {
        this.f121743aR = i3;
    }

    /* JADX INFO: renamed from: x */
    public final String m111387x() {
        return this.f121700A;
    }

    /* JADX INFO: renamed from: x */
    public final void m111388x(int i3) {
        this.f121744aS = i3;
    }

    /* JADX INFO: renamed from: y */
    public final String m111389y() {
        return this.f121701B;
    }

    /* JADX INFO: renamed from: y */
    public final void m111390y(int i3) {
        this.f121745aT = i3;
    }

    /* JADX INFO: renamed from: z */
    public final String m111391z() {
        return this.f121702C;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m111392z(int i3) {
        return this.f121775ax.contains(Integer.valueOf(i3));
    }
}
