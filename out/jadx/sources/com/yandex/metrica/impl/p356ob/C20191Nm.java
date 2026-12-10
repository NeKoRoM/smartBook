package com.yandex.metrica.impl.p356ob;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nm */
/* JADX INFO: loaded from: classes.dex */
public class C20191Nm implements InterfaceC20216Om {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20216Om
    /* JADX INFO: renamed from: a */
    public long mo130849a() {
        return System.currentTimeMillis();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20216Om
    /* JADX INFO: renamed from: b */
    public long mo130850b() {
        return System.currentTimeMillis() / 1000;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20216Om
    /* JADX INFO: renamed from: c */
    public long mo130851c() {
        return SystemClock.elapsedRealtime();
    }
}
