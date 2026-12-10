package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.WavUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class TeeAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final AudioBufferSink f41451i;

    public interface AudioBufferSink {
        /* JADX INFO: renamed from: a */
        void mo34811a(ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: b */
        void mo34812b(int i3, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class WavFileAudioBufferSink implements AudioBufferSink {

        /* JADX INFO: renamed from: a */
        private final String f41452a;

        /* JADX INFO: renamed from: b */
        private final byte[] f41453b;

        /* JADX INFO: renamed from: c */
        private final ByteBuffer f41454c;

        /* JADX INFO: renamed from: d */
        private int f41455d;

        /* JADX INFO: renamed from: e */
        private int f41456e;

        /* JADX INFO: renamed from: f */
        private int f41457f;

        /* JADX INFO: renamed from: g */
        private RandomAccessFile f41458g;

        /* JADX INFO: renamed from: h */
        private int f41459h;

        /* JADX INFO: renamed from: i */
        private int f41460i;

        /* JADX INFO: renamed from: c */
        private String m34813c() {
            String str = this.f41452a;
            int i3 = this.f41459h;
            this.f41459h = i3 + 1;
            return Util.m32927C("%s-%04d.wav", str, Integer.valueOf(i3));
        }

        /* JADX INFO: renamed from: d */
        private void m34814d() throws IOException {
            if (this.f41458g != null) {
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(m34813c(), "rw");
            m34817g(randomAccessFile);
            this.f41458g = randomAccessFile;
            this.f41460i = 44;
        }

        /* JADX INFO: renamed from: e */
        private void m34815e() {
            RandomAccessFile randomAccessFile = this.f41458g;
            if (randomAccessFile == null) {
                return;
            }
            try {
                this.f41454c.clear();
                this.f41454c.putInt(this.f41460i - 8);
                randomAccessFile.seek(4L);
                randomAccessFile.write(this.f41453b, 0, 4);
                this.f41454c.clear();
                this.f41454c.putInt(this.f41460i - 44);
                randomAccessFile.seek(40L);
                randomAccessFile.write(this.f41453b, 0, 4);
            } catch (IOException e3) {
                Log.m32768j("WaveFileAudioBufferSink", "Error updating file size", e3);
            }
            try {
                randomAccessFile.close();
            } finally {
                this.f41458g = null;
            }
        }

        /* JADX INFO: renamed from: f */
        private void m34816f(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = (RandomAccessFile) Assertions.m32644e(this.f41458g);
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.f41453b.length);
                byteBuffer.get(this.f41453b, 0, iMin);
                randomAccessFile.write(this.f41453b, 0, iMin);
                this.f41460i += iMin;
            }
        }

        /* JADX INFO: renamed from: g */
        private void m34817g(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(1380533830);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(1463899717);
            randomAccessFile.writeInt(1718449184);
            this.f41454c.clear();
            this.f41454c.putInt(16);
            this.f41454c.putShort((short) WavUtil.m37349b(this.f41457f));
            this.f41454c.putShort((short) this.f41456e);
            this.f41454c.putInt(this.f41455d);
            int iM32991f0 = Util.m32991f0(this.f41457f, this.f41456e);
            this.f41454c.putInt(this.f41455d * iM32991f0);
            this.f41454c.putShort((short) iM32991f0);
            this.f41454c.putShort((short) ((iM32991f0 * 8) / this.f41456e));
            randomAccessFile.write(this.f41453b, 0, this.f41454c.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: a */
        public void mo34811a(ByteBuffer byteBuffer) {
            try {
                m34814d();
                m34816f(byteBuffer);
            } catch (IOException e3) {
                Log.m32762d("WaveFileAudioBufferSink", "Error writing data", e3);
            }
        }

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: b */
        public void mo34812b(int i3, int i4, int i5) {
            try {
                m34815e();
            } catch (IOException e3) {
                Log.m32762d("WaveFileAudioBufferSink", "Error resetting", e3);
            }
            this.f41455d = i3;
            this.f41456e = i4;
            this.f41457f = i5;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m34810h() {
        if (isActive()) {
            AudioBufferSink audioBufferSink = this.f41451i;
            AudioProcessor.AudioFormat audioFormat = this.f39669b;
            audioBufferSink.mo34812b(audioFormat.f39664a, audioFormat.f39665b, audioFormat.f39666c);
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) {
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
        m34810h();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo32529e() {
        m34810h();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
        m34810h();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.f41451i.mo34811a(Util.m32923A(byteBuffer));
        m32531g(iRemaining).put(byteBuffer).flip();
    }
}
