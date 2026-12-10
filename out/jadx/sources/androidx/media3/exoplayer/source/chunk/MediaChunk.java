package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public abstract class MediaChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    public final long f43050j;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, long j3, long j4, long j5) {
        super(dataSource, dataSpec, 1, format, i3, obj, j3, j4);
        Assertions.m32644e(format);
        this.f43050j = j5;
    }

    /* JADX INFO: renamed from: e */
    public long m36358e() {
        long j3 = this.f43050j;
        if (j3 != -1) {
            return 1 + j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo35110f();
}
