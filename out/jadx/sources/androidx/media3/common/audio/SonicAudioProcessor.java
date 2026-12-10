package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public class SonicAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: b */
    private int f39705b;

    /* JADX INFO: renamed from: c */
    private float f39706c = 1.0f;

    /* JADX INFO: renamed from: d */
    private float f39707d = 1.0f;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f39708e;

    /* JADX INFO: renamed from: f */
    private AudioProcessor.AudioFormat f39709f;

    /* JADX INFO: renamed from: g */
    private AudioProcessor.AudioFormat f39710g;

    /* JADX INFO: renamed from: h */
    private AudioProcessor.AudioFormat f39711h;

    /* JADX INFO: renamed from: i */
    private boolean f39712i;

    /* JADX INFO: renamed from: j */
    private Sonic f39713j;

    /* JADX INFO: renamed from: k */
    private ByteBuffer f39714k;

    /* JADX INFO: renamed from: l */
    private ShortBuffer f39715l;

    /* JADX INFO: renamed from: m */
    private ByteBuffer f39716m;

    /* JADX INFO: renamed from: n */
    private long f39717n;

    /* JADX INFO: renamed from: o */
    private long f39718o;

    /* JADX INFO: renamed from: p */
    private boolean f39719p;

    public SonicAudioProcessor() {
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39708e = audioFormat;
        this.f39709f = audioFormat;
        this.f39710g = audioFormat;
        this.f39711h = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.f39662a;
        this.f39714k = byteBuffer;
        this.f39715l = byteBuffer.asShortBuffer();
        this.f39716m = byteBuffer;
        this.f39705b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: a */
    public final AudioProcessor.AudioFormat mo32523a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f39666c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        int i3 = this.f39705b;
        if (i3 == -1) {
            i3 = audioFormat.f39664a;
        }
        this.f39708e = audioFormat;
        AudioProcessor.AudioFormat audioFormat2 = new AudioProcessor.AudioFormat(i3, audioFormat.f39665b, 2);
        this.f39709f = audioFormat2;
        this.f39712i = true;
        return audioFormat2;
    }

    /* JADX INFO: renamed from: b */
    public final long m32564b(long j3) {
        if (this.f39718o < 1024) {
            return (long) (((double) this.f39706c) * j3);
        }
        long jM32561l = this.f39717n - ((long) ((Sonic) Assertions.m32644e(this.f39713j)).m32561l());
        int i3 = this.f39711h.f39664a;
        int i4 = this.f39710g.f39664a;
        return i3 == i4 ? Util.m32960S0(j3, jM32561l, this.f39718o) : Util.m32960S0(j3, jM32561l * ((long) i3), this.f39718o * ((long) i4));
    }

    /* JADX INFO: renamed from: c */
    public final void m32565c(float f3) {
        if (this.f39707d != f3) {
            this.f39707d = f3;
            this.f39712i = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m32566d(float f3) {
        if (this.f39706c != f3) {
            this.f39706c = f3;
            this.f39712i = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (isActive()) {
            AudioProcessor.AudioFormat audioFormat = this.f39708e;
            this.f39710g = audioFormat;
            AudioProcessor.AudioFormat audioFormat2 = this.f39709f;
            this.f39711h = audioFormat2;
            if (this.f39712i) {
                this.f39713j = new Sonic(audioFormat.f39664a, audioFormat.f39665b, this.f39706c, this.f39707d, audioFormat2.f39664a);
            } else {
                Sonic sonic = this.f39713j;
                if (sonic != null) {
                    sonic.m32558i();
                }
            }
        }
        this.f39716m = AudioProcessor.f39662a;
        this.f39717n = 0L;
        this.f39718o = 0L;
        this.f39719p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        int iM32560k;
        Sonic sonic = this.f39713j;
        if (sonic != null && (iM32560k = sonic.m32560k()) > 0) {
            if (this.f39714k.capacity() < iM32560k) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM32560k).order(ByteOrder.nativeOrder());
                this.f39714k = byteBufferOrder;
                this.f39715l = byteBufferOrder.asShortBuffer();
            } else {
                this.f39714k.clear();
                this.f39715l.clear();
            }
            sonic.m32559j(this.f39715l);
            this.f39718o += (long) iM32560k;
            this.f39714k.limit(iM32560k);
            this.f39716m = this.f39714k;
        }
        ByteBuffer byteBuffer = this.f39716m;
        this.f39716m = AudioProcessor.f39662a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        return this.f39709f.f39664a != -1 && (Math.abs(this.f39706c - 1.0f) >= 1.0E-4f || Math.abs(this.f39707d - 1.0f) >= 1.0E-4f || this.f39709f.f39664a != this.f39708e.f39664a);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        Sonic sonic;
        return this.f39719p && ((sonic = this.f39713j) == null || sonic.m32560k() == 0);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        Sonic sonic = this.f39713j;
        if (sonic != null) {
            sonic.m32562s();
        }
        this.f39719p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = (Sonic) Assertions.m32644e(this.f39713j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f39717n += (long) iRemaining;
            sonic.m32563t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        this.f39706c = 1.0f;
        this.f39707d = 1.0f;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39708e = audioFormat;
        this.f39709f = audioFormat;
        this.f39710g = audioFormat;
        this.f39711h = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.f39662a;
        this.f39714k = byteBuffer;
        this.f39715l = byteBuffer.asShortBuffer();
        this.f39716m = byteBuffer;
        this.f39705b = -1;
        this.f39712i = false;
        this.f39713j = null;
        this.f39717n = 0L;
        this.f39718o = 0L;
        this.f39719p = false;
    }
}
