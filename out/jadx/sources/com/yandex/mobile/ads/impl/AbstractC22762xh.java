package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xh */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC22762xh<T> implements ib1.InterfaceC21783b, InterfaceC21875jm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160954a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<T> f160955b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ib1 f160956c;

    public /* synthetic */ AbstractC22762xh(Context context, C21976l7 c21976l7) {
        this(context, c21976l7, ib1.f153703g.m137412a(context));
    }

    protected AbstractC22762xh(@NotNull Context context, @NotNull C21976l7<T> adResponse, @NotNull ib1 phoneStateTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        this.f160954a = context;
        this.f160955b = adResponse;
        this.f160956c = phoneStateTracker;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21875jm
    /* JADX INFO: renamed from: a */
    public final synchronized boolean mo134462a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo134133b();

    /* JADX INFO: renamed from: c */
    public void mo142777c() {
        mo134133b();
        getClass().toString();
        dl0.m135499d(new Object[0]);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C21976l7<T> m142778d() {
        return this.f160955b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final Context m142779e() {
        return this.f160954a;
    }

    /* JADX INFO: renamed from: f */
    protected final boolean m142780f() {
        return !this.f160956c.m137411b();
    }

    /* JADX INFO: renamed from: g */
    public final void m142781g() {
        getClass().toString();
        dl0.m135499d(new Object[0]);
        this.f160956c.m137409a(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m142782h() {
        getClass().toString();
        dl0.m135499d(new Object[0]);
        this.f160956c.m137410b(this);
    }
}
