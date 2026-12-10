package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public abstract class BaseAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: b */
    protected AudioProcessor.AudioFormat f39669b;

    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat f39670c;

    /* JADX INFO: renamed from: d */
    private AudioProcessor.AudioFormat f39671d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f39672e;

    /* JADX INFO: renamed from: f */
    private ByteBuffer f39673f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f39674g;

    /* JADX INFO: renamed from: h */
    private boolean f39675h;

    public BaseAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f39662a;
        this.f39673f = byteBuffer;
        this.f39674g = byteBuffer;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39671d = audioFormat;
        this.f39672e = audioFormat;
        this.f39669b = audioFormat;
        this.f39670c = audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: a */
    public final AudioProcessor.AudioFormat mo32523a(AudioProcessor.AudioFormat audioFormat) {
        this.f39671d = audioFormat;
        this.f39672e = mo32527c(audioFormat);
        return isActive() ? this.f39672e : AudioProcessor.AudioFormat.f39663e;
    }

    /* JADX INFO: renamed from: b */
    protected final boolean m32526b() {
        return this.f39674g.hasRemaining();
    }

    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) {
        return AudioProcessor.AudioFormat.f39663e;
    }

    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
    }

    /* JADX INFO: renamed from: e */
    protected void mo32529e() {
    }

    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f39674g = AudioProcessor.f39662a;
        this.f39675h = false;
        this.f39669b = this.f39671d;
        this.f39670c = this.f39672e;
        mo32528d();
    }

    /* JADX INFO: renamed from: g */
    protected final ByteBuffer m32531g(int i3) {
        if (this.f39673f.capacity() < i3) {
            this.f39673f = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.f39673f.clear();
        }
        ByteBuffer byteBuffer = this.f39673f;
        this.f39674g = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f39674g;
        this.f39674g = AudioProcessor.f39662a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.f39672e != AudioProcessor.AudioFormat.f39663e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return this.f39675h && this.f39674g == AudioProcessor.f39662a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.f39675h = true;
        mo32529e();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f39673f = AudioProcessor.f39662a;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39671d = audioFormat;
        this.f39672e = audioFormat;
        this.f39669b = audioFormat;
        this.f39670c = audioFormat;
        mo32530f();
    }
}
