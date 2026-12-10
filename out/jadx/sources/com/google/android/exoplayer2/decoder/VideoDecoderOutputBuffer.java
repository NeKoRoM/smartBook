package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class VideoDecoderOutputBuffer extends DecoderOutputBuffer {

    /* JADX INFO: renamed from: f */
    public int f75063f;

    /* JADX INFO: renamed from: g */
    public int f75064g;

    /* JADX INFO: renamed from: h */
    public int f75065h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer[] f75066i;

    /* JADX INFO: renamed from: j */
    public int[] f75067j;

    /* JADX INFO: renamed from: k */
    public int f75068k;

    /* JADX INFO: renamed from: l */
    private final DecoderOutputBuffer.Owner f75069l;

    @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer
    /* JADX INFO: renamed from: m */
    public void mo69066m() {
        this.f75069l.mo69067a(this);
    }
}
