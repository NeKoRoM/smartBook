package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zj */
/* JADX INFO: loaded from: classes4.dex */
public final class C23952Zj {

    /* JADX INFO: renamed from: a */
    public final C24354p f164307a;

    /* JADX INFO: renamed from: b */
    public final C24438s5 f164308b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24302n f164309c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC24302n f164310d;

    /* JADX INFO: renamed from: e */
    public final C24406r f164311e;

    /* JADX INFO: renamed from: f */
    public final C24250l f164312f;

    /* JADX INFO: renamed from: g */
    public boolean f164313g;

    public C23952Zj(C24354p c24354p, C24250l c24250l) {
        this(c24354p, c24250l, new C24438s5(), new C24406r());
    }

    public C23952Zj(C24354p c24354p, C24250l c24250l, C24438s5 c24438s5, C24406r c24406r) {
        this.f164313g = false;
        this.f164307a = c24354p;
        this.f164312f = c24250l;
        this.f164308b = c24438s5;
        this.f164311e = c24406r;
        this.f164309c = new InterfaceC24302n() { // from class: io.appmetrica.analytics.impl.oo
            @Override // io.appmetrica.analytics.impl.InterfaceC24302n
            /* JADX INFO: renamed from: a */
            public final void mo144576a(Activity activity, EnumC24276m enumC24276m) {
                this.f165497a.m144843a(activity, enumC24276m);
            }
        };
        this.f164310d = new InterfaceC24302n() { // from class: io.appmetrica.analytics.impl.po
            @Override // io.appmetrica.analytics.impl.InterfaceC24302n
            /* JADX INFO: renamed from: a */
            public final void mo144576a(Activity activity, EnumC24276m enumC24276m) {
                this.f165540a.m144845b(activity, enumC24276m);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final synchronized EnumC24328o m144841a() {
        try {
            if (!this.f164313g) {
                this.f164307a.m145648a(this.f164309c, EnumC24276m.RESUMED);
                this.f164307a.m145648a(this.f164310d, EnumC24276m.PAUSED);
                this.f164313g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164307a.f165499b;
    }

    /* JADX INFO: renamed from: a */
    public final void m144842a(Activity activity, C23872Wb c23872Wb) {
        if (this.f164311e.m145741a(activity, EnumC24380q.RESUMED)) {
            c23872Wb.mo144152a(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144843a(final Activity activity, EnumC24276m enumC24276m) {
        synchronized (this) {
            try {
                if (this.f164313g) {
                    C24438s5 c24438s5 = this.f164308b;
                    InterfaceC24524vd interfaceC24524vd = new InterfaceC24524vd() { // from class: io.appmetrica.analytics.impl.qo
                        @Override // io.appmetrica.analytics.impl.InterfaceC24524vd
                        public final void consume(Object obj) {
                            this.f165610a.m144842a(activity, (C23872Wb) obj);
                        }
                    };
                    c24438s5.getClass();
                    C24385q4.m145682i().f165552c.m145160a().execute(new RunnableC24412r5(c24438s5, interfaceC24524vd));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144844b(Activity activity, C23872Wb c23872Wb) {
        if (this.f164311e.m145741a(activity, EnumC24380q.PAUSED)) {
            c23872Wb.mo144158b(activity);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144845b(final Activity activity, EnumC24276m enumC24276m) {
        synchronized (this) {
            try {
                if (this.f164313g) {
                    C24438s5 c24438s5 = this.f164308b;
                    InterfaceC24524vd interfaceC24524vd = new InterfaceC24524vd() { // from class: io.appmetrica.analytics.impl.ro
                        @Override // io.appmetrica.analytics.impl.InterfaceC24524vd
                        public final void consume(Object obj) {
                            this.f165659a.m144844b(activity, (C23872Wb) obj);
                        }
                    };
                    c24438s5.getClass();
                    C24385q4.m145682i().f165552c.m145160a().execute(new RunnableC24412r5(c24438s5, interfaceC24524vd));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
