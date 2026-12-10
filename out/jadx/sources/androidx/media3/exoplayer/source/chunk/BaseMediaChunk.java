package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public abstract class BaseMediaChunk extends MediaChunk {

    /* JADX INFO: renamed from: k */
    public final long f42975k;

    /* JADX INFO: renamed from: l */
    public final long f42976l;

    /* JADX INFO: renamed from: m */
    private BaseMediaChunkOutput f42977m;

    /* JADX INFO: renamed from: n */
    private int[] f42978n;

    /* JADX INFO: renamed from: g */
    public final int m36313g(int i3) {
        return ((int[]) Assertions.m32648i(this.f42978n))[i3];
    }

    /* JADX INFO: renamed from: h */
    protected final BaseMediaChunkOutput m36314h() {
        return (BaseMediaChunkOutput) Assertions.m32648i(this.f42977m);
    }

    /* JADX INFO: renamed from: i */
    public void m36315i(BaseMediaChunkOutput baseMediaChunkOutput) {
        this.f42977m = baseMediaChunkOutput;
        this.f42978n = baseMediaChunkOutput.m36320a();
    }
}
