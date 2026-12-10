package com.yandex.mobile.ads.impl;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes6.dex */
public final class bw1 extends kj1<String> {

    /* JADX INFO: renamed from: s */
    private final Object f150667s;

    /* JADX INFO: renamed from: t */
    @Nullable
    @GuardedBy
    private kk1.InterfaceC21939b<String> f150668t;

    public bw1(String str, kk1.InterfaceC21939b interfaceC21939b, @Nullable kk1.InterfaceC21938a interfaceC21938a) {
        super(0, str, interfaceC21938a);
        this.f150667s = new Object();
        this.f150668t = interfaceC21939b;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    protected final kk1<String> mo134636a(d71 d71Var) {
        String str;
        try {
            str = new String(d71Var.f151317b, sd0.m140694a(d71Var.f151318c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(d71Var.f151317b);
        }
        return kk1.m138271a(str, sd0.m140693a(d71Var));
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    public final void mo134637a() {
        super.mo134637a();
        synchronized (this.f150667s) {
            this.f150668t = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    protected final void mo134638a(String str) {
        kk1.InterfaceC21939b<String> interfaceC21939b;
        String str2 = str;
        synchronized (this.f150667s) {
            interfaceC21939b = this.f150668t;
        }
        if (interfaceC21939b != null) {
            interfaceC21939b.mo133680a(str2);
        }
    }
}
