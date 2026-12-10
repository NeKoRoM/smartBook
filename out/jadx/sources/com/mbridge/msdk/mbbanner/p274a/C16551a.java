package com.mbridge.msdk.mbbanner.p274a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16502as;
import com.mbridge.msdk.mbbanner.common.p275a.C16552a;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c;
import com.mbridge.msdk.mbbanner.common.p277c.C16561a;
import com.mbridge.msdk.mbbanner.common.p277c.C16563c;
import com.mbridge.msdk.mbbanner.common.p278d.C16571a;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C16624a;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16183j;
import com.mbridge.msdk.p229c.C16184k;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.a.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C16551a {

    /* JADX INFO: renamed from: a */
    private static String f123789a = "BannerController";

    /* JADX INFO: renamed from: b */
    private String f123790b;

    /* JADX INFO: renamed from: c */
    private String f123791c;

    /* JADX INFO: renamed from: d */
    private String f123792d;

    /* JADX INFO: renamed from: e */
    private MBridgeIds f123793e;

    /* JADX INFO: renamed from: f */
    private boolean f123794f;

    /* JADX INFO: renamed from: g */
    private int f123795g;

    /* JADX INFO: renamed from: h */
    private MBBannerView f123796h;

    /* JADX INFO: renamed from: i */
    private int f123797i;

    /* JADX INFO: renamed from: j */
    private int f123798j;

    /* JADX INFO: renamed from: k */
    private int f123799k;

    /* JADX INFO: renamed from: m */
    private BannerAdListener f123801m;

    /* JADX INFO: renamed from: n */
    private CampaignUnit f123802n;

    /* JADX INFO: renamed from: o */
    private C16563c f123803o;

    /* JADX INFO: renamed from: p */
    private C16184k f123804p;

    /* JADX INFO: renamed from: q */
    private C16183j f123805q;

    /* JADX INFO: renamed from: r */
    private boolean f123806r;

    /* JADX INFO: renamed from: s */
    private boolean f123807s;

    /* JADX INFO: renamed from: t */
    private boolean f123808t;

    /* JADX INFO: renamed from: u */
    private boolean f123809u;

    /* JADX INFO: renamed from: v */
    private boolean f123810v;

    /* JADX INFO: renamed from: l */
    private int f123800l = -1;

    /* JADX INFO: renamed from: w */
    private InterfaceC16558c f123811w = new InterfaceC16558c() { // from class: com.mbridge.msdk.mbbanner.a.a.1
        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: a */
        public final void mo113261a() {
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.onClick(C16551a.this.f123793e);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: a */
        public final void mo113262a(C16309b c16309b) {
            C16551a.this.m113224a(c16309b);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: a */
        public final void mo113263a(CampaignEx campaignEx) {
            C16551a.this.m113258d();
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.onLogImpression(C16551a.this.f123793e);
            }
            try {
                C16456c c16456cM113400a = C16571a.m113400a(C16551a.this.f123790b, campaignEx.getLocalRequestId());
                c16456cM113400a.m112684a(campaignEx);
                c16456cM113400a.m112716i(campaignEx.isBidCampaign() ? "1" : "2");
                int i3 = 1;
                c16456cM113400a.m112711g(C16551a.this.f123803o != null ? C16551a.this.f123803o.m113371b() : 1);
                if (C16551a.this.f123799k != 0) {
                    i3 = 2;
                }
                c16456cM113400a.m112701d(i3);
                c16456cM113400a.m112705e(C16551a.this.f123799k);
                C16571a.m113402a("2000128", c16456cM113400a, null);
                C16571a.m113402a("2000130", c16456cM113400a, null);
            } catch (Exception e3) {
                C16489af.m112967b(C16551a.f123789a, e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: a */
        public final void mo113264a(List<CampaignEx> list) {
            C16489af.m112967b(C16551a.f123789a, "onShowSuccessed:");
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.onLoadSuccessed(C16551a.this.f123793e);
            }
            try {
                C16456c c16456cM113400a = C16571a.m113400a(C16551a.this.f123790b, list.get(0).getLocalRequestId());
                c16456cM113400a.m112694b(list);
                c16456cM113400a.m112711g(1);
                c16456cM113400a.m112708f(TextUtils.isEmpty(list.get(0).getBannerUrl()) ? 2 : 1);
                C16571a.m113402a("2000048", c16456cM113400a, null);
            } catch (Exception e3) {
                C16489af.m112967b(C16551a.f123789a, e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: b */
        public final void mo113265b() {
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.onLeaveApp(C16551a.this.f123793e);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: c */
        public final void mo113266c() {
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.showFullScreen(C16551a.this.f123793e);
                C16551a.this.f123810v = true;
                C16561a.m113299a().m113304a(2, C16551a.this.f123791c, C16551a.this.f123790b, null, null);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: d */
        public final void mo113267d() {
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.closeFullScreen(C16551a.this.f123793e);
                C16551a.this.f123810v = false;
                C16561a.m113299a().m113304a(3, C16551a.this.f123791c, C16551a.this.f123790b, new C16552a(C16551a.this.f123798j + "x" + C16551a.this.f123797i, C16551a.this.f123799k * 1000), C16551a.this.f123812x);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c
        /* JADX INFO: renamed from: e */
        public final void mo113268e() {
            if (C16551a.this.f123801m != null) {
                C16551a.this.f123801m.onCloseBanner(C16551a.this.f123793e);
            }
        }
    };

    /* JADX INFO: renamed from: x */
    private InterfaceC16557b f123812x = new InterfaceC16557b() { // from class: com.mbridge.msdk.mbbanner.a.a.2
        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b
        /* JADX INFO: renamed from: a */
        public final void mo113269a(C16309b c16309b) {
            C16551a.m113225a(C16551a.this, 2, c16309b);
            C16551a.this.m113228a(c16309b.m111961f(), c16309b);
            C16551a.this.m113258d();
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b
        /* JADX INFO: renamed from: a */
        public final void mo113270a(String str, int i3, boolean z2) {
            if (C16551a.this.f123796h != null) {
                C16551a.this.f123809u = true;
                C16551a.this.m113242i();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b
        /* JADX INFO: renamed from: a */
        public final void mo113271a(String str, CampaignUnit campaignUnit, boolean z2) {
            C16551a.this.f123802n = campaignUnit;
            C16551a.m113225a(C16551a.this, 1, (C16309b) null);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b
        /* JADX INFO: renamed from: b */
        public final void mo113272b(C16309b c16309b) {
            C16551a.this.m113228a(c16309b.m111961f(), c16309b);
            C16551a.this.m113258d();
        }
    };

    public C16551a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.f123796h = mBBannerView;
        if (bannerSize != null) {
            this.f123797i = bannerSize.getHeight();
            this.f123798j = bannerSize.getWidth();
        }
        this.f123790b = str2;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.f123791c = str;
        this.f123793e = new MBridgeIds(str, this.f123790b);
        String strM111997k = C16315c.m112030m().m111997k();
        String strM111980b = C16315c.m112030m().m111980b();
        if (this.f123805q == null) {
            this.f123805q = new C16183j();
        }
        this.f123805q.m111514a(C16315c.m112030m().m111984c(), strM111997k, strM111980b, this.f123790b);
        m113240h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113224a(C16309b c16309b) {
        m113228a(this.f123792d, c16309b);
        m113258d();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113225a(C16551a c16551a, int i3, C16309b c16309b) {
        try {
            C16456c c16456cM113400a = C16571a.m113400a(c16551a.f123790b, c16309b == null ? c16551a.f123802n.getLocalRequestId() : c16309b.m111961f());
            C16458e c16458e = new C16458e();
            c16458e.m112758a("result", Integer.valueOf(i3));
            CampaignUnit campaignUnit = c16551a.f123802n;
            if (campaignUnit != null && !campaignUnit.getAds().isEmpty()) {
                CampaignEx campaignEx = c16551a.f123802n.getAds().get(0);
                if (campaignEx != null) {
                    c16456cM113400a.m112708f(TextUtils.isEmpty(campaignEx.getBannerUrl()) ? 2 : 1);
                }
                c16456cM113400a.m112694b(c16551a.f123802n.getAds());
            }
            if (c16309b != null) {
                c16456cM113400a.m112683a(c16309b);
            }
            C16571a.m113402a("2000126", c16456cM113400a, c16458e);
        } catch (Exception e3) {
            C16489af.m112967b(f123789a, e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113228a(String str, C16309b c16309b) {
        CampaignUnit campaignUnit;
        String strM111952b = "";
        if (c16309b != null) {
            try {
                strM111952b = c16309b.m111952b();
                if (TextUtils.isEmpty(str)) {
                    str = c16309b.m111961f();
                }
            } catch (Throwable th) {
                C16489af.m112967b(f123789a, th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str) && (campaignUnit = this.f123802n) != null) {
            str = campaignUnit.getLocalRequestId();
        }
        C16456c c16456cM113400a = C16571a.m113400a(this.f123790b, str);
        CampaignUnit campaignUnit2 = this.f123802n;
        c16456cM113400a.m112694b(campaignUnit2 != null ? campaignUnit2.getAds() : null);
        c16456cM113400a.m112683a(c16309b);
        CampaignUnit campaignUnit3 = this.f123802n;
        if (campaignUnit3 != null && !campaignUnit3.getAds().isEmpty()) {
            c16456cM113400a.m112708f(TextUtils.isEmpty(this.f123802n.getAds().get(0).getBannerUrl()) ? 1 : 2);
        }
        c16456cM113400a.m112699c(true);
        C16571a.m113402a("2000047", c16456cM113400a, null);
        BannerAdListener bannerAdListener = this.f123801m;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.f123793e, strM111952b);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m113230b(int i3) {
        if (i3 <= 0) {
            return i3;
        }
        if (i3 < 10) {
            return 10;
        }
        if (i3 > 180) {
            return 180;
        }
        return i3;
    }

    /* JADX INFO: renamed from: h */
    private void m113240h() {
        C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f123790b);
        this.f123804p = c16184kM111494d;
        if (c16184kM111494d == null) {
            this.f123804p = C16184k.m111519d(this.f123790b);
        }
        if (this.f123800l == -1) {
            this.f123799k = m113230b(this.f123804p.m111457q());
        }
        if (this.f123795g == 0) {
            boolean z2 = this.f123804p.m111435f() == 1;
            this.f123794f = z2;
            C16563c c16563c = this.f123803o;
            if (c16563c != null) {
                c16563c.m113369a(z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m113242i() {
        if (this.f123808t || !this.f123809u) {
            return;
        }
        MBBannerView mBBannerView = this.f123796h;
        if (this.f123802n != null) {
            if (this.f123803o == null) {
                this.f123803o = new C16563c(mBBannerView, this.f123811w, this.f123791c, this.f123790b, this.f123794f, this.f123804p);
            }
            this.f123803o.m113368a(this.f123792d);
            this.f123803o.m113372b(this.f123806r);
            this.f123803o.m113373c(this.f123807s);
            this.f123803o.m113370a(this.f123794f, this.f123795g);
            this.f123803o.m113367a(this.f123802n);
        } else {
            m113224a(new C16309b(880043));
        }
        this.f123809u = false;
    }

    /* JADX INFO: renamed from: j */
    private void m113244j() {
        MBBannerView mBBannerView = this.f123796h;
        if (mBBannerView != null) {
            if (!this.f123806r || !this.f123807s || this.f123810v || C16502as.m113113a(mBBannerView, 1)) {
                C16561a.m113299a().m113304a(2, this.f123791c, this.f123790b, null, null);
            } else {
                C16561a.m113299a().m113304a(3, this.f123791c, this.f123790b, new C16552a(this.f123798j + "x" + this.f123797i, this.f123799k * 1000), this.f123812x);
            }
            if (this.f123806r) {
                return;
            }
            C16561a.m113299a().m113304a(4, this.f123791c, this.f123790b, null, null);
            C16561a.m113299a().m113305a(this.f123790b);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m113245k() {
        m113244j();
        C16563c c16563c = this.f123803o;
        if (c16563c != null) {
            c16563c.m113372b(this.f123806r);
            this.f123803o.m113373c(this.f123807s);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m113247a() {
        CampaignUnit campaignUnit = this.f123802n;
        return (campaignUnit == null || campaignUnit.getRequestId() == null) ? "" : this.f123802n.getRequestId();
    }

    /* JADX INFO: renamed from: a */
    public final void m113248a(int i3) {
        int iM113230b = m113230b(i3);
        this.f123800l = iM113230b;
        this.f123799k = iM113230b;
    }

    /* JADX INFO: renamed from: a */
    public final void m113249a(int i3, int i4, int i5, int i6) {
        C16563c c16563c = this.f123803o;
        if (c16563c != null) {
            c16563c.m113366a(i3, i4, i5, i6);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113250a(BannerAdListener bannerAdListener) {
        this.f123801m = bannerAdListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m113251a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.f123797i = bannerSize.getHeight();
            this.f123798j = bannerSize.getWidth();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113252a(String str, String str2) {
        boolean zM113543a;
        if (this.f123797i < 1 || this.f123798j < 1) {
            m113228a(str2, new C16309b(880037));
            return;
        }
        try {
            zM113543a = C16624a.m113543a(C16315c.m112030m().m111984c());
        } catch (Exception e3) {
            C16489af.m112967b(f123789a, e3.getMessage());
            zM113543a = false;
        }
        if (!zM113543a) {
            m113228a(str2, new C16309b(880029));
            return;
        }
        this.f123792d = str2;
        C16552a c16552a = new C16552a(this.f123798j + "x" + this.f123797i, this.f123799k * 1000);
        c16552a.m113274a(str);
        c16552a.m113277b(this.f123791c);
        c16552a.m113279c(str2);
        C16561a.m113299a().m113306a(this.f123791c, this.f123790b, c16552a, this.f123812x);
        C16561a.m113299a().m113304a(1, this.f123791c, this.f123790b, c16552a, this.f123812x);
    }

    /* JADX INFO: renamed from: a */
    public final void m113253a(boolean z2) {
        this.f123794f = z2;
        this.f123795g = z2 ? 1 : 2;
    }

    /* JADX INFO: renamed from: b */
    public final String m113254b() {
        CampaignUnit campaignUnit = this.f123802n;
        return campaignUnit != null ? C16402c.m112509a(campaignUnit.getAds()) : "";
    }

    /* JADX INFO: renamed from: b */
    public final void m113255b(boolean z2) {
        this.f123806r = z2;
        m113245k();
        m113242i();
    }

    /* JADX INFO: renamed from: c */
    public final void m113256c() {
        this.f123808t = true;
        if (this.f123801m != null) {
            this.f123801m = null;
        }
        if (this.f123812x != null) {
            this.f123812x = null;
        }
        if (this.f123811w != null) {
            this.f123811w = null;
        }
        if (this.f123796h != null) {
            this.f123796h = null;
        }
        C16561a.m113299a().m113304a(4, this.f123791c, this.f123790b, null, null);
        C16561a.m113299a().m113305a(this.f123790b);
        C16561a.m113299a().m113307b();
        C16563c c16563c = this.f123803o;
        if (c16563c != null) {
            c16563c.m113365a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m113257c(boolean z2) {
        this.f123807s = z2;
        m113245k();
    }

    /* JADX INFO: renamed from: d */
    public final void m113258d() {
        if (this.f123808t) {
            return;
        }
        m113244j();
        m113240h();
        C16552a c16552a = new C16552a(this.f123798j + "x" + this.f123797i, this.f123799k * 1000);
        c16552a.m113277b(this.f123791c);
        c16552a.m113275a(true);
        c16552a.m113279c(C16571a.m113401a(""));
        C16561a.m113299a().m113308b(this.f123791c, this.f123790b, c16552a, this.f123812x);
    }

    /* JADX INFO: renamed from: e */
    public final void m113259e() {
        C16561a.m113299a().m113304a(4, this.f123791c, this.f123790b, new C16552a(this.f123798j + "x" + this.f123797i, this.f123799k * 1000), this.f123812x);
    }

    /* JADX INFO: renamed from: f */
    public final void m113260f() {
        C16561a.m113299a().m113304a(3, this.f123791c, this.f123790b, new C16552a(this.f123798j + "x" + this.f123797i, this.f123799k * 1000), this.f123812x);
    }
}
