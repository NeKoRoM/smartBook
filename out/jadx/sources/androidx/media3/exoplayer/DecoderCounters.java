package androidx.media3.exoplayer;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class DecoderCounters {

    /* JADX INFO: renamed from: a */
    public int f40397a;

    /* JADX INFO: renamed from: b */
    public int f40398b;

    /* JADX INFO: renamed from: c */
    public int f40399c;

    /* JADX INFO: renamed from: d */
    public int f40400d;

    /* JADX INFO: renamed from: e */
    public int f40401e;

    /* JADX INFO: renamed from: f */
    public int f40402f;

    /* JADX INFO: renamed from: g */
    public int f40403g;

    /* JADX INFO: renamed from: h */
    public int f40404h;

    /* JADX INFO: renamed from: i */
    public int f40405i;

    /* JADX INFO: renamed from: j */
    public int f40406j;

    /* JADX INFO: renamed from: k */
    public long f40407k;

    /* JADX INFO: renamed from: l */
    public int f40408l;

    /* JADX INFO: renamed from: b */
    private void m33463b(long j3, int i3) {
        this.f40407k += j3;
        this.f40408l += i3;
    }

    /* JADX INFO: renamed from: a */
    public void m33464a(long j3) {
        m33463b(j3, 1);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m33465c() {
    }

    public String toString() {
        return Util.m32927C("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f40397a), Integer.valueOf(this.f40398b), Integer.valueOf(this.f40399c), Integer.valueOf(this.f40400d), Integer.valueOf(this.f40401e), Integer.valueOf(this.f40402f), Integer.valueOf(this.f40403g), Integer.valueOf(this.f40404h), Integer.valueOf(this.f40405i), Integer.valueOf(this.f40406j), Long.valueOf(this.f40407k), Integer.valueOf(this.f40408l));
    }
}
