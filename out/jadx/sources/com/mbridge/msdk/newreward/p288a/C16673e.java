package com.mbridge.msdk.newreward.p288a;

import android.os.HandlerThread;
import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p303e.C16769a;
import com.mbridge.msdk.newreward.function.p303e.C16771c;
import com.mbridge.msdk.newreward.function.p303e.C16772d;
import com.mbridge.msdk.newreward.function.p303e.C16773e;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p305g.C16782c;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import java.io.File;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.e */
/* JADX INFO: loaded from: classes13.dex */
public final class C16673e {

    /* JADX INFO: renamed from: A */
    private String f124370A;

    /* JADX INFO: renamed from: B */
    private String f124371B;

    /* JADX INFO: renamed from: D */
    private int f124373D;

    /* JADX INFO: renamed from: E */
    private long f124374E;

    /* JADX INFO: renamed from: O */
    private MBridgeIds f124384O;

    /* JADX INFO: renamed from: P */
    private C16674f f124385P;

    /* JADX INFO: renamed from: Q */
    private C16782c f124386Q;

    /* JADX INFO: renamed from: Z */
    private AdSession f124395Z;

    /* JADX INFO: renamed from: a */
    public InterfaceC16655b f124396a;

    /* JADX INFO: renamed from: aa */
    private AdEvents f124397aa;

    /* JADX INFO: renamed from: ab */
    private MediaEvents f124398ab;

    /* JADX INFO: renamed from: ac */
    private boolean f124399ac;

    /* JADX INFO: renamed from: af */
    private HandlerThread f124402af;

    /* JADX INFO: renamed from: ag */
    private RewardVideoListener f124403ag;

    /* JADX INFO: renamed from: b */
    int f124404b;

    /* JADX INFO: renamed from: c */
    private String f124405c;

    /* JADX INFO: renamed from: d */
    private CampaignEx f124406d;

    /* JADX INFO: renamed from: e */
    private boolean f124407e;

    /* JADX INFO: renamed from: f */
    private int f124408f;

    /* JADX INFO: renamed from: g */
    private int f124409g;

    /* JADX INFO: renamed from: h */
    private int f124410h;

    /* JADX INFO: renamed from: i */
    private int f124411i;

    /* JADX INFO: renamed from: m */
    private boolean f124415m;

    /* JADX INFO: renamed from: n */
    private boolean f124416n;

    /* JADX INFO: renamed from: p */
    private long f124418p;

    /* JADX INFO: renamed from: q */
    private long f124419q;

    /* JADX INFO: renamed from: u */
    private String f124423u;

    /* JADX INFO: renamed from: v */
    private boolean f124424v;

    /* JADX INFO: renamed from: x */
    private String f124426x;

    /* JADX INFO: renamed from: y */
    private String f124427y;

    /* JADX INFO: renamed from: z */
    private int f124428z;

    /* JADX INFO: renamed from: j */
    private int f124412j = C16393a.f123058F;

    /* JADX INFO: renamed from: k */
    private int f124413k = 2;

    /* JADX INFO: renamed from: l */
    private int f124414l = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;

    /* JADX INFO: renamed from: o */
    private boolean f124417o = false;

    /* JADX INFO: renamed from: r */
    private boolean f124420r = false;

    /* JADX INFO: renamed from: s */
    private int f124421s = 0;

    /* JADX INFO: renamed from: t */
    private int f124422t = 0;

    /* JADX INFO: renamed from: w */
    private boolean f124425w = false;

    /* JADX INFO: renamed from: C */
    private String f124372C = "";

    /* JADX INFO: renamed from: F */
    private boolean f124375F = false;

    /* JADX INFO: renamed from: G */
    private boolean f124376G = false;

    /* JADX INFO: renamed from: H */
    private boolean f124377H = false;

    /* JADX INFO: renamed from: I */
    private C16769a f124378I = new C16769a();

    /* JADX INFO: renamed from: J */
    private C16773e f124379J = new C16773e();

    /* JADX INFO: renamed from: K */
    private C16774f f124380K = new C16774f();

    /* JADX INFO: renamed from: L */
    private C16771c f124381L = new C16771c();

    /* JADX INFO: renamed from: M */
    private C16772d f124382M = new C16772d();

    /* JADX INFO: renamed from: N */
    private int f124383N = 25000;

    /* JADX INFO: renamed from: R */
    private boolean f124387R = false;

    /* JADX INFO: renamed from: S */
    private boolean f124388S = false;

    /* JADX INFO: renamed from: T */
    private boolean f124389T = false;

    /* JADX INFO: renamed from: U */
    private boolean f124390U = false;

    /* JADX INFO: renamed from: V */
    private boolean f124391V = false;

    /* JADX INFO: renamed from: W */
    private boolean f124392W = false;

    /* JADX INFO: renamed from: X */
    private boolean f124393X = false;

    /* JADX INFO: renamed from: Y */
    private boolean f124394Y = false;

    /* JADX INFO: renamed from: ad */
    private int f124400ad = 0;

    /* JADX INFO: renamed from: ae */
    private JSONArray f124401ae = new JSONArray();

    public C16673e(boolean z2, int i3, String str, String str2, boolean z3) {
        this.f124407e = z2;
        this.f124428z = i3;
        this.f124426x = str;
        this.f124427y = str2;
        this.f124416n = z3;
    }

    /* JADX INFO: renamed from: A */
    public final int m113656A() {
        return this.f124404b;
    }

    /* JADX INFO: renamed from: B */
    public final String m113657B() {
        return this.f124370A;
    }

    /* JADX INFO: renamed from: C */
    public final String m113658C() {
        return this.f124371B;
    }

    /* JADX INFO: renamed from: D */
    public final C16769a m113659D() {
        return this.f124378I;
    }

    /* JADX INFO: renamed from: E */
    public final C16772d m113660E() {
        return this.f124382M;
    }

    /* JADX INFO: renamed from: F */
    public final C16773e m113661F() {
        return this.f124379J;
    }

    /* JADX INFO: renamed from: G */
    public final String m113662G() {
        return this.f124405c;
    }

    /* JADX INFO: renamed from: H */
    public final String m113663H() {
        return this.f124427y;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m113664I() {
        return this.f124407e;
    }

    /* JADX INFO: renamed from: J */
    public final String m113665J() {
        return this.f124426x;
    }

    /* JADX INFO: renamed from: K */
    public final RewardVideoListener m113666K() {
        return this.f124403ag;
    }

    /* JADX INFO: renamed from: L */
    public final int m113667L() {
        return this.f124409g;
    }

    /* JADX INFO: renamed from: M */
    public final int m113668M() {
        return this.f124407e ? 2 : 3;
    }

    /* JADX INFO: renamed from: N */
    public final int m113669N() {
        return this.f124408f;
    }

    /* JADX INFO: renamed from: O */
    public final int m113670O() {
        return this.f124413k;
    }

    /* JADX INFO: renamed from: P */
    public final int m113671P() {
        int i3 = this.f124383N;
        if (i3 <= 0) {
            return 25000;
        }
        return i3;
    }

    /* JADX INFO: renamed from: Q */
    public final int m113672Q() {
        return this.f124414l;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m113673R() {
        return this.f124416n;
    }

    /* JADX INFO: renamed from: S */
    public final MBridgeIds m113674S() {
        return this.f124384O;
    }

    /* JADX INFO: renamed from: T */
    public final long m113675T() {
        C16769a c16769a = this.f124378I;
        if (c16769a != null && c16769a.m114137b() != null && this.f124378I.m114137b().m113909p() > 0) {
            return this.f124378I.m114137b().m113909p();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17517a c17517aM114169a = this.f124380K.m114169a();
        return (c17517aM114169a == null ? 3600000L : c17517aM114169a.m115774f()) + jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: U */
    public final CampaignEx m113676U() {
        return this.f124406d;
    }

    /* JADX INFO: renamed from: V */
    public final String m113677V() {
        CampaignEx campaignEx = this.f124406d;
        return campaignEx == null ? "" : campaignEx.getRequestIdNotice();
    }

    /* JADX INFO: renamed from: W */
    public final C16674f m113678W() {
        return this.f124385P;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m113679X() {
        return this.f124387R;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m113680Y() {
        return this.f124388S;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m113681Z() {
        return this.f124390U;
    }

    /* JADX INFO: renamed from: a */
    public final HandlerThread m113682a() {
        return this.f124402af;
    }

    /* JADX INFO: renamed from: a */
    public final void m113683a(int i3) {
        this.f124408f = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113684a(int i3, int i4, int i5) {
        this.f124409g = i3;
        this.f124410h = i4;
        this.f124411i = i5;
    }

    /* JADX INFO: renamed from: a */
    public final void m113685a(long j3) {
        this.f124374E = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113686a(HandlerThread handlerThread) {
        this.f124402af = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    public final void m113687a(AdEvents adEvents) {
        this.f124397aa = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public final void m113688a(AdSession adSession) {
        this.f124395Z = adSession;
    }

    /* JADX INFO: renamed from: a */
    public final void m113689a(MediaEvents mediaEvents) {
        this.f124398ab = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public final void m113690a(CampaignEx campaignEx) {
        this.f124406d = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m113691a(RewardVideoListener rewardVideoListener) {
        this.f124403ag = rewardVideoListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m113692a(C16674f c16674f) {
        this.f124385P = c16674f;
    }

    /* JADX INFO: renamed from: a */
    public final void m113693a(C16769a c16769a) {
        this.f124378I = c16769a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113694a(C16774f c16774f) {
        this.f124380K = c16774f;
    }

    /* JADX INFO: renamed from: a */
    public final void m113695a(C16782c c16782c) {
        this.f124386Q = c16782c;
    }

    /* JADX INFO: renamed from: a */
    public final void m113696a(MBridgeIds mBridgeIds) {
        this.f124384O = mBridgeIds;
    }

    /* JADX INFO: renamed from: a */
    public final void m113697a(String str) {
        if (this.f124401ae == null) {
            this.f124401ae = new JSONArray();
        }
        this.f124401ae.put(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m113698a(boolean z2) {
        this.f124377H = z2;
    }

    /* JADX INFO: renamed from: aa */
    public final boolean m113699aa() {
        return this.f124391V;
    }

    /* JADX INFO: renamed from: ab */
    public final boolean m113700ab() {
        return this.f124392W;
    }

    /* JADX INFO: renamed from: ac */
    public final boolean m113701ac() {
        return this.f124393X;
    }

    /* JADX INFO: renamed from: ad */
    public final AdSession m113702ad() {
        return this.f124395Z;
    }

    /* JADX INFO: renamed from: ae */
    public final AdEvents m113703ae() {
        return this.f124397aa;
    }

    /* JADX INFO: renamed from: af */
    public final MediaEvents m113704af() {
        return this.f124398ab;
    }

    /* JADX INFO: renamed from: ag */
    public final boolean m113705ag() {
        return this.f124394Y;
    }

    /* JADX INFO: renamed from: ah */
    public final boolean m113706ah() {
        return this.f124389T;
    }

    /* JADX INFO: renamed from: ai */
    public final String m113707ai() {
        CampaignEx campaignEx = this.f124406d;
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return "904";
        }
        String strM112255e = this.f124406d.getRewardTemplateMode().m112255e();
        if (TextUtils.isEmpty(strM112255e)) {
            return "904";
        }
        if (this.f124406d.getAdSpaceT() == 2) {
            return "HALF_TEMPLATE";
        }
        boolean zM114221b = C16787c.m114221b(strM112255e);
        String strValueOf = String.valueOf(this.f124406d.getRewardTemplateMode().m112256f());
        return (!zM114221b && this.f124399ac) ? "WEB_TEMPLATE" : strValueOf;
    }

    /* JADX INFO: renamed from: aj */
    public final String m113708aj() {
        CampaignEx campaignEx = this.f124406d;
        if (campaignEx == null) {
            return "404";
        }
        boolean z2 = this.f124406d.isMraid() || !C16787c.m114221b(campaignEx.getendcard_url());
        long ecTemplateId = this.f124406d.getEcTemplateId();
        if (ecTemplateId == 0) {
            ecTemplateId = 404;
        }
        return (z2 && this.f124399ac) ? "WEB_EC" : String.valueOf(ecTemplateId);
    }

    /* JADX INFO: renamed from: ak */
    public final boolean m113709ak() {
        CampaignEx campaignEx = this.f124406d;
        return campaignEx != null && campaignEx.getPlayable_ads_without_video() == 2;
    }

    /* JADX INFO: renamed from: al */
    public final String m113710al() {
        CampaignEx campaignEx = this.f124406d;
        if (campaignEx == null) {
            return "ONLY_PLAYABLE";
        }
        boolean z2 = campaignEx.getPlayable_ads_without_video() == 2;
        boolean z3 = this.f124406d.getAdSpaceT() == 2;
        if (z2 && z3) {
            return "HALF_END_CARD";
        }
        return this.f124399ac ? "ONLY_PLAYABLE" : "404";
    }

    /* JADX INFO: renamed from: am */
    public final int m113711am() {
        int i3;
        int iM112251b;
        CampaignEx campaignEx;
        try {
            C16769a c16769a = this.f124378I;
            iM112251b = (c16769a == null || c16769a.m114133a() == null || this.f124378I.m114133a().isEmpty() || (campaignEx = this.f124378I.m114133a().get(0)) == null || campaignEx.getRewardTemplateMode() == null) ? 0 : campaignEx.getRewardTemplateMode().m112251b();
            if (iM112251b == 0) {
                try {
                    C16774f c16774f = this.f124380K;
                    if (c16774f != null && c16774f.m114171b() != null) {
                        iM112251b = this.f124380K.m114171b().m115826c();
                    }
                } catch (Exception e3) {
                    i3 = iM112251b;
                    e = e3;
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                    }
                    iM112251b = i3;
                }
            }
        } catch (Exception e4) {
            e = e4;
            i3 = 0;
        }
        if (iM112251b != 1) {
            return iM112251b != 2 ? -1 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public final String m113712b() {
        JSONArray jSONArray = this.f124401ae;
        return jSONArray == null ? "" : jSONArray.toString();
    }

    /* JADX INFO: renamed from: b */
    public final void m113713b(int i3) {
        this.f124412j = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113714b(long j3) {
        this.f124419q = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113715b(String str) {
        this.f124372C = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m113716b(boolean z2) {
        this.f124376G = z2;
    }

    /* JADX INFO: renamed from: c */
    public final C16782c m113717c() {
        return this.f124386Q;
    }

    /* JADX INFO: renamed from: c */
    public final void m113718c(int i3) {
        this.f124373D = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m113719c(long j3) {
        this.f124418p = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m113720c(String str) {
        this.f124423u = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m113721c(boolean z2) {
        this.f124375F = z2;
    }

    /* JADX INFO: renamed from: d */
    public final void m113722d(int i3) {
        this.f124404b = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m113723d(String str) {
        this.f124370A = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m113724d(boolean z2) {
        this.f124424v = z2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m113725d() {
        return this.f124377H;
    }

    /* JADX INFO: renamed from: e */
    public final void m113726e(int i3) {
        this.f124413k = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m113727e(String str) {
        this.f124371B = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m113728e(boolean z2) {
        this.f124420r = z2;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m113729e() {
        return this.f124376G;
    }

    /* JADX INFO: renamed from: f */
    public final void m113730f(int i3) {
        this.f124383N = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m113731f(String str) {
        this.f124405c = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m113732f(boolean z2) {
        this.f124417o = z2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m113733f() {
        return this.f124375F;
    }

    /* JADX INFO: renamed from: g */
    public final long m113734g() {
        return this.f124374E;
    }

    /* JADX INFO: renamed from: g */
    public final File m113735g(String str) {
        for (C16685a c16685a : this.f124378I.m114137b().m113914u()) {
            if (c16685a.m113846g().equals(str)) {
                return c16685a.m113843d().m113976g();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m113736g(int i3) {
        this.f124414l = i3;
    }

    /* JADX INFO: renamed from: g */
    public final void m113737g(boolean z2) {
        this.f124415m = z2;
    }

    /* JADX INFO: renamed from: h */
    public final int m113738h() {
        return this.f124428z;
    }

    /* JADX INFO: renamed from: h */
    public final void m113739h(boolean z2) {
        this.f124425w = z2;
    }

    /* JADX INFO: renamed from: i */
    public final String m113740i() {
        return this.f124372C;
    }

    /* JADX INFO: renamed from: i */
    public final void m113741i(boolean z2) {
        this.f124387R = z2;
    }

    /* JADX INFO: renamed from: j */
    public final void m113742j(boolean z2) {
        this.f124388S = z2;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m113743j() {
        return this.f124424v;
    }

    /* JADX INFO: renamed from: k */
    public final String m113744k() {
        return this.f124423u;
    }

    /* JADX INFO: renamed from: k */
    public final void m113745k(boolean z2) {
        this.f124390U = z2;
    }

    /* JADX INFO: renamed from: l */
    public final void m113746l() {
        this.f124421s++;
    }

    /* JADX INFO: renamed from: l */
    public final void m113747l(boolean z2) {
        this.f124391V = z2;
    }

    /* JADX INFO: renamed from: m */
    public final void m113748m() {
        this.f124422t++;
    }

    /* JADX INFO: renamed from: m */
    public final void m113749m(boolean z2) {
        this.f124392W = z2;
    }

    /* JADX INFO: renamed from: n */
    public final void m113750n(boolean z2) {
        this.f124393X = z2;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m113751n() {
        return this.f124420r;
    }

    /* JADX INFO: renamed from: o */
    public final long m113752o() {
        return this.f124419q;
    }

    /* JADX INFO: renamed from: o */
    public final void m113753o(boolean z2) {
        this.f124394Y = z2;
    }

    /* JADX INFO: renamed from: p */
    public final long m113754p() {
        return this.f124418p;
    }

    /* JADX INFO: renamed from: p */
    public final void m113755p(boolean z2) {
        this.f124399ac = z2;
    }

    /* JADX INFO: renamed from: q */
    public final void m113756q(boolean z2) {
        this.f124389T = z2;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m113757q() {
        return this.f124417o;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m113758r() {
        return this.f124415m;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m113759s() {
        return this.f124425w;
    }

    /* JADX INFO: renamed from: t */
    public final int m113760t() {
        return this.f124409g;
    }

    /* JADX INFO: renamed from: u */
    public final int m113761u() {
        return this.f124410h;
    }

    /* JADX INFO: renamed from: v */
    public final int m113762v() {
        return this.f124411i;
    }

    /* JADX INFO: renamed from: w */
    public final int m113763w() {
        return this.f124412j;
    }

    /* JADX INFO: renamed from: x */
    public final C16774f m113764x() {
        return this.f124380K;
    }

    /* JADX INFO: renamed from: y */
    public final int m113765y() {
        return this.f124373D;
    }

    /* JADX INFO: renamed from: z */
    public final C16771c m113766z() {
        return this.f124381L;
    }
}
