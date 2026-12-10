package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AudioProcessingPipeline {

    /* JADX INFO: renamed from: a */
    private final ImmutableList f39656a;

    /* JADX INFO: renamed from: b */
    private final List f39657b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f39658c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    private AudioProcessor.AudioFormat f39659d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f39660e;

    /* JADX INFO: renamed from: f */
    private boolean f39661f;

    public AudioProcessingPipeline(ImmutableList immutableList) {
        this.f39656a = immutableList;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39659d = audioFormat;
        this.f39660e = audioFormat;
        this.f39661f = false;
    }

    /* JADX INFO: renamed from: c */
    private int m32513c() {
        return this.f39658c.length - 1;
    }

    /* JADX INFO: renamed from: g */
    private void m32514g(ByteBuffer byteBuffer) {
        boolean z2;
        for (boolean z3 = true; z3; z3 = z2) {
            z2 = false;
            for (int i3 = 0; i3 <= m32513c(); i3++) {
                if (!this.f39658c[i3].hasRemaining()) {
                    AudioProcessor audioProcessor = (AudioProcessor) this.f39657b.get(i3);
                    if (!audioProcessor.isEnded()) {
                        ByteBuffer byteBuffer2 = i3 > 0 ? this.f39658c[i3 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f39662a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.queueInput(byteBuffer2);
                        this.f39658c[i3] = audioProcessor.getOutput();
                        z2 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f39658c[i3].hasRemaining();
                    } else if (!this.f39658c[i3].hasRemaining() && i3 < m32513c()) {
                        ((AudioProcessor) this.f39657b.get(i3 + 1)).queueEndOfStream();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AudioProcessor.AudioFormat m32515a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.equals(AudioProcessor.AudioFormat.f39663e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        for (int i3 = 0; i3 < this.f39656a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f39656a.get(i3);
            AudioProcessor.AudioFormat audioFormatMo32523a = audioProcessor.mo32523a(audioFormat);
            if (audioProcessor.isActive()) {
                Assertions.m32646g(!audioFormatMo32523a.equals(AudioProcessor.AudioFormat.f39663e));
                audioFormat = audioFormatMo32523a;
            }
        }
        this.f39660e = audioFormat;
        return audioFormat;
    }

    /* JADX INFO: renamed from: b */
    public void m32516b() {
        this.f39657b.clear();
        this.f39659d = this.f39660e;
        this.f39661f = false;
        for (int i3 = 0; i3 < this.f39656a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f39656a.get(i3);
            audioProcessor.flush();
            if (audioProcessor.isActive()) {
                this.f39657b.add(audioProcessor);
            }
        }
        this.f39658c = new ByteBuffer[this.f39657b.size()];
        for (int i4 = 0; i4 <= m32513c(); i4++) {
            this.f39658c[i4] = ((AudioProcessor) this.f39657b.get(i4)).getOutput();
        }
    }

    /* JADX INFO: renamed from: d */
    public ByteBuffer m32517d() {
        if (!m32519f()) {
            return AudioProcessor.f39662a;
        }
        ByteBuffer byteBuffer = this.f39658c[m32513c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m32514g(AudioProcessor.f39662a);
        return this.f39658c[m32513c()];
    }

    /* JADX INFO: renamed from: e */
    public boolean m32518e() {
        return this.f39661f && ((AudioProcessor) this.f39657b.get(m32513c())).isEnded() && !this.f39658c[m32513c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioProcessingPipeline)) {
            return false;
        }
        AudioProcessingPipeline audioProcessingPipeline = (AudioProcessingPipeline) obj;
        if (this.f39656a.size() != audioProcessingPipeline.f39656a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f39656a.size(); i3++) {
            if (this.f39656a.get(i3) != audioProcessingPipeline.f39656a.get(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m32519f() {
        return !this.f39657b.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public void m32520h() {
        if (!m32519f() || this.f39661f) {
            return;
        }
        this.f39661f = true;
        ((AudioProcessor) this.f39657b.get(0)).queueEndOfStream();
    }

    public int hashCode() {
        return this.f39656a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m32521i(ByteBuffer byteBuffer) {
        if (!m32519f() || this.f39661f) {
            return;
        }
        m32514g(byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public void m32522j() {
        for (int i3 = 0; i3 < this.f39656a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f39656a.get(i3);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f39658c = new ByteBuffer[0];
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f39663e;
        this.f39659d = audioFormat;
        this.f39660e = audioFormat;
        this.f39661f = false;
    }
}
