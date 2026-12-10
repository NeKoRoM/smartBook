package com.mbridge.msdk.newreward.function.p296c.p297a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16701f;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16702g;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16703h;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16705j;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16706k;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16707l;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16708m;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.newreward.function.p306h.C16787c;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.a.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C16685a {

    /* JADX INFO: renamed from: a */
    private final C16686b f124478a;

    /* JADX INFO: renamed from: b */
    private CampaignEx f124479b;

    /* JADX INFO: renamed from: c */
    private String f124480c;

    /* JADX INFO: renamed from: d */
    private String f124481d;

    /* JADX INFO: renamed from: e */
    private String f124482e;

    /* JADX INFO: renamed from: f */
    private AbstractC16699d<?> f124483f;

    /* JADX INFO: renamed from: g */
    private C16709n f124484g;

    /* JADX INFO: renamed from: h */
    private AbstractC16699d<?> f124485h;

    /* JADX INFO: renamed from: i */
    private C16707l f124486i;

    /* JADX INFO: renamed from: j */
    private C16703h f124487j;

    /* JADX INFO: renamed from: k */
    private C16708m f124488k;

    /* JADX INFO: renamed from: l */
    private boolean f124489l = false;

    /* JADX INFO: renamed from: m */
    private boolean f124490m = false;

    public C16685a(C16686b c16686b) {
        this.f124478a = c16686b;
    }

    /* JADX INFO: renamed from: a */
    public final C16708m m113834a() {
        CampaignEx.C16376c rewardTemplateMode;
        C16708m c16708m = this.f124488k;
        if (c16708m != null) {
            return c16708m;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null || (rewardTemplateMode = campaignEx.getRewardTemplateMode()) == null) {
            return null;
        }
        String strM112253c = rewardTemplateMode.m112253c();
        if (TextUtils.isEmpty(strM112253c)) {
            return null;
        }
        if (this.f124488k == null) {
            this.f124488k = new C16708m(this.f124478a, this, strM112253c);
        }
        return this.f124488k;
    }

    /* JADX INFO: renamed from: a */
    public final void m113835a(CampaignEx campaignEx) {
        this.f124479b = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m113836a(String str) {
        this.f124480c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m113837a(boolean z2) {
        this.f124489l = z2;
    }

    /* JADX INFO: renamed from: b */
    public final C16703h m113838b() {
        C16703h c16703h = this.f124487j;
        if (c16703h != null) {
            return c16703h;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getEndScreenUrl())) {
            return null;
        }
        if (this.f124487j == null) {
            this.f124487j = new C16703h(this.f124478a, this);
        }
        return this.f124487j;
    }

    /* JADX INFO: renamed from: b */
    public final void m113839b(String str) {
        this.f124481d = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m113840b(boolean z2) {
        this.f124490m = z2;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC16699d<?> m113841c() {
        AbstractC16699d<?> abstractC16699d = this.f124483f;
        if (abstractC16699d != null) {
            return abstractC16699d;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return null;
        }
        String strM112255e = campaignEx.getRewardTemplateMode().m112255e();
        if (TextUtils.isEmpty(strM112255e)) {
            return null;
        }
        if (this.f124483f == null) {
            if (C16787c.m114221b(strM112255e)) {
                this.f124483f = new C16702g(this.f124478a, this);
            } else {
                this.f124483f = new C16706k(this.f124478a, this);
            }
        }
        return this.f124483f;
    }

    /* JADX INFO: renamed from: c */
    public final void m113842c(String str) {
        this.f124482e = str;
    }

    /* JADX INFO: renamed from: d */
    public final C16709n m113843d() {
        C16709n c16709n = this.f124484g;
        if (c16709n != null) {
            return c16709n;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            return null;
        }
        if (this.f124484g == null) {
            this.f124484g = new C16709n(this.f124478a, this);
        }
        return this.f124484g;
    }

    /* JADX INFO: renamed from: e */
    public final C16707l m113844e() {
        C16707l c16707l = this.f124486i;
        if (c16707l != null) {
            return c16707l;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getMraid())) {
            return null;
        }
        if (this.f124486i == null) {
            this.f124486i = new C16707l(this.f124478a, this);
        }
        return this.f124486i;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC16699d<?> m113845f() {
        AbstractC16699d<?> abstractC16699d = this.f124485h;
        if (abstractC16699d != null) {
            return abstractC16699d;
        }
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx == null) {
            return null;
        }
        String str = campaignEx.getendcard_url();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f124485h == null) {
            if (!C16787c.m114221b(str) || C16494ak.m113084l(str)) {
                this.f124485h = new C16705j(this.f124478a, this);
            } else {
                this.f124485h = new C16701f(this.f124478a, this);
            }
        }
        return this.f124485h;
    }

    /* JADX INFO: renamed from: g */
    public final String m113846g() {
        return this.f124482e;
    }

    /* JADX INFO: renamed from: h */
    public final CampaignEx m113847h() {
        return this.f124479b;
    }

    /* JADX INFO: renamed from: i */
    public final C16686b m113848i() {
        return this.f124478a;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m113849j() {
        CampaignEx campaignEx = this.f124479b;
        if (campaignEx != null) {
            return campaignEx.isMraid();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m113850k() {
        return this.f124489l;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m113851l() {
        return this.f124490m;
    }
}
