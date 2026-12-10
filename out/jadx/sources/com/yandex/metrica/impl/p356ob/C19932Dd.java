package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dd */
/* JADX INFO: loaded from: classes3.dex */
public class C19932Dd {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20590dd f144977a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21164yk f144978b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20524b3 f144979c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20455Yc f144980d;

    /* JADX INFO: renamed from: e */
    private final C20053I9 f144981e;

    public C19932Dd(@NonNull C20590dd c20590dd, @NonNull C20524b3 c20524b3, @NonNull C20053I9 c20053i9) {
        this(c20590dd, C20219P0.m130902i().m130926w(), c20524b3, c20053i9, C20219P0.m130902i().m130914k());
    }

    @VisibleForTesting
    public C19932Dd(@NonNull C20590dd c20590dd, @NonNull C21164yk c21164yk, @NonNull C20524b3 c20524b3, @NonNull C20053I9 c20053i9, @NonNull C20455Yc c20455Yc) {
        this.f144977a = c20590dd;
        this.f144978b = c21164yk;
        this.f144979c = c20524b3;
        this.f144981e = c20053i9;
        this.f144980d = c20455Yc;
        c20455Yc.m131657a(c21164yk);
        m130168a();
    }

    /* JADX INFO: renamed from: a */
    private void m130168a() {
        boolean zM130501f = this.f144981e.m130501f();
        this.f144977a.m131938a(zM130501f);
        this.f144979c.m131850a(zM130501f);
        this.f144978b.mo131259a(zM130501f);
        this.f144980d.m131659c();
    }

    /* JADX INFO: renamed from: a */
    public void m130169a(@NonNull C20262Qi c20262Qi) {
        this.f144980d.m131656a(c20262Qi);
        this.f144979c.m131849a(c20262Qi);
        this.f144978b.mo131257a(c20262Qi);
    }

    /* JADX INFO: renamed from: a */
    public void m130170a(@NonNull Object obj) {
        this.f144977a.m131937a(obj);
        this.f144978b.mo131255a();
    }

    /* JADX INFO: renamed from: a */
    public void m130171a(boolean z2) {
        this.f144977a.m131938a(z2);
        this.f144978b.mo131259a(z2);
        this.f144979c.m131850a(z2);
        this.f144981e.m130497d(z2);
    }

    /* JADX INFO: renamed from: b */
    public void m130172b(@NonNull Object obj) {
        this.f144977a.m131939b(obj);
        this.f144978b.mo131260b();
    }
}
