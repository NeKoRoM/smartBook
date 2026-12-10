package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jd */
/* JADX INFO: loaded from: classes7.dex */
public class C20752jd implements InterfaceC20318T0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C21130xd f147673a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C20779kd f147674b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final List<C20833md<?>> f147675c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20430Xc<C19956Ec> f147676d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20430Xc<C19956Ec> f147677e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20430Xc<C19956Ec> f147678f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20430Xc<C20081Jc> f147679g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20268R0 f147680h;

    /* JADX INFO: renamed from: i */
    private boolean f147681i;

    public C20752jd(@NonNull C20779kd c20779kd, @NonNull C21130xd c21130xd) {
        this(c20779kd, c21130xd, C20219P0.m130902i().m130924u());
    }

    private C20752jd(@NonNull C20779kd c20779kd, @NonNull C21130xd c21130xd, @NonNull C20053I9 c20053i9) {
        this(c20779kd, c21130xd, new C20156Mc(c20779kd, c20053i9), new C20305Sc(c20779kd, c20053i9), new C21022td(c20779kd), new C20131Lc(c20779kd, c20053i9, c21130xd), new C20268R0.c());
    }

    @VisibleForTesting
    C20752jd(@NonNull C20779kd c20779kd, @NonNull C21130xd c21130xd, @NonNull AbstractC21102wc abstractC21102wc, @NonNull AbstractC21102wc abstractC21102wc2, @NonNull C21022td c21022td, @NonNull C20131Lc c20131Lc, @NonNull C20268R0.c cVar) {
        C19956Ec c19956Ec;
        C20081Jc c20081Jc;
        C19956Ec c19956Ec2;
        C19956Ec c19956Ec3;
        this.f147674b = c20779kd;
        C20355Uc c20355Uc = c20779kd.f147878c;
        if (c20355Uc != null) {
            this.f147681i = c20355Uc.f146403g;
            c19956Ec = c20355Uc.f146410n;
            c19956Ec2 = c20355Uc.f146411o;
            c19956Ec3 = c20355Uc.f146412p;
            c20081Jc = c20355Uc.f146413q;
        } else {
            c19956Ec = null;
            c20081Jc = null;
            c19956Ec2 = null;
            c19956Ec3 = null;
        }
        this.f147673a = c21130xd;
        C20833md<C19956Ec> c20833mdM133324a = abstractC21102wc.m133324a(c21130xd, c19956Ec2);
        C20833md<C19956Ec> c20833mdM133324a2 = abstractC21102wc2.m133324a(c21130xd, c19956Ec);
        C20833md<C19956Ec> c20833mdM133040a = c21022td.m133040a(c21130xd, c19956Ec3);
        C20833md<C20081Jc> c20833mdM130705a = c20131Lc.m130705a(c20081Jc);
        this.f147675c = Arrays.asList(c20833mdM133324a, c20833mdM133324a2, c20833mdM133040a, c20833mdM130705a);
        this.f147676d = c20833mdM133324a2;
        this.f147677e = c20833mdM133324a;
        this.f147678f = c20833mdM133040a;
        this.f147679g = c20833mdM130705a;
        C20268R0 c20268r0M131139a = cVar.m131139a(this.f147674b.f147876a.f149374b, this, this.f147673a.m133377b());
        this.f147680h = c20268r0M131139a;
        this.f147673a.m133377b().m130977a(c20268r0M131139a);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20318T0
    /* JADX INFO: renamed from: a */
    public void mo130367a() {
        if (this.f147681i) {
            Iterator<C20833md<?>> it = this.f147675c.iterator();
            while (it.hasNext()) {
                it.next().m132621c();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132305a(@NonNull C20262Qi c20262Qi) {
        this.f147673a.m133375a(c20262Qi);
    }

    /* JADX INFO: renamed from: a */
    public void m132306a(@Nullable C20355Uc c20355Uc) {
        this.f147681i = c20355Uc != null && c20355Uc.f146403g;
        this.f147673a.m133376a(c20355Uc);
        ((C20833md) this.f147676d).m132619a(c20355Uc == null ? null : c20355Uc.f146410n);
        ((C20833md) this.f147677e).m132619a(c20355Uc == null ? null : c20355Uc.f146411o);
        ((C20833md) this.f147678f).m132619a(c20355Uc == null ? null : c20355Uc.f146412p);
        ((C20833md) this.f147679g).m132619a(c20355Uc != null ? c20355Uc.f146413q : null);
        mo130367a();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Location m132307b() {
        if (this.f147681i) {
            return this.f147673a.m133373a();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m132308c() {
        if (this.f147681i) {
            this.f147680h.m131136a();
            Iterator<C20833md<?>> it = this.f147675c.iterator();
            while (it.hasNext()) {
                it.next().m132618a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m132309d() {
        this.f147680h.m131138c();
        Iterator<C20833md<?>> it = this.f147675c.iterator();
        while (it.hasNext()) {
            it.next().m132620b();
        }
    }
}
