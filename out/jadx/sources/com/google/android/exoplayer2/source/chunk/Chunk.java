package com.google.android.exoplayer2.source.chunk;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public abstract class Chunk implements Loader.Loadable {

    /* JADX INFO: renamed from: a */
    public final long f77439a = LoadEventInfo.m70782a();

    /* JADX INFO: renamed from: b */
    public final DataSpec f77440b;

    /* JADX INFO: renamed from: c */
    public final int f77441c;

    /* JADX INFO: renamed from: d */
    public final Format f77442d;

    /* JADX INFO: renamed from: e */
    public final int f77443e;

    /* JADX INFO: renamed from: f */
    public final Object f77444f;

    /* JADX INFO: renamed from: g */
    public final long f77445g;

    /* JADX INFO: renamed from: h */
    public final long f77446h;

    /* JADX INFO: renamed from: i */
    protected final StatsDataSource f77447i;

    public Chunk(DataSource dataSource, DataSpec dataSpec, int i3, Format format, int i4, Object obj, long j3, long j4) {
        this.f77447i = new StatsDataSource(dataSource);
        this.f77440b = (DataSpec) Assertions.m73586e(dataSpec);
        this.f77441c = i3;
        this.f77442d = format;
        this.f77443e = i4;
        this.f77444f = obj;
        this.f77445g = j3;
        this.f77446h = j4;
    }

    /* JADX INFO: renamed from: a */
    public final long m71178a() {
        return this.f77447i.m73399g();
    }

    /* JADX INFO: renamed from: b */
    public final long m71179b() {
        return this.f77446h - this.f77445g;
    }

    /* JADX INFO: renamed from: c */
    public final Map m71180c() {
        return this.f77447i.m73401j();
    }

    /* JADX INFO: renamed from: d */
    public final Uri m71181d() {
        return this.f77447i.m73400i();
    }
}
