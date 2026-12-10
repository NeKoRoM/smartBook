package androidx.media3.decoder;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class VideoDecoderOutputBuffer extends DecoderOutputBuffer {

    /* JADX INFO: renamed from: g */
    public int f40353g;

    /* JADX INFO: renamed from: h */
    public int f40354h;

    /* JADX INFO: renamed from: i */
    public int f40355i;

    /* JADX INFO: renamed from: j */
    public ByteBuffer[] f40356j;

    /* JADX INFO: renamed from: k */
    public int[] f40357k;

    /* JADX INFO: renamed from: l */
    public int f40358l;

    /* JADX INFO: renamed from: m */
    private final DecoderOutputBuffer.Owner f40359m;

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    /* JADX INFO: renamed from: m */
    public void mo33372m() {
        this.f40359m.mo33373a(this);
    }
}
