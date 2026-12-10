package com.group_ib.sdk;

import android.content.Intent;

/* JADX INFO: renamed from: com.group_ib.sdk.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C12522d implements C12534f1.b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12517c f94211b;

    public C12522d(C12517c c12517c) {
        this.f94211b = c12517c;
    }

    @Override // com.group_ib.sdk.C12534f1.b
    /* JADX INFO: renamed from: a */
    public final void mo88969a(int i3, Object obj) {
        if (i3 == 4) {
            C12517c.f94187k = true;
            C12517c c12517c = this.f94211b;
            synchronized (c12517c) {
                c12517c.f94188a.bindService(new Intent(c12517c.f94188a, (Class<?>) MobileSdkService.class), c12517c.f94194g, 1);
                C12572n1.f94342c.sendEmptyMessage(9);
            }
            C12572n1.m89100n("MobileSdk", "Activity created, logs sending enabled");
        }
    }
}
