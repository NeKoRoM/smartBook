package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.applovin.impl.vl */
/* JADX INFO: loaded from: classes10.dex */
public class C5210vl implements InterfaceC4570l3 {
    protected C5210vl() {
    }

    @Override // com.applovin.impl.InterfaceC4570l3
    /* JADX INFO: renamed from: a */
    public long mo49373a() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.applovin.impl.InterfaceC4570l3
    /* JADX INFO: renamed from: a */
    public InterfaceC4467ia mo49374a(Looper looper, Handler.Callback callback) {
        return new C5247wl(new Handler(looper, callback));
    }

    @Override // com.applovin.impl.InterfaceC4570l3
    /* JADX INFO: renamed from: b */
    public void mo49375b() {
    }

    @Override // com.applovin.impl.InterfaceC4570l3
    /* JADX INFO: renamed from: c */
    public long mo49376c() {
        return SystemClock.elapsedRealtime();
    }
}
