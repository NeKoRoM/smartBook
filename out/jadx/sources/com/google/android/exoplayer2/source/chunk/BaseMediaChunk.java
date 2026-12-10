package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class BaseMediaChunk extends MediaChunk {

    /* JADX INFO: renamed from: k */
    public final long f77412k;

    /* JADX INFO: renamed from: l */
    public final long f77413l;

    /* JADX INFO: renamed from: m */
    private BaseMediaChunkOutput f77414m;

    /* JADX INFO: renamed from: n */
    private int[] f77415n;

    public BaseMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, long j3, long j4, long j5, long j6, long j7) {
        super(dataSource, dataSpec, format, i3, obj, j3, j4, j7);
        this.f77412k = j5;
        this.f77413l = j6;
    }

    /* JADX INFO: renamed from: g */
    public final int m71162g(int i3) {
        return ((int[]) Assertions.m73590i(this.f77415n))[i3];
    }

    /* JADX INFO: renamed from: h */
    protected final BaseMediaChunkOutput m71163h() {
        return (BaseMediaChunkOutput) Assertions.m73590i(this.f77414m);
    }

    /* JADX INFO: renamed from: i */
    public void m71164i(BaseMediaChunkOutput baseMediaChunkOutput) {
        this.f77414m = baseMediaChunkOutput;
        this.f77415n = baseMediaChunkOutput.m71169a();
    }
}
