package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes3.dex */
class CreationContextFactory {

    /* JADX INFO: renamed from: a */
    private final Context f73068a;

    /* JADX INFO: renamed from: b */
    private final Clock f73069b;

    /* JADX INFO: renamed from: c */
    private final Clock f73070c;

    CreationContextFactory(Context context, Clock clock, Clock clock2) {
        this.f73068a = context;
        this.f73069b = clock;
        this.f73070c = clock2;
    }

    /* JADX INFO: renamed from: a */
    CreationContext m66844a(String str) {
        return CreationContext.m66843a(this.f73068a, this.f73069b, this.f73070c, str);
    }
}
