package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gd */
/* JADX INFO: loaded from: classes3.dex */
public class C20007Gd implements InterfaceC20318T0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20053I9 f145263a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20270R2 f145264b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C19956Ec f145265c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20524b3 f145266d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20216Om f145267e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final a f145268f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C19982Fd f145269g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gd$a */
    /* JADX INFO: loaded from: classes14.dex */
    static class a {
        a() {
        }
    }

    public C20007Gd(@NonNull Context context, @Nullable C19956Ec c19956Ec) {
        this(c19956Ec, C20524b3.m131844a(context));
    }

    private C20007Gd(@Nullable C19956Ec c19956Ec, @NonNull C20524b3 c20524b3) {
        this(c20524b3, C20219P0.m130902i().m130924u(), new C20270R2(), new C20191Nm(), new a(), c19956Ec, new C19982Fd(null, c20524b3.m131848a()));
    }

    @VisibleForTesting
    C20007Gd(@NonNull C20524b3 c20524b3, @NonNull C20053I9 c20053i9, @NonNull C20270R2 c20270r2, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull a aVar, @Nullable C19956Ec c19956Ec, @NonNull C19982Fd c19982Fd) {
        this.f145266d = c20524b3;
        this.f145263a = c20053i9;
        this.f145264b = c20270r2;
        this.f145268f = aVar;
        this.f145265c = c19956Ec;
        this.f145267e = interfaceC20216Om;
        this.f145269g = c19982Fd;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20318T0
    /* JADX INFO: renamed from: a */
    public void mo130367a() {
        C19956Ec c19956Ec = this.f145265c;
        if (c19956Ec == null || !c19956Ec.f145069a.f149264a) {
            return;
        }
        this.f145269g.m131902a(this.f145266d.m131852b());
    }

    /* JADX INFO: renamed from: a */
    public void m130368a(@Nullable C19956Ec c19956Ec) {
        if (C20345U2.m131419a(this.f145265c, c19956Ec)) {
            return;
        }
        this.f145265c = c19956Ec;
        if (c19956Ec == null || !c19956Ec.f145069a.f149264a) {
            return;
        }
        this.f145269g.m131902a(this.f145266d.m131852b());
    }

    /* JADX INFO: renamed from: b */
    public void m130369b() {
        C19956Ec c19956Ec = this.f145265c;
        if (c19956Ec == null || c19956Ec.f145070b == null || !this.f145264b.m131144b(this.f145263a.m130500f(0L), this.f145265c.f145070b.f144976b, "last wifi scan attempt time")) {
            return;
        }
        this.f145268f.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (this.f145266d.m131851a(countDownLatch, this.f145269g)) {
            this.f145263a.m130510k(this.f145267e.mo130850b());
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
    }
}
