package androidx.media3.common.audio;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public interface AudioProcessor {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f39662a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: loaded from: classes8.dex */
    public static final class AudioFormat {

        /* JADX INFO: renamed from: e */
        public static final AudioFormat f39663e = new AudioFormat(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f39664a;

        /* JADX INFO: renamed from: b */
        public final int f39665b;

        /* JADX INFO: renamed from: c */
        public final int f39666c;

        /* JADX INFO: renamed from: d */
        public final int f39667d;

        public AudioFormat(int i3, int i4, int i5) {
            this.f39664a = i3;
            this.f39665b = i4;
            this.f39666c = i5;
            this.f39667d = Util.m33035w0(i5) ? Util.m32991f0(i5, i4) : -1;
        }

        public AudioFormat(Format format) {
            this(format.f38926B, format.f38925A, format.f38927C);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioFormat)) {
                return false;
            }
            AudioFormat audioFormat = (AudioFormat) obj;
            return this.f39664a == audioFormat.f39664a && this.f39665b == audioFormat.f39665b && this.f39666c == audioFormat.f39666c;
        }

        public int hashCode() {
            return Objects.m79273b(Integer.valueOf(this.f39664a), Integer.valueOf(this.f39665b), Integer.valueOf(this.f39666c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f39664a + ", channelCount=" + this.f39665b + ", encoding=" + this.f39666c + ']';
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class UnhandledAudioFormatException extends Exception {

        /* JADX INFO: renamed from: b */
        public final AudioFormat f39668b;

        public UnhandledAudioFormatException(AudioFormat audioFormat) {
            this("Unhandled input format:", audioFormat);
        }

        public UnhandledAudioFormatException(String str, AudioFormat audioFormat) {
            super(str + " " + audioFormat);
            this.f39668b = audioFormat;
        }
    }

    /* JADX INFO: renamed from: a */
    AudioFormat mo32523a(AudioFormat audioFormat);

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
