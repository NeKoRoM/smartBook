package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class BaseAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: b */
    protected AudioProcessor.AudioFormat f74708b;

    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat f74709c;

    /* JADX INFO: renamed from: d */
    private AudioProcessor.AudioFormat f74710d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f74711e;

    /* JADX INFO: renamed from: f */
    private ByteBuffer f74712f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f74713g;

    /* JADX INFO: renamed from: h */
    private boolean f74714h;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* JADX INFO: renamed from: a */
    public final AudioProcessor.AudioFormat mo68710a(AudioProcessor.AudioFormat audioFormat) {
        this.f74710d = audioFormat;
        this.f74711e = mo68795c(audioFormat);
        return isActive() ? this.f74711e : AudioProcessor.AudioFormat.f74646e;
    }

    /* JADX INFO: renamed from: b */
    protected final boolean m68794b() {
        return this.f74713g.hasRemaining();
    }

    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) {
        return AudioProcessor.AudioFormat.f74646e;
    }

    /* JADX INFO: renamed from: d */
    protected void mo68796d() {
    }

    /* JADX INFO: renamed from: e */
    protected void mo68797e() {
    }

    /* JADX INFO: renamed from: f */
    protected void mo68798f() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f74713g = AudioProcessor.f74645a;
        this.f74714h = false;
        this.f74708b = this.f74710d;
        this.f74709c = this.f74711e;
        mo68796d();
    }

    /* JADX INFO: renamed from: g */
    protected final ByteBuffer m68799g(int i3) {
        if (this.f74712f.capacity() < i3) {
            this.f74712f = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.f74712f.clear();
        }
        ByteBuffer byteBuffer = this.f74712f;
        this.f74713g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f74713g;
        this.f74713g = AudioProcessor.f74645a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f74711e != AudioProcessor.AudioFormat.f74646e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return this.f74714h && this.f74713g == AudioProcessor.f74645a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.f74714h = true;
        mo68797e();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f74712f = AudioProcessor.f74645a;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f74646e;
        this.f74710d = audioFormat;
        this.f74711e = audioFormat;
        this.f74708b = audioFormat;
        this.f74709c = audioFormat;
        mo68798f();
    }
}
