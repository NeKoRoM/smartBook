package com.applovin.impl.mediation;

import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.C4434he;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.mediation.b */
/* JADX INFO: loaded from: classes.dex */
public class C4660b implements C4625a.a, C4663c.a {

    /* JADX INFO: renamed from: a */
    private final C5018j f56488a;

    /* JADX INFO: renamed from: b */
    private final C4625a f56489b;

    /* JADX INFO: renamed from: c */
    private final C4663c f56490c;

    public C4660b(C5018j c5018j) {
        this.f56488a = c5018j;
        this.f56489b = new C4625a(c5018j);
        this.f56490c = new C4663c(c5018j, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m49915c(C4434he c4434he) {
        C4680g c4680gM47966A;
        if (c4434he == null || (c4680gM47966A = c4434he.m47966A()) == null || !c4434he.m48007w().compareAndSet(false, true)) {
            return;
        }
        AbstractC4358fc.m47921e(c4680gM47966A.m50076c(), c4434he);
    }

    /* JADX INFO: renamed from: a */
    public void m49917a() {
        this.f56490c.m49922a();
        this.f56489b.m49801a();
    }

    @Override // com.applovin.impl.mediation.C4663c.a
    /* JADX INFO: renamed from: a */
    public void mo49918a(C4434he c4434he) {
        m49915c(c4434he);
    }

    @Override // com.applovin.impl.mediation.C4625a.a
    /* JADX INFO: renamed from: b */
    public void mo49804b(final C4434he c4434he) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f56731b.m49915c(c4434he);
            }
        }, c4434he.m48519i0());
    }

    /* JADX INFO: renamed from: e */
    public void m49919e(C4434he c4434he) {
        long jM48520j0 = c4434he.m48520j0();
        if (jM48520j0 >= 0) {
            this.f56490c.m49923a(c4434he, jM48520j0);
        }
        boolean z2 = Boolean.parseBoolean(this.f56488a.m52058f0().getExtraParameters().get("should_schedule_ad_hidden_on_ad_destroy"));
        if (c4434he.m48529s0() || c4434he.m48530t0() || z2) {
            this.f56489b.m49803a(z2);
            this.f56489b.m49802a(c4434he, this);
        }
    }
}
