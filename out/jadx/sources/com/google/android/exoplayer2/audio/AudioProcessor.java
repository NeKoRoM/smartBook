package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface AudioProcessor {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f74645a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: loaded from: classes7.dex */
    public static final class AudioFormat {

        /* JADX INFO: renamed from: e */
        public static final AudioFormat f74646e = new AudioFormat(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f74647a;

        /* JADX INFO: renamed from: b */
        public final int f74648b;

        /* JADX INFO: renamed from: c */
        public final int f74649c;

        /* JADX INFO: renamed from: d */
        public final int f74650d;

        public AudioFormat(int i3, int i4, int i5) {
            this.f74647a = i3;
            this.f74648b = i4;
            this.f74649c = i5;
            this.f74650d = Util.m74057t0(i5) ? Util.m74010a0(i5, i4) : -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioFormat)) {
                return false;
            }
            AudioFormat audioFormat = (AudioFormat) obj;
            return this.f74647a == audioFormat.f74647a && this.f74648b == audioFormat.f74648b && this.f74649c == audioFormat.f74649c;
        }

        public int hashCode() {
            return Objects.m79273b(Integer.valueOf(this.f74647a), Integer.valueOf(this.f74648b), Integer.valueOf(this.f74649c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f74647a + ", channelCount=" + this.f74648b + ", encoding=" + this.f74649c + ']';
        }
    }

    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(AudioFormat audioFormat) {
            this("Unhandled input format:", audioFormat);
        }

        public UnhandledAudioFormatException(String str, AudioFormat audioFormat) {
            super(str + " " + audioFormat);
        }
    }

    /* JADX INFO: renamed from: a */
    AudioFormat mo68710a(AudioFormat audioFormat);

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
