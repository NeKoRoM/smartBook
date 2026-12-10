package com.google.android.exoplayer2.decoder;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public abstract class DecoderOutputBuffer extends Buffer {

    /* JADX INFO: renamed from: c */
    public long f75040c;

    /* JADX INFO: renamed from: d */
    public int f75041d;

    public interface Owner<S extends DecoderOutputBuffer> {
        /* JADX INFO: renamed from: a */
        void mo69067a(DecoderOutputBuffer decoderOutputBuffer);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo69066m();
}
