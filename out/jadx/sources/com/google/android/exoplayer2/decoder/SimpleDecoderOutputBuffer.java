package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class SimpleDecoderOutputBuffer extends DecoderOutputBuffer {

    /* JADX INFO: renamed from: f */
    private final DecoderOutputBuffer.Owner f75061f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f75062g;

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo69043b() {
        super.mo69043b();
        ByteBuffer byteBuffer = this.f75062g;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer
    /* JADX INFO: renamed from: m */
    public void mo69066m() {
        this.f75061f.mo69067a(this);
    }
}
