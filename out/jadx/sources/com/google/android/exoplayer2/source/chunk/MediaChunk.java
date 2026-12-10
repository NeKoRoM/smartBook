package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class MediaChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    public final long f77490j;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, long j3, long j4, long j5) {
        super(dataSource, dataSpec, 1, format, i3, obj, j3, j4);
        Assertions.m73586e(format);
        this.f77490j = j5;
    }

    /* JADX INFO: renamed from: e */
    public long mo71218e() {
        long j3 = this.f77490j;
        if (j3 != -1) {
            return 1 + j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo71219f();
}
