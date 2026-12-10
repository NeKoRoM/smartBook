package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class LoadEventInfo {

    /* JADX INFO: renamed from: h */
    private static final AtomicLong f77007h = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f77008a;

    /* JADX INFO: renamed from: b */
    public final DataSpec f77009b;

    /* JADX INFO: renamed from: c */
    public final Uri f77010c;

    /* JADX INFO: renamed from: d */
    public final Map f77011d;

    /* JADX INFO: renamed from: e */
    public final long f77012e;

    /* JADX INFO: renamed from: f */
    public final long f77013f;

    /* JADX INFO: renamed from: g */
    public final long f77014g;

    public LoadEventInfo(long j3, DataSpec dataSpec, long j4) {
        this(j3, dataSpec, dataSpec.f80035a, Collections.emptyMap(), j4, 0L, 0L);
    }

    public LoadEventInfo(long j3, DataSpec dataSpec, Uri uri, Map map, long j4, long j5, long j6) {
        this.f77008a = j3;
        this.f77009b = dataSpec;
        this.f77010c = uri;
        this.f77011d = map;
        this.f77012e = j4;
        this.f77013f = j5;
        this.f77014g = j6;
    }

    /* JADX INFO: renamed from: a */
    public static long m70782a() {
        return f77007h.getAndIncrement();
    }
}
