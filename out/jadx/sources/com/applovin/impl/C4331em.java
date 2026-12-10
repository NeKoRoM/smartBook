package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;

/* JADX INFO: renamed from: com.applovin.impl.em */
/* JADX INFO: loaded from: classes7.dex */
public class C4331em extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final a f54280h;

    /* JADX INFO: renamed from: com.applovin.impl.em$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo47664a(AbstractC4567l0.a aVar);
    }

    public C4331em(C5018j c5018j, a aVar) {
        super("TaskCollectAdvertisingId", c5018j, true);
        this.f54280h = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f54280h.mo47664a(this.f60696a.m52092x().m52152f());
    }
}
