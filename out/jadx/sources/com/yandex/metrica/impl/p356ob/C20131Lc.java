package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lc */
/* JADX INFO: loaded from: classes6.dex */
public class C20131Lc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20053I9 f145581a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20779kd f145582b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20206Oc f145583c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20056Ic f145584d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20006Gc f145585e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20106Kc f145586f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lc$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements InterfaceC20206Oc {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20206Oc
        /* JADX INFO: renamed from: a */
        public long mo130706a() {
            return C20131Lc.this.f145581a.m130489b(0L);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20206Oc
        /* JADX INFO: renamed from: a */
        public void mo130707a(long j3) {
            C20131Lc.this.f145581a.m130503g(j3);
        }
    }

    public C20131Lc(@NonNull C20779kd c20779kd, @NonNull C20053I9 c20053i9, @NonNull C21130xd c21130xd) {
        this.f145582b = c20779kd;
        this.f145581a = c20053i9;
        InterfaceC20206Oc interfaceC20206OcM130704b = m130704b();
        this.f145583c = interfaceC20206OcM130704b;
        this.f145585e = m130700a(interfaceC20206OcM130704b);
        this.f145584d = m130702a();
        this.f145586f = m130703a(c21130xd);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20006Gc m130700a(@NonNull InterfaceC20206Oc interfaceC20206Oc) {
        return new C20006Gc(interfaceC20206Oc, new C20270R2());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20056Ic m130702a() {
        return new C20056Ic(this.f145582b.f147876a.f149374b);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20106Kc m130703a(@NonNull C21130xd c21130xd) {
        C21183zc c21183zc = this.f145582b.f147876a;
        return new C20106Kc(c21183zc.f149373a, c21130xd, c21183zc.f149374b, c21183zc.f149375c);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    private InterfaceC20206Oc m130704b() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20833md<C20081Jc> m130705a(@Nullable C20081Jc c20081Jc) {
        return new C20833md<>(this.f145586f, this.f145585e, new C21075vc(this.f145583c, new C20191Nm()), this.f145584d, c20081Jc);
    }
}
