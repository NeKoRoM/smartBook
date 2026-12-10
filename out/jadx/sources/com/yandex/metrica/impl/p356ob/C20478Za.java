package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Za */
/* JADX INFO: loaded from: classes.dex */
public class C20478Za<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f146899a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f146900b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20453Ya<T> f146901c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20390Vm<C20428Xa, C20403Wa> f146902d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20560cb f146903e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20532bb f146904f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20393W0 f146905g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final InterfaceC20216Om f146906h;

    public C20478Za(@NonNull Context context, @NonNull InterfaceC20494a1 interfaceC20494a1, @NonNull String str, @NonNull InterfaceC20453Ya<T> interfaceC20453Ya, @NonNull InterfaceC20390Vm<C20428Xa, C20403Wa> interfaceC20390Vm, @NonNull InterfaceC20560cb interfaceC20560cb) {
        this(context, str, interfaceC20453Ya, interfaceC20390Vm, interfaceC20560cb, new C20532bb(context, str, interfaceC20560cb, interfaceC20494a1), C20211Oh.m130885a(), new C20191Nm());
    }

    public C20478Za(@NonNull Context context, @NonNull String str, @NonNull InterfaceC20453Ya<T> interfaceC20453Ya, @NonNull InterfaceC20390Vm<C20428Xa, C20403Wa> interfaceC20390Vm, @NonNull InterfaceC20560cb interfaceC20560cb, @NonNull C20532bb c20532bb, @NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f146899a = context;
        this.f146900b = str;
        this.f146901c = interfaceC20453Ya;
        this.f146902d = interfaceC20390Vm;
        this.f146903e = interfaceC20560cb;
        this.f146904f = c20532bb;
        this.f146905g = interfaceC20393W0;
        this.f146906h = interfaceC20216Om;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131712a(@Nullable T t2, @NonNull C20428Xa c20428Xa) {
        if (this.f146904f.m131857a(this.f146902d.mo130123a(c20428Xa))) {
            this.f146905g.mo130554a(this.f146900b, this.f146901c.mo131350a(t2));
            this.f146903e.mo131445a(new C19928D9(C20254Qa.m130989a(this.f146899a).m131005g()), this.f146906h.mo130850b());
        }
    }
}
