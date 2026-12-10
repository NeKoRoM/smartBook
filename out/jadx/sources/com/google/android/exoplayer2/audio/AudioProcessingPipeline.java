package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class AudioProcessingPipeline {

    /* JADX INFO: renamed from: a */
    private final ImmutableList f74639a;

    /* JADX INFO: renamed from: b */
    private final List f74640b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f74641c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    private AudioProcessor.AudioFormat f74642d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f74643e;

    /* JADX INFO: renamed from: f */
    private boolean f74644f;

    public AudioProcessingPipeline(ImmutableList immutableList) {
        this.f74639a = immutableList;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f74646e;
        this.f74642d = audioFormat;
        this.f74643e = audioFormat;
        this.f74644f = false;
    }

    /* JADX INFO: renamed from: c */
    private int m68700c() {
        return this.f74641c.length - 1;
    }

    /* JADX INFO: renamed from: g */
    private void m68701g(ByteBuffer byteBuffer) {
        boolean z2;
        for (boolean z3 = true; z3; z3 = z2) {
            z2 = false;
            for (int i3 = 0; i3 <= m68700c(); i3++) {
                if (!this.f74641c[i3].hasRemaining()) {
                    AudioProcessor audioProcessor = (AudioProcessor) this.f74640b.get(i3);
                    if (!audioProcessor.isEnded()) {
                        ByteBuffer byteBuffer2 = i3 > 0 ? this.f74641c[i3 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f74645a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.queueInput(byteBuffer2);
                        this.f74641c[i3] = audioProcessor.getOutput();
                        z2 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f74641c[i3].hasRemaining();
                    } else if (!this.f74641c[i3].hasRemaining() && i3 < m68700c()) {
                        ((AudioProcessor) this.f74640b.get(i3 + 1)).queueEndOfStream();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AudioProcessor.AudioFormat m68702a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.equals(AudioProcessor.AudioFormat.f74646e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        for (int i3 = 0; i3 < this.f74639a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f74639a.get(i3);
            AudioProcessor.AudioFormat audioFormatMo68710a = audioProcessor.mo68710a(audioFormat);
            if (audioProcessor.isActive()) {
                Assertions.m73588g(!audioFormatMo68710a.equals(AudioProcessor.AudioFormat.f74646e));
                audioFormat = audioFormatMo68710a;
            }
        }
        this.f74643e = audioFormat;
        return audioFormat;
    }

    /* JADX INFO: renamed from: b */
    public void m68703b() {
        this.f74640b.clear();
        this.f74642d = this.f74643e;
        this.f74644f = false;
        for (int i3 = 0; i3 < this.f74639a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f74639a.get(i3);
            audioProcessor.flush();
            if (audioProcessor.isActive()) {
                this.f74640b.add(audioProcessor);
            }
        }
        this.f74641c = new ByteBuffer[this.f74640b.size()];
        for (int i4 = 0; i4 <= m68700c(); i4++) {
            this.f74641c[i4] = ((AudioProcessor) this.f74640b.get(i4)).getOutput();
        }
    }

    /* JADX INFO: renamed from: d */
    public ByteBuffer m68704d() {
        if (!m68706f()) {
            return AudioProcessor.f74645a;
        }
        ByteBuffer byteBuffer = this.f74641c[m68700c()];
        if (!byteBuffer.hasRemaining()) {
            m68701g(AudioProcessor.f74645a);
        }
        return byteBuffer;
    }

    /* JADX INFO: renamed from: e */
    public boolean m68705e() {
        return this.f74644f && ((AudioProcessor) this.f74640b.get(m68700c())).isEnded() && !this.f74641c[m68700c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioProcessingPipeline)) {
            return false;
        }
        AudioProcessingPipeline audioProcessingPipeline = (AudioProcessingPipeline) obj;
        if (this.f74639a.size() != audioProcessingPipeline.f74639a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f74639a.size(); i3++) {
            if (this.f74639a.get(i3) != audioProcessingPipeline.f74639a.get(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m68706f() {
        return !this.f74640b.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public void m68707h() {
        if (!m68706f() || this.f74644f) {
            return;
        }
        this.f74644f = true;
        ((AudioProcessor) this.f74640b.get(0)).queueEndOfStream();
    }

    public int hashCode() {
        return this.f74639a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m68708i(ByteBuffer byteBuffer) {
        if (!m68706f() || this.f74644f) {
            return;
        }
        m68701g(byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public void m68709j() {
        for (int i3 = 0; i3 < this.f74639a.size(); i3++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f74639a.get(i3);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f74641c = new ByteBuffer[0];
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f74646e;
        this.f74642d = audioFormat;
        this.f74643e = audioFormat;
        this.f74644f = false;
    }
}
