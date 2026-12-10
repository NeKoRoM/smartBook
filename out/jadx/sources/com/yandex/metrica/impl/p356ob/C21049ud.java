package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ud */
/* JADX INFO: loaded from: classes6.dex */
class C21049ud {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20752jd f148865a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20231Pc f148866b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19857Ad f148867c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C21156yc f148868d;

    public C21049ud(@NonNull C21076vd c21076vd) {
        C21103wd c21103wd = new C21103wd(c21076vd.f148965a.f149373a);
        C21183zc c21183zc = c21076vd.f148965a;
        this(c21076vd, c21103wd, new C19857Ad(c21183zc.f149373a, c21076vd.f148966b, c21076vd.f148967c, c21076vd.f148968d, c21076vd.f148969e, c21183zc.f149374b), new C21156yc(c21076vd.f148967c, c21076vd.f148968d, c21076vd.f148969e));
    }

    @VisibleForTesting
    C21049ud(@NonNull C21076vd c21076vd, @NonNull C20752jd c20752jd, @NonNull C20231Pc c20231Pc, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this.f148865a = c20752jd;
        this.f148866b = c20231Pc;
        this.f148867c = c19857Ad;
        this.f148868d = c21156yc;
    }

    private C21049ud(@NonNull C21076vd c21076vd, @NonNull C21103wd c21103wd, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this(c21076vd, c21103wd, C20779kd.m132454a(c21076vd, c19857Ad, c21156yc, c21103wd.m133325a()), c19857Ad, c21156yc);
    }

    private C21049ud(@NonNull C21076vd c21076vd, @NonNull C21103wd c21103wd, @NonNull C20779kd c20779kd, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this(c21076vd, c21103wd, c20779kd, new C21130xd(c21076vd.f148965a.f149373a, c21076vd.f148967c, c19857Ad, c21156yc, c21076vd.f148966b.m131052d()), c19857Ad, c21156yc);
    }

    private C21049ud(@NonNull C21076vd c21076vd, @NonNull C21103wd c21103wd, @NonNull C20779kd c20779kd, @NonNull C21130xd c21130xd, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this(c21076vd, new C20752jd(c20779kd, c21130xd), new C20231Pc(C20256Qc.m131020a(c21076vd, c19857Ad, c21156yc, c21103wd.m133327c(), c21103wd.m133326b())), c19857Ad, c21156yc);
    }

    /* JADX INFO: renamed from: a */
    public void m133106a() {
        this.f148867c.mo130033a();
    }

    /* JADX INFO: renamed from: a */
    public void m133107a(@NonNull C20262Qi c20262Qi) {
        this.f148867c.m130034a(c20262Qi);
        this.f148865a.m132305a(c20262Qi);
    }

    /* JADX INFO: renamed from: a */
    public void m133108a(@Nullable C20355Uc c20355Uc) {
        this.f148867c.m130035a(c20355Uc);
        this.f148868d.m133432a(c20355Uc);
        this.f148865a.m132306a(c20355Uc);
        this.f148866b.m130945a(c20355Uc);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Location m133109b() {
        return this.f148865a.m132307b();
    }

    /* JADX INFO: renamed from: c */
    public void m133110c() {
        this.f148865a.mo130367a();
        this.f148866b.m130946b();
    }

    /* JADX INFO: renamed from: d */
    public void m133111d() {
        this.f148865a.m132308c();
        this.f148866b.m130947d();
    }

    /* JADX INFO: renamed from: e */
    public void m133112e() {
        this.f148865a.m132309d();
        this.f148866b.m130948e();
    }
}
