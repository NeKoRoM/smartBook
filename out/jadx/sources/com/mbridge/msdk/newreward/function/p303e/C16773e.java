package com.mbridge.msdk.newreward.function.p303e;

import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.p288a.p290b.C16659d;
import com.mbridge.msdk.newreward.p288a.p290b.C16660e;
import com.mbridge.msdk.newreward.p288a.p290b.C16661f;
import com.mbridge.msdk.newreward.p288a.p290b.C16662g;
import com.mbridge.msdk.newreward.p288a.p290b.C16663h;
import com.mbridge.msdk.newreward.p288a.p290b.C16665j;
import com.mbridge.msdk.newreward.p288a.p290b.C16666k;
import com.mbridge.msdk.newreward.p288a.p290b.C16669n;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C16773e {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, b> f124910a = new HashMap<>();

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.e$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static class a implements InterfaceC16657b {

        /* JADX INFO: renamed from: a */
        private final C16686b f124911a;

        /* JADX INFO: renamed from: b */
        private final C16773e f124912b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC16657b f124913c;

        public a(C16686b c16686b, C16773e c16773e, InterfaceC16657b interfaceC16657b) {
            this.f124911a = c16686b;
            this.f124912b = c16773e;
            this.f124913c = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            C16686b c16686b = this.f124911a;
            InterfaceC16657b interfaceC16657b = this.f124913c;
            if (!this.f124912b.f124910a.containsKey(c16686b.m113889f()) || this.f124912b.f124910a.get(c16686b.m113889f()) == null || ((b) this.f124912b.f124910a.get(c16686b.m113889f())).m114161a()) {
                if (!c16686b.m113918y()) {
                    if (this.f124912b.f124910a.containsKey(c16686b.m113889f()) && this.f124912b.f124910a.get(c16686b.m113889f()) != null) {
                        ((b) this.f124912b.f124910a.get(c16686b.m113889f())).m114160a(true);
                    }
                    interfaceC16657b.reqFailed(c16309b);
                    return;
                }
                if (this.f124912b.f124910a.containsKey(c16686b.m113889f()) && this.f124912b.f124910a.get(c16686b.m113889f()) != null) {
                    ((b) this.f124912b.f124910a.get(c16686b.m113889f())).m114162b(true);
                }
                C16768c.m114128a().m114130b().m114116a(c16686b.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g(), 3, this.f124911a);
                interfaceC16657b.reqSuccessful(c16686b);
            }
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            C16686b c16686b = this.f124911a;
            InterfaceC16657b interfaceC16657b = this.f124913c;
            if ((!this.f124912b.f124910a.containsKey(c16686b.m113889f()) || this.f124912b.f124910a.get(c16686b.m113889f()) == null || ((b) this.f124912b.f124910a.get(c16686b.m113889f())).m114161a()) && c16686b.m113918y()) {
                if (this.f124912b.f124910a.containsKey(c16686b.m113889f()) && this.f124912b.f124910a.get(c16686b.m113889f()) != null) {
                    ((b) this.f124912b.f124910a.get(c16686b.m113889f())).m114162b(true);
                }
                C16768c.m114128a().m114130b().m114116a(c16686b.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g(), 3, this.f124911a);
                interfaceC16657b.reqSuccessful(c16686b);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.e$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        private volatile boolean f124914a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f124915b;

        private b() {
            this.f124914a = false;
            this.f124915b = false;
        }

        /* JADX INFO: renamed from: a */
        public final void m114160a(boolean z2) {
            this.f124915b = z2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m114161a() {
            return (this.f124914a || this.f124915b) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public final void m114162b(boolean z2) {
            this.f124914a = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114159a(C16686b c16686b, InterfaceC16657b interfaceC16657b) {
        this.f124910a.put(c16686b.m113889f(), new b());
        a aVar = new a(c16686b, this, interfaceC16657b);
        try {
            new C16659d().mo113592a(c16686b, aVar);
        } catch (IOException e3) {
            aVar.reqFailed(new C16309b(880020, e3.getMessage()));
        }
        for (C16685a c16685a : c16686b.m113914u()) {
            a aVar2 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16669n().mo113592a(c16685a, aVar2);
            } catch (IOException e4) {
                aVar2.reqFailed(new C16309b(880020, e4.getMessage()));
            }
            a aVar3 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16660e().mo113592a(c16685a, aVar3);
            } catch (IOException e5) {
                aVar3.reqFailed(new C16309b(880020, e5.getMessage()));
            }
            a aVar4 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16661f().mo113592a(c16685a, aVar4);
            } catch (IOException e6) {
                aVar4.reqFailed(new C16309b(880020, e6.getMessage()));
            }
            a aVar5 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16663h().mo113592a(c16685a, aVar5);
            } catch (IOException e7) {
                aVar5.reqFailed(new C16309b(880020, e7.getMessage()));
            }
            a aVar6 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16665j().mo113592a(c16685a, aVar6);
            } catch (IOException e8) {
                aVar6.reqFailed(new C16309b(880000, e8.getMessage()));
            }
            a aVar7 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16662g().mo113592a(c16685a, aVar7);
            } catch (IOException e9) {
                aVar7.reqFailed(new C16309b(880000, e9.getMessage()));
            }
            a aVar8 = new a(c16686b, this, interfaceC16657b);
            try {
                new C16666k().mo113592a(c16685a, aVar8);
            } catch (IOException e10) {
                aVar8.reqFailed(new C16309b(880000, e10.getMessage()));
            }
        }
    }
}
