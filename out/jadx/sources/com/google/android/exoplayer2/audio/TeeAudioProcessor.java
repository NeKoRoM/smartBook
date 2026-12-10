package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class TeeAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final AudioBufferSink f74929i;

    /* JADX INFO: loaded from: classes5.dex */
    public interface AudioBufferSink {
        /* JADX INFO: renamed from: a */
        void mo68999a(ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: b */
        void mo69000b(int i3, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class WavFileAudioBufferSink implements AudioBufferSink {

        /* JADX INFO: renamed from: a */
        private final String f74930a;

        /* JADX INFO: renamed from: b */
        private final byte[] f74931b;

        /* JADX INFO: renamed from: c */
        private final ByteBuffer f74932c;

        /* JADX INFO: renamed from: d */
        private int f74933d;

        /* JADX INFO: renamed from: e */
        private int f74934e;

        /* JADX INFO: renamed from: f */
        private int f74935f;

        /* JADX INFO: renamed from: g */
        private RandomAccessFile f74936g;

        /* JADX INFO: renamed from: h */
        private int f74937h;

        /* JADX INFO: renamed from: i */
        private int f74938i;

        /* JADX INFO: renamed from: c */
        private String m69001c() {
            String str = this.f74930a;
            int i3 = this.f74937h;
            this.f74937h = i3 + 1;
            return Util.m73963D("%s-%04d.wav", str, Integer.valueOf(i3));
        }

        /* JADX INFO: renamed from: d */
        private void m69002d() throws IOException {
            if (this.f74936g != null) {
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(m69001c(), "rw");
            m69005g(randomAccessFile);
            this.f74936g = randomAccessFile;
            this.f74938i = 44;
        }

        /* JADX INFO: renamed from: e */
        private void m69003e() {
            RandomAccessFile randomAccessFile = this.f74936g;
            if (randomAccessFile == null) {
                return;
            }
            try {
                this.f74932c.clear();
                this.f74932c.putInt(this.f74938i - 8);
                randomAccessFile.seek(4L);
                randomAccessFile.write(this.f74931b, 0, 4);
                this.f74932c.clear();
                this.f74932c.putInt(this.f74938i - 44);
                randomAccessFile.seek(40L);
                randomAccessFile.write(this.f74931b, 0, 4);
            } catch (IOException e3) {
                Log.m73743j("WaveFileAudioBufferSink", "Error updating file size", e3);
            }
            try {
                randomAccessFile.close();
            } finally {
                this.f74936g = null;
            }
        }

        /* JADX INFO: renamed from: f */
        private void m69004f(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = (RandomAccessFile) Assertions.m73586e(this.f74936g);
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.f74931b.length);
                byteBuffer.get(this.f74931b, 0, iMin);
                randomAccessFile.write(this.f74931b, 0, iMin);
                this.f74938i += iMin;
            }
        }

        /* JADX INFO: renamed from: g */
        private void m69005g(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(1380533830);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(1463899717);
            randomAccessFile.writeInt(1718449184);
            this.f74932c.clear();
            this.f74932c.putInt(16);
            this.f74932c.putShort((short) WavUtil.m69011b(this.f74935f));
            this.f74932c.putShort((short) this.f74934e);
            this.f74932c.putInt(this.f74933d);
            int iM74010a0 = Util.m74010a0(this.f74935f, this.f74934e);
            this.f74932c.putInt(this.f74933d * iM74010a0);
            this.f74932c.putShort((short) iM74010a0);
            this.f74932c.putShort((short) ((iM74010a0 * 8) / this.f74934e));
            randomAccessFile.write(this.f74931b, 0, this.f74932c.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        @Override // com.google.android.exoplayer2.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: a */
        public void mo68999a(ByteBuffer byteBuffer) {
            try {
                m69002d();
                m69004f(byteBuffer);
            } catch (IOException e3) {
                Log.m73737d("WaveFileAudioBufferSink", "Error writing data", e3);
            }
        }

        @Override // com.google.android.exoplayer2.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: b */
        public void mo69000b(int i3, int i4, int i5) {
            try {
                m69003e();
            } catch (IOException e3) {
                Log.m73737d("WaveFileAudioBufferSink", "Error resetting", e3);
            }
            this.f74933d = i3;
            this.f74934e = i4;
            this.f74935f = i5;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m68998h() {
        if (isActive()) {
            AudioBufferSink audioBufferSink = this.f74929i;
            AudioProcessor.AudioFormat audioFormat = this.f74708b;
            audioBufferSink.mo69000b(audioFormat.f74647a, audioFormat.f74648b, audioFormat.f74649c);
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) {
        return audioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo68796d() {
        m68998h();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo68797e() {
        m68998h();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo68798f() {
        m68998h();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.f74929i.mo68999a(byteBuffer.asReadOnlyBuffer());
        m68799g(iRemaining).put(byteBuffer).flip();
    }
}
