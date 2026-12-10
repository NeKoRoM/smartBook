package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zh */
/* JADX INFO: loaded from: classes10.dex */
class C20485Zh {

    /* JADX INFO: renamed from: a */
    private final String f146951a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20270R2 f146952b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20216Om f146953c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20435Xh f146954d;

    @VisibleForTesting
    C20485Zh(@NonNull String str, @NonNull C20270R2 c20270r2, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20435Xh c20435Xh) {
        this.f146951a = str;
        this.f146952b = c20270r2;
        this.f146953c = interfaceC20216Om;
        this.f146954d = c20435Xh;
    }

    C20485Zh(String str, @NonNull C20410Wh c20410Wh) {
        this(str, new C20270R2(), new C20191Nm(), new C20435Xh(c20410Wh));
    }

    /* JADX INFO: renamed from: a */
    void m131730a(@NonNull InterfaceC20676gi interfaceC20676gi, int i3, @NonNull C19962Ei c19962Ei) {
        this.f146954d.m131601a(c19962Ei.f145086g);
        if (this.f146952b.m131144b(this.f146954d.m131599a(i3), c19962Ei.f145086g, "report " + this.f146951a)) {
            ((RunnableC20757ji) interfaceC20676gi).m132368a(this.f146951a, Integer.valueOf(i3));
            this.f146954d.m131600a(i3, this.f146953c.mo130850b());
        }
    }
}
