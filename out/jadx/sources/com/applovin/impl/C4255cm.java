package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.cm */
/* JADX INFO: loaded from: classes4.dex */
public class C4255cm extends AbstractC4219bm {

    /* JADX INFO: renamed from: r */
    private final C4961a f53704r;

    /* JADX INFO: renamed from: s */
    private boolean f53705s;

    /* JADX INFO: renamed from: t */
    private boolean f53706t;

    /* JADX INFO: renamed from: com.applovin.impl.cm$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements C4347f1.a {
        a() {
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                if (C4255cm.this.f53704r.m51710M0()) {
                    C4255cm.this.f53704r.m51617b(C4255cm.this.f53704r.m51620l1().replaceFirst(C4255cm.this.f53704r.m51623o1(), uri.toString()));
                    C5030n c5030n = C4255cm.this.f60698c;
                    if (C5030n.m52216a()) {
                        C4255cm c4255cm = C4255cm.this;
                        c4255cm.f60698c.m52227a(c4255cm.f60697b, "Replaced video URL with cached video URI in HTML for web video ad");
                    }
                }
                C4255cm.this.f53704r.m51626s1();
                C4255cm.this.f53704r.m51618d(uri);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.cm$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements AbstractC4219bm.e {
        b() {
        }

        @Override // com.applovin.impl.AbstractC4219bm.e
        /* JADX INFO: renamed from: a */
        public void mo46693a(String str) {
            C4255cm.this.f53704r.m51617b(C4255cm.this.m46972d(str));
            C4255cm.this.f53704r.m51744b(true);
            C5030n c5030n = C4255cm.this.f60698c;
            if (C5030n.m52216a()) {
                C4255cm c4255cm = C4255cm.this;
                c4255cm.f60698c.m52227a(c4255cm.f60697b, "Finish caching non-video resources for ad #" + C4255cm.this.f53704r.getAdIdNumber());
            }
            C4255cm c4255cm2 = C4255cm.this;
            c4255cm2.f60698c.m52233f(c4255cm2.f60697b, "Ad updated with cachedHTML = " + C4255cm.this.f53704r.m51620l1());
        }
    }

    public C4255cm(C4961a c4961a, C5018j c5018j, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", c4961a, c5018j, appLovinAdLoadListener);
        this.f53704r = c4961a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m46972d(String str) {
        if (AbstractC5325yp.m54280h(C5018j.m51984m())) {
            str = AbstractC5325yp.m54260c(str);
        }
        return this.f53704r.isOpenMeasurementEnabled() ? this.f60696a.m52022V().m50688a(str) : str;
    }

    /* JADX INFO: renamed from: m */
    private void m46973m() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching HTML resources...");
        }
        this.f53704r.m51617b(m46972d(m46674a(m46673a(this.f53704r.m51620l1(), this.f53704r.m51621m1(), this.f53704r.m51627t1(), this.f53704r.m51731Y(), this.f53704r.m51628u1()), this.f53704r.m51731Y(), this.f53704r)));
        this.f53704r.m51744b(true);
        m46678a(this.f53704r);
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finish caching non-video resources for ad #" + this.f53704r.getAdIdNumber());
        }
        this.f60698c.m52233f(this.f60697b, "Ad updated with cachedHTML = " + this.f53704r.m51620l1());
    }

    /* JADX INFO: renamed from: n */
    private void m46974n() {
        Uri uriM46682c;
        if (m46690l() || (uriM46682c = m46682c(this.f53704r.m51624q1())) == null) {
            return;
        }
        if (this.f53704r.m51710M0()) {
            this.f53704r.m51617b(this.f53704r.m51620l1().replaceFirst(this.f53704r.m51623o1(), uriM46682c.toString()));
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Replaced video URL with cached video URI in HTML for web video ad");
            }
        }
        this.f53704r.m51626s1();
        this.f53704r.m51618d(uriM46682c);
    }

    /* JADX INFO: renamed from: o */
    private C4310e1 m46975o() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching HTML resources...");
        }
        return m46670a(this.f53704r.m51620l1(), this.f53704r.m51731Y(), new b());
    }

    /* JADX INFO: renamed from: p */
    private C4347f1 m46976p() {
        return m46680b(this.f53704r.m51624q1(), new a());
    }

    /* JADX INFO: renamed from: b */
    public void m46977b(boolean z2) {
        this.f53706t = z2;
    }

    /* JADX INFO: renamed from: c */
    public void m46978c(boolean z2) {
        this.f53705s = z2;
    }

    @Override // com.applovin.impl.AbstractC4219bm, java.lang.Runnable
    public void run() {
        super.run();
        boolean zMo46254K0 = this.f53704r.mo46254K0();
        boolean z2 = this.f53706t;
        if (zMo46254K0 || z2) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Begin caching for streaming ad #" + this.f53704r.getAdIdNumber() + "...");
            }
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58780I0)).booleanValue()) {
                if (!AbstractC5340z3.m54352f()) {
                    m46675a(m46685e());
                }
                ArrayList arrayList = new ArrayList();
                if (!zMo46254K0) {
                    mo46686f();
                    C4310e1 c4310e1M46975o = m46975o();
                    if (c4310e1M46975o != null) {
                        arrayList.add(c4310e1M46975o);
                    }
                } else if (this.f53705s) {
                    mo46686f();
                    C4310e1 c4310e1M46975o2 = m46975o();
                    if (c4310e1M46975o2 != null) {
                        arrayList.add(c4310e1M46975o2);
                    }
                    C4347f1 c4347f1M46976p = m46976p();
                    if (c4347f1M46976p != null) {
                        arrayList.add(c4347f1M46976p);
                    }
                } else {
                    C4310e1 c4310e1M46975o3 = m46975o();
                    if (c4310e1M46975o3 != null) {
                        m46675a(Arrays.asList(c4310e1M46975o3));
                    }
                    mo46686f();
                    C4347f1 c4347f1M46976p2 = m46976p();
                    if (c4347f1M46976p2 != null) {
                        arrayList.add(c4347f1M46976p2);
                    }
                }
                m46675a(arrayList);
                mo46686f();
            } else {
                m46688j();
                if (zMo46254K0) {
                    if (this.f53705s) {
                        mo46686f();
                    }
                    m46973m();
                    if (!this.f53705s) {
                        mo46686f();
                    }
                    m46974n();
                } else {
                    mo46686f();
                    m46973m();
                }
            }
        } else {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Begin processing for non-streaming ad #" + this.f53704r.getAdIdNumber() + "...");
            }
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58780I0)).booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                if (!AbstractC5340z3.m54352f()) {
                    arrayList2.addAll(m46685e());
                }
                C4310e1 c4310e1M46975o4 = m46975o();
                if (c4310e1M46975o4 != null) {
                    arrayList2.add(c4310e1M46975o4);
                }
                C4347f1 c4347f1M46976p3 = m46976p();
                if (c4347f1M46976p3 != null) {
                    arrayList2.add(c4347f1M46976p3);
                }
                m46675a(arrayList2);
                mo46686f();
            } else {
                m46688j();
                m46973m();
                m46974n();
                mo46686f();
            }
        }
        m46689k();
    }
}
