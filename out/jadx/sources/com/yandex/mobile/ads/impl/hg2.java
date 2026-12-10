package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public final class hg2 {

    /* JADX INFO: renamed from: a */
    private boolean f153206a;

    /* JADX INFO: renamed from: a */
    final void m137009a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context cannot be null");
        }
        if (this.f153206a) {
            return;
        }
        this.f153206a = true;
        xg2.m142771a().m142773a(context);
        bg2.m134421a().m134422a(context);
        dg2.m135461a(context);
        mg2.m138888a().m138889a(context);
    }

    /* JADX INFO: renamed from: a */
    final boolean m137010a() {
        return this.f153206a;
    }
}
