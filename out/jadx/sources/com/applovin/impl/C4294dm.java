package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.dm */
/* JADX INFO: loaded from: classes4.dex */
class C4294dm extends AbstractC4219bm {

    /* JADX INFO: renamed from: r */
    private final C4186aq f54005r;

    /* JADX INFO: renamed from: com.applovin.impl.dm$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements C4347f1.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4483iq f54006a;

        a(C4483iq c4483iq) {
            this.f54006a = c4483iq;
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                this.f54006a.m48869a(uri);
                C4294dm.this.f54005r.m51744b(true);
                return;
            }
            C5030n c5030n = C4294dm.this.f60698c;
            if (C5030n.m52216a()) {
                C4294dm c4294dm = C4294dm.this;
                c4294dm.f60698c.m52230b(c4294dm.f60697b, "Failed to cache static companion ad");
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dm$b */
    /* JADX INFO: loaded from: classes3.dex */
    class b implements AbstractC4219bm.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4483iq f54008a;

        b(C4483iq c4483iq) {
            this.f54008a = c4483iq;
        }

        @Override // com.applovin.impl.AbstractC4219bm.e
        /* JADX INFO: renamed from: a */
        public void mo46693a(String str) {
            this.f54008a.m48870a(str);
            C4294dm.this.f54005r.m51744b(true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dm$c */
    class c implements AbstractC4219bm.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4483iq f54010a;

        c(C4483iq c4483iq) {
            this.f54010a = c4483iq;
        }

        @Override // com.applovin.impl.AbstractC4219bm.e
        /* JADX INFO: renamed from: a */
        public void mo46693a(String str) {
            this.f54010a.m48870a(str);
            C4294dm.this.f54005r.m51744b(true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dm$d */
    /* JADX INFO: loaded from: classes2.dex */
    class d implements C4347f1.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4805oq f54012a;

        d(C4805oq c4805oq) {
            this.f54012a = c4805oq;
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                C5030n c5030n = C4294dm.this.f60698c;
                if (C5030n.m52216a()) {
                    C4294dm c4294dm = C4294dm.this;
                    c4294dm.f60698c.m52227a(c4294dm.f60697b, "Video file successfully cached into: " + uri);
                }
                this.f54012a.m50611a(uri);
                return;
            }
            C5030n c5030n2 = C4294dm.this.f60698c;
            if (C5030n.m52216a()) {
                C4294dm c4294dm2 = C4294dm.this;
                c4294dm2.f60698c.m52230b(c4294dm2.f60697b, "Failed to cache video file: " + this.f54012a);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dm$e */
    class e implements AbstractC4219bm.e {
        e() {
        }

        @Override // com.applovin.impl.AbstractC4219bm.e
        /* JADX INFO: renamed from: a */
        public void mo46693a(String str) {
            if (C4294dm.this.f54005r.isOpenMeasurementEnabled()) {
                str = C4294dm.this.f60696a.m52022V().m50688a(str);
            }
            C4294dm.this.f54005r.m46260b(str);
            C5030n c5030n = C4294dm.this.f60698c;
            if (C5030n.m52216a()) {
                C4294dm c4294dm = C4294dm.this;
                c4294dm.f60698c.m52227a(c4294dm.f60697b, "Finish caching HTML template " + C4294dm.this.f54005r.m46265n1() + " for ad #" + C4294dm.this.f54005r.getAdIdNumber());
            }
        }
    }

    public C4294dm(C4186aq c4186aq, C5018j c5018j, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", c4186aq, c5018j, appLovinAdLoadListener);
        this.f54005r = c4186aq;
    }

    /* JADX INFO: renamed from: d */
    private String m47357d(String str) {
        for (String str2 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f60696a.m52027a(C5097sj.f58896Y4)), 1)) {
            if (!TextUtils.isEmpty(str2)) {
                Uri uriM46669a = m46669a(str2, Collections.emptyList(), false);
                if (uriM46669a != null) {
                    str = str.replace(str2, uriM46669a.toString());
                    this.f53425h.m51737a(uriM46669a);
                    this.f53426i.m52818d();
                } else {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52230b(this.f60697b, "Failed to cache JavaScript resource: " + str2);
                    }
                    this.f53426i.m52817c();
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: m */
    private void m47358m() {
        if (m46690l()) {
            return;
        }
        if (!this.f54005r.m46246A1()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Companion ad caching disabled. Skipping...");
                return;
            }
            return;
        }
        C4298dq c4298dqM46264l1 = this.f54005r.m46264l1();
        if (c4298dqM46264l1 == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        C4483iq c4483iqM47391e = c4298dqM46264l1.m47391e();
        if (c4483iqM47391e == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Failed to retrieve non-video resources from companion ad. Skipping...");
                return;
            }
            return;
        }
        Uri uriM48872c = c4483iqM47391e.m48872c();
        String string = uriM48872c != null ? uriM48872c.toString() : "";
        String strM48871b = c4483iqM47391e.m48871b();
        if (!URLUtil.isValidUrl(string) && !StringUtils.isValidString(strM48871b)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52234k(this.f60697b, "Companion ad does not have any resources attached. Skipping...");
                return;
            }
            return;
        }
        if (c4483iqM47391e.m48873d() == C4483iq.a.STATIC) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Caching static companion ad at " + string + "...");
            }
            Uri uriM46669a = m46669a(string, Collections.emptyList(), false);
            if (uriM46669a != null) {
                c4483iqM47391e.m48869a(uriM46669a);
                this.f54005r.m51744b(true);
                return;
            } else {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Failed to cache static companion ad");
                    return;
                }
                return;
            }
        }
        if (c4483iqM47391e.m48873d() != C4483iq.a.HTML) {
            if (c4483iqM47391e.m48873d() == C4483iq.a.IFRAME && C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Skip caching of iFrame resource...");
                return;
            }
            return;
        }
        if (!StringUtils.isValidString(string)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Caching provided HTML for companion ad. No fetch required. HTML: " + strM48871b);
            }
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58882W4)).booleanValue()) {
                strM48871b = m47357d(strM48871b);
            }
            c4483iqM47391e.m48870a(m46674a(strM48871b, Collections.emptyList(), this.f54005r));
            this.f54005r.m51744b(true);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Begin caching HTML companion ad. Fetching from " + string + "...");
        }
        String strM46684d = m46684d(string, null, false);
        if (StringUtils.isValidString(strM46684d)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "HTML fetched. Caching HTML now...");
            }
            c4483iqM47391e.m48870a(m46674a(strM46684d, Collections.emptyList(), this.f54005r));
            this.f54005r.m51744b(true);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to load companion ad resources from " + string);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m47359n() {
        String strM46265n1;
        if (m46690l() || !AbstractC4731mq.m50177a(this.f54005r)) {
            return;
        }
        if (this.f54005r.m46266o1() != null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Begin caching HTML template. Fetching from " + this.f54005r.m46266o1() + "...");
            }
            strM46265n1 = m46681b(this.f54005r.m46266o1().toString(), this.f54005r.m51731Y(), true);
        } else {
            strM46265n1 = this.f54005r.m46265n1();
        }
        if (!StringUtils.isValidString(strM46265n1)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Unable to load HTML template");
                return;
            }
            return;
        }
        String strM46674a = m46674a(strM46265n1, this.f54005r.m51731Y(), this.f53425h);
        if (this.f54005r.isOpenMeasurementEnabled()) {
            strM46674a = this.f60696a.m52022V().m50688a(strM46674a);
        }
        this.f54005r.m46260b(strM46674a);
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finish caching HTML template " + this.f54005r.m46265n1() + " for ad #" + this.f54005r.getAdIdNumber());
        }
    }

    /* JADX INFO: renamed from: o */
    private void m47360o() {
        C4805oq c4805oqM46273w1;
        Uri uriM50615e;
        if (m46690l()) {
            return;
        }
        if (!this.f54005r.m46247B1()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Video caching disabled. Skipping...");
                return;
            }
            return;
        }
        if (this.f54005r.m46272v1() == null || (c4805oqM46273w1 = this.f54005r.m46273w1()) == null || (uriM50615e = c4805oqM46273w1.m50615e()) == null) {
            return;
        }
        Uri uriM46683c = m46683c(uriM50615e.toString(), Collections.emptyList(), false);
        if (uriM46683c != null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Video file successfully cached into: " + uriM46683c);
            }
            c4805oqM46273w1.m50611a(uriM46683c);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Failed to cache video file: " + c4805oqM46273w1);
        }
    }

    /* JADX INFO: renamed from: p */
    private AbstractCallableC4273d1 m47361p() {
        if (!this.f54005r.m46246A1()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Companion ad caching disabled. Skipping...");
            }
            return null;
        }
        C4298dq c4298dqM46264l1 = this.f54005r.m46264l1();
        if (c4298dqM46264l1 == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "No companion ad provided. Skipping...");
            }
            return null;
        }
        C4483iq c4483iqM47391e = c4298dqM46264l1.m47391e();
        if (c4483iqM47391e == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Failed to retrieve non-video resources from companion ad. Skipping...");
            }
            return null;
        }
        Uri uriM48872c = c4483iqM47391e.m48872c();
        String string = uriM48872c != null ? uriM48872c.toString() : "";
        String strM48871b = c4483iqM47391e.m48871b();
        if (URLUtil.isValidUrl(string) || StringUtils.isValidString(strM48871b)) {
            if (c4483iqM47391e.m48873d() == C4483iq.a.STATIC) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Caching static companion ad at " + string + "...");
                }
                return new C4347f1(string, this.f54005r, Collections.emptyList(), false, this.f53426i, this.f60696a, new a(c4483iqM47391e));
            }
            if (c4483iqM47391e.m48873d() == C4483iq.a.HTML) {
                if (!StringUtils.isValidString(string)) {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Caching provided HTML for companion ad. No fetch required. HTML: " + strM48871b);
                    }
                    return m46670a(strM48871b, Collections.emptyList(), new c(c4483iqM47391e));
                }
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Begin caching HTML companion ad. Fetching from " + string + "...");
                }
                String strM46684d = m46684d(string, null, false);
                if (StringUtils.isValidString(strM46684d)) {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "HTML fetched. Caching HTML now...");
                    }
                    return m46670a(strM46684d, Collections.emptyList(), new b(c4483iqM47391e));
                }
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Unable to load companion ad resources from " + string);
                }
            } else if (c4483iqM47391e.m48873d() == C4483iq.a.IFRAME && C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Skip caching of iFrame resource...");
            }
        } else if (C5030n.m52216a()) {
            this.f60698c.m52234k(this.f60697b, "Companion ad does not have any resources attached. Skipping...");
        }
        return null;
    }

    @Override // com.applovin.impl.AbstractC4219bm
    /* JADX INFO: renamed from: a */
    void mo46676a(int i3) {
        this.f54005r.getAdEventTracker().m49566f();
        super.mo46676a(i3);
    }

    @Override // com.applovin.impl.AbstractC4219bm
    /* JADX INFO: renamed from: f */
    void mo46686f() {
        this.f54005r.getAdEventTracker().mo49568h();
        super.mo46686f();
    }

    /* JADX INFO: renamed from: q */
    protected C4310e1 m47362q() {
        if (!TextUtils.isEmpty(this.f54005r.m46265n1())) {
            return m46670a(this.f54005r.m46265n1(), this.f54005r.m51731Y(), new e());
        }
        if (!C5030n.m52216a()) {
            return null;
        }
        this.f60698c.m52227a(this.f60697b, "Unable to load HTML template");
        return null;
    }

    /* JADX INFO: renamed from: r */
    protected C4347f1 m47363r() {
        C4805oq c4805oqM46273w1;
        Uri uriM50615e;
        if (!this.f54005r.m46247B1()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.f54005r.m46272v1() == null || (c4805oqM46273w1 = this.f54005r.m46273w1()) == null || (uriM50615e = c4805oqM46273w1.m50615e()) == null) {
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching video file " + c4805oqM46273w1 + " creative...");
        }
        return m46672a(uriM50615e.toString(), Collections.emptyList(), false, (C4347f1.a) new d(c4805oqM46273w1));
    }

    @Override // com.applovin.impl.AbstractC4219bm, java.lang.Runnable
    public void run() {
        super.run();
        boolean zMo46254K0 = this.f54005r.mo46254K0();
        if (C5030n.m52216a()) {
            C5030n c5030n = this.f60698c;
            String str = this.f60697b;
            StringBuilder sb = new StringBuilder();
            sb.append("Begin caching for VAST ");
            sb.append(zMo46254K0 ? "streaming " : "");
            sb.append("ad #");
            sb.append(this.f53425h.getAdIdNumber());
            sb.append("...");
            c5030n.m52227a(str, sb.toString());
        }
        if (zMo46254K0) {
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58780I0)).booleanValue()) {
                if (!AbstractC5340z3.m54352f()) {
                    m46675a(m46685e());
                }
                if (this.f54005r.m46275y1()) {
                    mo46686f();
                    ArrayList arrayList = new ArrayList();
                    AbstractCallableC4273d1 abstractCallableC4273d1M47361p = m47361p();
                    if (abstractCallableC4273d1M47361p != null) {
                        arrayList.add(abstractCallableC4273d1M47361p);
                    }
                    C4310e1 c4310e1M47362q = m47362q();
                    if (c4310e1M47362q != null) {
                        arrayList.add(c4310e1M47362q);
                    }
                    C4347f1 c4347f1M47363r = m47363r();
                    if (c4347f1M47363r != null) {
                        arrayList.add(c4347f1M47363r);
                    }
                    m46675a(arrayList);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    if (this.f54005r.m46267p1() == C4186aq.c.COMPANION_AD) {
                        AbstractCallableC4273d1 abstractCallableC4273d1M47361p2 = m47361p();
                        if (abstractCallableC4273d1M47361p2 != null) {
                            arrayList2.add(abstractCallableC4273d1M47361p2);
                        }
                        C4310e1 c4310e1M47362q2 = m47362q();
                        if (c4310e1M47362q2 != null) {
                            arrayList2.add(c4310e1M47362q2);
                        }
                        m46675a(arrayList2);
                        mo46686f();
                        C4347f1 c4347f1M47363r2 = m47363r();
                        if (c4347f1M47363r2 != null) {
                            arrayList3.add(c4347f1M47363r2);
                        }
                        m46675a(arrayList3);
                    } else {
                        C4347f1 c4347f1M47363r3 = m47363r();
                        if (c4347f1M47363r3 != null) {
                            arrayList2.add(c4347f1M47363r3);
                        }
                        m46675a(arrayList2);
                        mo46686f();
                        AbstractCallableC4273d1 abstractCallableC4273d1M47361p3 = m47361p();
                        if (abstractCallableC4273d1M47361p3 != null) {
                            arrayList3.add(abstractCallableC4273d1M47361p3);
                        }
                        C4310e1 c4310e1M47362q3 = m47362q();
                        if (c4310e1M47362q3 != null) {
                            arrayList3.add(c4310e1M47362q3);
                        }
                        m46675a(arrayList3);
                    }
                }
            } else {
                m46688j();
                if (this.f54005r.m46275y1()) {
                    mo46686f();
                }
                C4186aq.c cVarM46267p1 = this.f54005r.m46267p1();
                C4186aq.c cVar = C4186aq.c.COMPANION_AD;
                if (cVarM46267p1 == cVar) {
                    m47358m();
                    m47359n();
                    m46678a(this.f54005r);
                } else {
                    m47360o();
                }
                if (!this.f54005r.m46275y1()) {
                    mo46686f();
                }
                if (this.f54005r.m46267p1() == cVar) {
                    m47360o();
                } else {
                    m47358m();
                    m47359n();
                    m46678a(this.f54005r);
                }
            }
        } else if (((Boolean) this.f60696a.m52027a(C5097sj.f58780I0)).booleanValue()) {
            ArrayList arrayList4 = new ArrayList();
            if (!AbstractC5340z3.m54352f()) {
                arrayList4.addAll(m46685e());
            }
            AbstractCallableC4273d1 abstractCallableC4273d1M47361p4 = m47361p();
            if (abstractCallableC4273d1M47361p4 != null) {
                arrayList4.add(abstractCallableC4273d1M47361p4);
            }
            C4347f1 c4347f1M47363r4 = m47363r();
            if (c4347f1M47363r4 != null) {
                arrayList4.add(c4347f1M47363r4);
            }
            C4310e1 c4310e1M47362q4 = m47362q();
            if (c4310e1M47362q4 != null) {
                arrayList4.add(c4310e1M47362q4);
            }
            m46675a(arrayList4);
            mo46686f();
        } else {
            m46688j();
            m47358m();
            m47360o();
            m47359n();
            m46678a(this.f54005r);
            mo46686f();
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finished caching VAST ad #" + this.f54005r.getAdIdNumber());
        }
        this.f54005r.m46276z1();
        m46689k();
    }
}
