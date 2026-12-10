package com.applovin.impl;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.applovin.impl.mc */
/* JADX INFO: loaded from: classes3.dex */
public final class C4616mc {

    /* JADX INFO: renamed from: h */
    private static final AtomicLong f56286h = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f56287a;

    /* JADX INFO: renamed from: b */
    public final C4535k5 f56288b;

    /* JADX INFO: renamed from: c */
    public final Uri f56289c;

    /* JADX INFO: renamed from: d */
    public final Map f56290d;

    /* JADX INFO: renamed from: e */
    public final long f56291e;

    /* JADX INFO: renamed from: f */
    public final long f56292f;

    /* JADX INFO: renamed from: g */
    public final long f56293g;

    public C4616mc(long j3, C4535k5 c4535k5, long j4) {
        this(j3, c4535k5, c4535k5.f55699a, Collections.emptyMap(), j4, 0L, 0L);
    }

    public C4616mc(long j3, C4535k5 c4535k5, Uri uri, Map map, long j4, long j5, long j6) {
        this.f56287a = j3;
        this.f56288b = c4535k5;
        this.f56289c = uri;
        this.f56290d = map;
        this.f56291e = j4;
        this.f56292f = j5;
        this.f56293g = j6;
    }

    /* JADX INFO: renamed from: a */
    public static long m49687a() {
        return f56286h.getAndIncrement();
    }
}
