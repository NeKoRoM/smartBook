package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Y */
/* JADX INFO: loaded from: classes11.dex */
public class C20442Y {

    /* JADX INFO: renamed from: i */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20442Y f146794i;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19941Dm f146795a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21036u0 f146796b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20951qn f146797c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20120L1 f146798d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21143y f146799e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20046I2 f146800f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20712i0 f146801g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C21116x f146802h;

    private C20442Y() {
        this(new C19941Dm(), new C21143y(), new C20951qn());
    }

    @VisibleForTesting
    C20442Y(@NonNull C19941Dm c19941Dm, @NonNull C21036u0 c21036u0, @NonNull C20951qn c20951qn, @NonNull C21116x c21116x, @NonNull C20120L1 c20120l1, @NonNull C21143y c21143y, @NonNull C20046I2 c20046i2, @NonNull C20712i0 c20712i0) {
        this.f146795a = c19941Dm;
        this.f146796b = c21036u0;
        this.f146797c = c20951qn;
        this.f146802h = c21116x;
        this.f146798d = c20120l1;
        this.f146799e = c21143y;
        this.f146800f = c20046i2;
        this.f146801g = c20712i0;
    }

    private C20442Y(@NonNull C19941Dm c19941Dm, @NonNull C21143y c21143y, @NonNull C20951qn c20951qn) {
        this(c19941Dm, c21143y, c20951qn, new C21116x(c21143y, c20951qn.m132830a()));
    }

    private C20442Y(@NonNull C19941Dm c19941Dm, @NonNull C21143y c21143y, @NonNull C20951qn c20951qn, @NonNull C21116x c21116x) {
        this(c19941Dm, new C21036u0(), c20951qn, c21116x, new C20120L1(c19941Dm), c21143y, new C20046I2(c21143y, c20951qn.m132830a(), c21116x), new C20712i0(c21143y));
    }

    /* JADX INFO: renamed from: g */
    public static C20442Y m131616g() {
        if (f146794i == null) {
            synchronized (C20442Y.class) {
                try {
                    if (f146794i == null) {
                        f146794i = new C20442Y(new C19941Dm(), new C21143y(), new C20951qn());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f146794i;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21116x m131617a() {
        return this.f146802h;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C21143y m131618b() {
        return this.f146799e;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public InterfaceExecutorC21005sn m131619c() {
        return this.f146797c.m132830a();
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20951qn m131620d() {
        return this.f146797c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C20712i0 m131621e() {
        return this.f146801g;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C21036u0 m131622f() {
        return this.f146796b;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C19941Dm m131623h() {
        return this.f146795a;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C20120L1 m131624i() {
        return this.f146798d;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public InterfaceC20041Hm m131625j() {
        return this.f146795a;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C20046I2 m131626k() {
        return this.f146800f;
    }
}
