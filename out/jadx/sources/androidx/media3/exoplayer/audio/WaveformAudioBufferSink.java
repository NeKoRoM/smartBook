package androidx.media3.exoplayer.audio;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioMixingUtil;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.ChannelMixingMatrix;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public class WaveformAudioBufferSink implements TeeAudioProcessor.AudioBufferSink {

    /* JADX INFO: renamed from: a */
    private final int f41469a;

    /* JADX INFO: renamed from: b */
    private final Listener f41470b;

    /* JADX INFO: renamed from: c */
    private final SparseArray f41471c;

    /* JADX INFO: renamed from: d */
    private final ByteBuffer f41472d;

    /* JADX INFO: renamed from: e */
    private AudioProcessor.AudioFormat f41473e;

    /* JADX INFO: renamed from: f */
    private AudioProcessor.AudioFormat f41474f;

    /* JADX INFO: renamed from: g */
    private ChannelMixingMatrix f41475g;

    /* JADX INFO: renamed from: h */
    private int f41476h;

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void m34822a(int i3, WaveformBar waveformBar);
    }

    public static class WaveformBar {

        /* JADX INFO: renamed from: a */
        private float f41477a = 1.0f;

        /* JADX INFO: renamed from: b */
        private float f41478b = -1.0f;

        /* JADX INFO: renamed from: c */
        private double f41479c;

        /* JADX INFO: renamed from: d */
        private int f41480d;

        /* JADX INFO: renamed from: a */
        public void m34823a(float f3) {
            Preconditions.m79290d(f3 >= -1.0f && f3 <= 1.0f);
            this.f41477a = Math.min(this.f41477a, f3);
            this.f41478b = Math.max(this.f41478b, f3);
            double d3 = f3;
            this.f41479c += d3 * d3;
            this.f41480d++;
        }

        /* JADX INFO: renamed from: b */
        public int m34824b() {
            return this.f41480d;
        }
    }

    @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
    /* JADX INFO: renamed from: a */
    public void mo34811a(ByteBuffer byteBuffer) {
        Assertions.m32648i(this.f41473e);
        Assertions.m32648i(this.f41474f);
        Assertions.m32648i(this.f41475g);
        while (byteBuffer.hasRemaining()) {
            this.f41472d.rewind();
            AudioMixingUtil.m32512d(byteBuffer, this.f41473e, this.f41472d, this.f41474f, this.f41475g, 1, false);
            this.f41472d.rewind();
            for (int i3 = 0; i3 < this.f41471c.size(); i3++) {
                WaveformBar waveformBar = (WaveformBar) this.f41471c.get(i3);
                waveformBar.m34823a(this.f41472d.getFloat());
                if (waveformBar.m34824b() >= this.f41476h) {
                    this.f41470b.m34822a(i3, waveformBar);
                    this.f41471c.put(i3, new WaveformBar());
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
    /* JADX INFO: renamed from: b */
    public void mo34812b(int i3, int i4, int i5) {
        this.f41476h = i3 / this.f41469a;
        this.f41473e = new AudioProcessor.AudioFormat(i3, i4, i5);
        this.f41474f = new AudioProcessor.AudioFormat(i3, this.f41471c.size(), 4);
        this.f41475g = ChannelMixingMatrix.m32533b(i4, this.f41471c.size());
    }
}
