package com.applovin.impl;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.qd */
/* JADX INFO: loaded from: classes6.dex */
public final class C4872qd extends IOException {

    /* JADX INFO: renamed from: a */
    public final C4535k5 f57537a;

    /* JADX INFO: renamed from: b */
    public final Uri f57538b;

    /* JADX INFO: renamed from: c */
    public final Map f57539c;

    /* JADX INFO: renamed from: d */
    public final long f57540d;

    public C4872qd(C4535k5 c4535k5, Uri uri, Map map, long j3, Throwable th) {
        super(th);
        this.f57537a = c4535k5;
        this.f57538b = uri;
        this.f57539c = map;
        this.f57540d = j3;
    }
}
