package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class DecoderCounters {

    /* JADX INFO: renamed from: a */
    public int f75018a;

    /* JADX INFO: renamed from: b */
    public int f75019b;

    /* JADX INFO: renamed from: c */
    public int f75020c;

    /* JADX INFO: renamed from: d */
    public int f75021d;

    /* JADX INFO: renamed from: e */
    public int f75022e;

    /* JADX INFO: renamed from: f */
    public int f75023f;

    /* JADX INFO: renamed from: g */
    public int f75024g;

    /* JADX INFO: renamed from: h */
    public int f75025h;

    /* JADX INFO: renamed from: i */
    public int f75026i;

    /* JADX INFO: renamed from: j */
    public int f75027j;

    /* JADX INFO: renamed from: k */
    public long f75028k;

    /* JADX INFO: renamed from: l */
    public int f75029l;

    /* JADX INFO: renamed from: b */
    private void m69058b(long j3, int i3) {
        this.f75028k += j3;
        this.f75029l += i3;
    }

    /* JADX INFO: renamed from: a */
    public void m69059a(long j3) {
        m69058b(j3, 1);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m69060c() {
    }

    public String toString() {
        return Util.m73963D("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f75018a), Integer.valueOf(this.f75019b), Integer.valueOf(this.f75020c), Integer.valueOf(this.f75021d), Integer.valueOf(this.f75022e), Integer.valueOf(this.f75023f), Integer.valueOf(this.f75024g), Integer.valueOf(this.f75025h), Integer.valueOf(this.f75026i), Integer.valueOf(this.f75027j), Long.valueOf(this.f75028k), Integer.valueOf(this.f75029l));
    }
}
