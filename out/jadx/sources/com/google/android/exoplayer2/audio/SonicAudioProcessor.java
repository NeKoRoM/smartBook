package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class SonicAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: b */
    private int f74914b;

    /* JADX INFO: renamed from: c */
    private float f74915c;

    /* JADX INFO: renamed from: d */
    private float f74916d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f74917e;

    /* JADX INFO: renamed from: f */
    private AudioProcessor.AudioFormat f74918f;

    /* JADX INFO: renamed from: g */
    private AudioProcessor.AudioFormat f74919g;

    /* JADX INFO: renamed from: h */
    private AudioProcessor.AudioFormat f74920h;

    /* JADX INFO: renamed from: i */
    private boolean f74921i;

    /* JADX INFO: renamed from: j */
    private Sonic f74922j;

    /* JADX INFO: renamed from: k */
    private ByteBuffer f74923k;

    /* JADX INFO: renamed from: l */
    private ShortBuffer f74924l;

    /* JADX INFO: renamed from: m */
    private ByteBuffer f74925m;

    /* JADX INFO: renamed from: n */
    private long f74926n;

    /* JADX INFO: renamed from: o */
    private long f74927o;

    /* JADX INFO: renamed from: p */
    private boolean f74928p;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* JADX INFO: renamed from: a */
    public final AudioProcessor.AudioFormat mo68710a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f74649c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        int i3 = this.f74914b;
        if (i3 == -1) {
            i3 = audioFormat.f74647a;
        }
        this.f74917e = audioFormat;
        AudioProcessor.AudioFormat audioFormat2 = new AudioProcessor.AudioFormat(i3, audioFormat.f74648b, 2);
        this.f74918f = audioFormat2;
        this.f74921i = true;
        return audioFormat2;
    }

    /* JADX INFO: renamed from: b */
    public final long m68995b(long j3) {
        if (this.f74927o < 1024) {
            return (long) (((double) this.f74915c) * j3);
        }
        long jM68992l = this.f74926n - ((long) ((Sonic) Assertions.m73586e(this.f74922j)).m68992l());
        int i3 = this.f74920h.f74647a;
        int i4 = this.f74919g.f74647a;
        return i3 == i4 ? Util.m73986O0(j3, jM68992l, this.f74927o) : Util.m73986O0(j3, jM68992l * ((long) i3), this.f74927o * ((long) i4));
    }

    /* JADX INFO: renamed from: c */
    public final void m68996c(float f3) {
        if (this.f74916d != f3) {
            this.f74916d = f3;
            this.f74921i = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m68997d(float f3) {
        if (this.f74915c != f3) {
            this.f74915c = f3;
            this.f74921i = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        if (isActive()) {
            AudioProcessor.AudioFormat audioFormat = this.f74917e;
            this.f74919g = audioFormat;
            AudioProcessor.AudioFormat audioFormat2 = this.f74918f;
            this.f74920h = audioFormat2;
            if (this.f74921i) {
                this.f74922j = new Sonic(audioFormat.f74647a, audioFormat.f74648b, this.f74915c, this.f74916d, audioFormat2.f74647a);
            } else {
                Sonic sonic = this.f74922j;
                if (sonic != null) {
                    sonic.m68989i();
                }
            }
        }
        this.f74925m = AudioProcessor.f74645a;
        this.f74926n = 0L;
        this.f74927o = 0L;
        this.f74928p = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        int iM68991k;
        Sonic sonic = this.f74922j;
        if (sonic != null && (iM68991k = sonic.m68991k()) > 0) {
            if (this.f74923k.capacity() < iM68991k) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM68991k).order(ByteOrder.nativeOrder());
                this.f74923k = byteBufferOrder;
                this.f74924l = byteBufferOrder.asShortBuffer();
            } else {
                this.f74923k.clear();
                this.f74924l.clear();
            }
            sonic.m68990j(this.f74924l);
            this.f74927o += (long) iM68991k;
            this.f74923k.limit(iM68991k);
            this.f74925m = this.f74923k;
        }
        ByteBuffer byteBuffer = this.f74925m;
        this.f74925m = AudioProcessor.f74645a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean isActive() {
        return this.f74918f.f74647a != -1 && (Math.abs(this.f74915c - 1.0f) >= 1.0E-4f || Math.abs(this.f74916d - 1.0f) >= 1.0E-4f || this.f74918f.f74647a != this.f74917e.f74647a);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean isEnded() {
        Sonic sonic;
        return this.f74928p && ((sonic = this.f74922j) == null || sonic.m68991k() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void queueEndOfStream() {
        Sonic sonic = this.f74922j;
        if (sonic != null) {
            sonic.m68993s();
        }
        this.f74928p = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = (Sonic) Assertions.m73586e(this.f74922j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f74926n += (long) iRemaining;
            sonic.m68994t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        this.f74915c = 1.0f;
        this.f74916d = 1.0f;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f74646e;
        this.f74917e = audioFormat;
        this.f74918f = audioFormat;
        this.f74919g = audioFormat;
        this.f74920h = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.f74645a;
        this.f74923k = byteBuffer;
        this.f74924l = byteBuffer.asShortBuffer();
        this.f74925m = byteBuffer;
        this.f74914b = -1;
        this.f74921i = false;
        this.f74922j = null;
        this.f74926n = 0L;
        this.f74927o = 0L;
        this.f74928p = false;
    }
}
