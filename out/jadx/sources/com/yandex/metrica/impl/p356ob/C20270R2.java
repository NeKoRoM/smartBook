package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R2 */
/* JADX INFO: loaded from: classes13.dex */
public class C20270R2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20216Om f146061a;

    public C20270R2() {
        this(new C20191Nm());
    }

    @VisibleForTesting
    C20270R2(@NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f146061a = interfaceC20216Om;
    }

    /* JADX INFO: renamed from: a */
    private boolean m131142a(long j3, long j4, long j5) {
        return j3 < j4 || j3 - j4 >= j5;
    }

    /* JADX INFO: renamed from: a */
    public boolean m131143a(long j3, long j4, @NonNull String str) {
        return m131142a(this.f146061a.mo130849a(), j3, j4);
    }

    /* JADX INFO: renamed from: b */
    public boolean m131144b(long j3, long j4, @NonNull String str) {
        return m131142a(this.f146061a.mo130850b(), j3, j4);
    }
}
