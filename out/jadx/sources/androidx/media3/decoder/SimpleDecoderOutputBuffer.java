package androidx.media3.decoder;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public class SimpleDecoderOutputBuffer extends DecoderOutputBuffer {

    /* JADX INFO: renamed from: g */
    private final DecoderOutputBuffer.Owner f40351g;

    /* JADX INFO: renamed from: h */
    public ByteBuffer f40352h;

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        super.mo33350b();
        ByteBuffer byteBuffer = this.f40352h;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    /* JADX INFO: renamed from: m */
    public void mo33372m() {
        this.f40351g.mo33373a(this);
    }
}
