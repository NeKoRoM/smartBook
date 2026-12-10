package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N4 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23650N4 {

    /* JADX INFO: renamed from: a */
    public final C24626zb f163600a;

    public C23650N4() {
        this(C24235ka.m145367h().m145377i());
    }

    public C23650N4(C24626zb c24626zb) {
        this.f163600a = c24626zb;
    }

    /* JADX INFO: renamed from: a */
    public static C23769S4 m144402a(C23602L4 c23602l4) {
        return new C23769S4(new C23722Q4(c23602l4), c23602l4);
    }

    /* JADX INFO: renamed from: a */
    public final C24194im m144403a(C23602L4 c23602l4, C23401Cl c23401Cl) {
        C24194im c24194im = new C24194im(c23602l4, new C23948Zf(c23401Cl));
        C24626zb c24626zb = this.f163600a;
        synchronized (c24626zb) {
            c24626zb.f166062c.add(c24194im);
        }
        return c24194im;
    }
}
