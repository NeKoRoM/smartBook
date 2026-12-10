package androidx.media3.decoder;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public abstract class DecoderOutputBuffer extends Buffer {

    /* JADX INFO: renamed from: c */
    public long f40333c;

    /* JADX INFO: renamed from: d */
    public int f40334d;

    /* JADX INFO: renamed from: f */
    public boolean f40335f;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Owner<S extends DecoderOutputBuffer> {
        /* JADX INFO: renamed from: a */
        void mo33373a(DecoderOutputBuffer decoderOutputBuffer);
    }

    @Override // androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        super.mo33350b();
        this.f40333c = 0L;
        this.f40334d = 0;
        this.f40335f = false;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo33372m();
}
