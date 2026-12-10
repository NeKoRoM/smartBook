package com.mbridge.msdk.foundation.same.net.p265e;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.C16450c;
import com.mbridge.msdk.foundation.same.report.C16452d;
import com.mbridge.msdk.foundation.same.report.C16469l;
import com.mbridge.msdk.foundation.same.report.C16470m;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.p229c.C16168a;
import com.mbridge.msdk.p229c.C16177d;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.tracker.C17185o;
import com.mbridge.msdk.tracker.C17190t;
import com.mbridge.msdk.tracker.C17193w;
import com.mbridge.msdk.tracker.network.toolbox.C17172h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16431d {

    /* JADX INFO: renamed from: A */
    public String f123236A;

    /* JADX INFO: renamed from: B */
    public String f123237B;

    /* JADX INFO: renamed from: C */
    public String f123238C;

    /* JADX INFO: renamed from: D */
    public String f123239D;

    /* JADX INFO: renamed from: E */
    public String f123240E;

    /* JADX INFO: renamed from: F */
    public String f123241F;

    /* JADX INFO: renamed from: G */
    public String f123242G;

    /* JADX INFO: renamed from: H */
    public String f123243H;

    /* JADX INFO: renamed from: I */
    public String f123244I;

    /* JADX INFO: renamed from: J */
    public String f123245J;

    /* JADX INFO: renamed from: K */
    public String f123246K;

    /* JADX INFO: renamed from: L */
    public String f123247L;

    /* JADX INFO: renamed from: M */
    public String f123248M;

    /* JADX INFO: renamed from: N */
    public String f123249N;

    /* JADX INFO: renamed from: O */
    public String f123250O;

    /* JADX INFO: renamed from: P */
    private final String f123251P;

    /* JADX INFO: renamed from: Q */
    private String f123252Q;

    /* JADX INFO: renamed from: R */
    private String f123253R;

    /* JADX INFO: renamed from: S */
    private String f123254S;

    /* JADX INFO: renamed from: T */
    private String f123255T;

    /* JADX INFO: renamed from: U */
    private String f123256U;

    /* JADX INFO: renamed from: V */
    private String f123257V;

    /* JADX INFO: renamed from: W */
    private String f123258W;

    /* JADX INFO: renamed from: X */
    private String f123259X;

    /* JADX INFO: renamed from: Y */
    private String f123260Y;

    /* JADX INFO: renamed from: Z */
    private String f123261Z;

    /* JADX INFO: renamed from: a */
    public String f123262a;

    /* JADX INFO: renamed from: aa */
    private String f123263aa;

    /* JADX INFO: renamed from: ab */
    private String f123264ab;

    /* JADX INFO: renamed from: ac */
    private String f123265ac;

    /* JADX INFO: renamed from: ad */
    private String f123266ad;

    /* JADX INFO: renamed from: ae */
    private boolean f123267ae;

    /* JADX INFO: renamed from: af */
    private int f123268af;

    /* JADX INFO: renamed from: b */
    public String f123269b;

    /* JADX INFO: renamed from: c */
    public String f123270c;

    /* JADX INFO: renamed from: d */
    public String f123271d;

    /* JADX INFO: renamed from: e */
    public String f123272e;

    /* JADX INFO: renamed from: f */
    public String f123273f;

    /* JADX INFO: renamed from: g */
    public String f123274g;

    /* JADX INFO: renamed from: h */
    public String f123275h;

    /* JADX INFO: renamed from: i */
    public String f123276i;

    /* JADX INFO: renamed from: j */
    public String f123277j;

    /* JADX INFO: renamed from: k */
    public String f123278k;

    /* JADX INFO: renamed from: l */
    public String f123279l;

    /* JADX INFO: renamed from: m */
    public int f123280m;

    /* JADX INFO: renamed from: n */
    public int f123281n;

    /* JADX INFO: renamed from: o */
    public int f123282o;

    /* JADX INFO: renamed from: p */
    public int f123283p;

    /* JADX INFO: renamed from: q */
    public boolean f123284q;

    /* JADX INFO: renamed from: r */
    public boolean f123285r;

    /* JADX INFO: renamed from: s */
    public int f123286s;

    /* JADX INFO: renamed from: t */
    public ArrayList<String> f123287t;

    /* JADX INFO: renamed from: u */
    public int f123288u;

    /* JADX INFO: renamed from: v */
    public int f123289v;

    /* JADX INFO: renamed from: w */
    public ArrayList<String> f123290w;

    /* JADX INFO: renamed from: x */
    public String f123291x;

    /* JADX INFO: renamed from: y */
    public String f123292y;

    /* JADX INFO: renamed from: z */
    public String f123293z;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.d$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static final C16431d f123294a = new C16431d();
    }

    private C16431d() {
        this.f123251P = "RequestUrlUtil";
        this.f123262a = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f123269b = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.f123270c = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f123271d = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f123272e = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f123273f = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f123274g = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f123275h = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f123276i = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.f123277j = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f123278k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f123279l = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f123280m = 9377;
        this.f123281n = 9377;
        this.f123282o = 9988;
        this.f123283p = 9377;
        this.f123284q = false;
        this.f123285r = false;
        this.f123286s = 1;
        this.f123287t = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.f123288u = 0;
        this.f123289v = 0;
        this.f123290w = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
        this.f123252Q = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f123253R = "/bid";
        this.f123291x = this.f123252Q + this.f123253R;
        this.f123254S = "/sdk/customid";
        this.f123292y = this.f123275h + this.f123254S;
        this.f123293z = this.f123279l + this.f123254S;
        this.f123255T = "/image";
        this.f123236A = this.f123271d + this.f123255T;
        this.f123256U = "/load";
        this.f123237B = this.f123252Q + this.f123256U;
        this.f123257V = "/mapping";
        this.f123238C = this.f123275h + this.f123257V;
        this.f123239D = this.f123279l + this.f123257V;
        this.f123258W = "";
        this.f123240E = this.f123274g + this.f123258W;
        this.f123259X = "/batchPaidEvent";
        this.f123241F = this.f123274g + this.f123259X;
        this.f123260Y = "/setting";
        this.f123242G = this.f123275h + this.f123260Y;
        this.f123243H = this.f123279l + this.f123260Y;
        this.f123261Z = "/rewardsetting";
        this.f123244I = this.f123275h + this.f123261Z;
        this.f123245J = this.f123279l + this.f123261Z;
        this.f123263aa = "/appwall/setting";
        this.f123246K = this.f123275h + this.f123263aa;
        this.f123247L = this.f123279l + this.f123263aa;
        this.f123264ab = "/openapi/ad/v3";
        this.f123248M = this.f123271d + this.f123264ab;
        this.f123265ac = "/openapi/ad/v4";
        this.f123249N = this.f123271d + this.f123265ac;
        this.f123266ad = "/openapi/ad/v5";
        this.f123250O = this.f123271d + this.f123266ad;
        this.f123267ae = true;
        this.f123268af = 0;
    }

    /* JADX INFO: renamed from: b */
    private boolean m112587b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    /* JADX INFO: renamed from: c */
    private String m112588c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            C16489af.m112967b("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static C16431d m112589f() {
        return a.f123294a;
    }

    /* JADX INFO: renamed from: a */
    public final String m112590a(String str) {
        return a.f123294a.m112591a(str, 1);
    }

    /* JADX INFO: renamed from: a */
    public final String m112591a(String str, int i3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("_");
                return strArrSplit.length > 1 ? m112592a(true, strArrSplit[1]) : m112592a(true, "");
            }
        } catch (Exception e3) {
            C16489af.m112967b("RequestUrlUtil", e3.getMessage());
        }
        return i3 % 2 == 0 ? this.f123250O : this.f123248M;
    }

    /* JADX INFO: renamed from: a */
    public final String m112592a(boolean z2, String str) {
        if (!z2) {
            return this.f123291x.replace(JsonUtils.EMPTY_JSON, "");
        }
        if (!this.f123237B.contains(JsonUtils.EMPTY_JSON) || TextUtils.isEmpty(str)) {
            return this.f123237B.replace(JsonUtils.EMPTY_JSON, "");
        }
        return this.f123237B.replace(JsonUtils.EMPTY_JSON, str + "-");
    }

    /* JADX INFO: renamed from: a */
    public final void m112593a(int i3) {
        this.f123268af = i3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112594a() {
        try {
            if (this.f123285r) {
                ArrayList<String> arrayList = this.f123290w;
                if (arrayList != null && this.f123289v <= arrayList.size() - 1) {
                    if (!m112587b(this.f123290w.get(this.f123289v))) {
                        this.f123279l = this.f123290w.get(this.f123289v);
                        m112596c();
                    }
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.f123287t;
                if (arrayList2 != null && this.f123288u <= arrayList2.size() - 1) {
                    this.f123275h = this.f123287t.get(this.f123288u);
                    m112595b();
                    return true;
                }
            }
            if (this.f123284q) {
                this.f123288u = 0;
                this.f123289v = 0;
            }
            return false;
        } catch (Throwable th) {
            C16489af.m112964a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112595b() {
        this.f123242G = this.f123275h + this.f123260Y;
        this.f123292y = this.f123275h + this.f123254S;
        this.f123244I = this.f123275h + this.f123261Z;
        this.f123238C = this.f123275h + this.f123257V;
        this.f123246K = this.f123275h + this.f123263aa;
    }

    /* JADX INFO: renamed from: c */
    public final void m112596c() {
        this.f123243H = this.f123279l + this.f123260Y;
        this.f123293z = this.f123279l + this.f123254S;
        this.f123245J = this.f123279l + this.f123261Z;
        this.f123239D = this.f123279l + this.f123257V;
        this.f123247L = this.f123279l + this.f123263aa;
    }

    /* JADX INFO: renamed from: d */
    public final int m112597d() {
        return this.f123268af;
    }

    /* JADX INFO: renamed from: e */
    public final void m112598e() {
        HashMap<String, String> mapM111270J;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b != null) {
            C16168a c16168aM111373q = c16180gM111490b.m111373q();
            if (c16168aM111373q != null) {
                this.f123278k = c16168aM111373q.m111254f();
                this.f123282o = c16168aM111373q.m111255g();
                this.f123274g = c16168aM111373q.m111253e();
                this.f123241F = this.f123274g + this.f123259X;
            }
            C16177d c16177dM111266F = c16180gM111490b.m111266F();
            if (c16177dM111266F != null) {
                this.f123277j = c16177dM111266F.m111469d();
                this.f123281n = c16177dM111266F.m111470e();
                this.f123272e = c16177dM111266F.m111468c();
                this.f123240E = this.f123272e + this.f123258W;
                C16177d c16177dM111266F2 = c16180gM111490b.m111266F();
                if (c16177dM111266F2 != null && c16177dM111266F2.m111466a() != 1) {
                    int iM112987a = C16491ah.m112977a().m112987a("monitor", "type", C16491ah.m112977a().m112986a("t_r_t", 1));
                    if (iM112987a != 0 && iM112987a != 1) {
                        iM112987a = 0;
                    }
                    C17190t.m114837a().m114840a(C16315c.m112030m().m111984c(), new C17193w.a().m114859a(new C16452d()).m114861a(new C16470m()).m114858a(iM112987a, iM112987a == 1 ? new C17185o(new C16469l((byte) 2), a.f123294a.f123277j, a.f123294a.f123281n) : new C17185o(new C17172h(), a.f123294a.f123240E, 0)).m114866e(C16491ah.m112977a().m112986a("t_m_e_t", 604800000)).m114857a(C16491ah.m112977a().m112986a("t_m_e_s", 50)).m114865d(C16491ah.m112977a().m112986a("t_m_r_c", 50)).m114863b(C16491ah.m112977a().m112986a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).m114864c(C16491ah.m112977a().m112986a("t_m_r_t_s", 1)).m114862a(), c16177dM111266F2.m111467b() * 1000, C16450c.m112668a());
                }
            }
            this.f123285r = c16180gM111490b.m111320aq() == 2;
            this.f123286s = c16180gM111490b.m111320aq();
            this.f123267ae = !c16180gM111490b.m111392z(2);
            if (c16180gM111490b.m111270J() != null && c16180gM111490b.m111270J().size() > 0 && (mapM111270J = c16180gM111490b.m111270J()) != null && mapM111270J.size() > 0) {
                if (mapM111270J.containsKey("v") && !TextUtils.isEmpty(mapM111270J.get("v")) && m112587b(mapM111270J.get("v"))) {
                    this.f123271d = mapM111270J.get("v");
                    this.f123248M = this.f123271d + this.f123264ab;
                    this.f123249N = this.f123271d + this.f123265ac;
                    this.f123250O = this.f123271d + this.f123266ad;
                    this.f123236A = this.f123271d + this.f123255T;
                }
                if (mapM111270J.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(mapM111270J.get(CampaignEx.JSON_KEY_HB)) && m112587b(mapM111270J.get(CampaignEx.JSON_KEY_HB))) {
                    this.f123252Q = mapM111270J.get(CampaignEx.JSON_KEY_HB);
                    this.f123291x = this.f123252Q + this.f123253R;
                    this.f123237B = this.f123252Q + this.f123256U;
                }
                if (mapM111270J.containsKey("lg") && !TextUtils.isEmpty(mapM111270J.get("lg"))) {
                    String str = mapM111270J.get("lg");
                    if (m112587b(str)) {
                        this.f123270c = str;
                    } else {
                        this.f123276i = str;
                    }
                }
                if (mapM111270J.containsKey("lgt") && !TextUtils.isEmpty(mapM111270J.get("lgt"))) {
                    String str2 = mapM111270J.get("lgt");
                    if (m112587b(str2)) {
                        String strM112588c = m112588c(str2);
                        if (!TextUtils.isEmpty(strM112588c)) {
                            this.f123276i = strM112588c;
                        }
                    } else {
                        this.f123276i = str2;
                    }
                }
            }
            String strM111262B = c16180gM111490b.m111262B();
            if (!TextUtils.isEmpty(strM111262B)) {
                this.f123275h = strM111262B;
                m112595b();
                this.f123287t.add(0, strM111262B);
            }
            String strM111263C = c16180gM111490b.m111263C();
            if (TextUtils.isEmpty(strM111263C)) {
                return;
            }
            this.f123279l = strM111263C;
            m112596c();
            this.f123290w.add(0, strM111263C);
        }
    }
}
