package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface AudioSink {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class AudioTrackConfig {

        /* JADX INFO: renamed from: a */
        public final int f41214a;

        /* JADX INFO: renamed from: b */
        public final int f41215b;

        /* JADX INFO: renamed from: c */
        public final int f41216c;

        /* JADX INFO: renamed from: d */
        public final boolean f41217d;

        /* JADX INFO: renamed from: e */
        public final boolean f41218e;

        /* JADX INFO: renamed from: f */
        public final int f41219f;

        public AudioTrackConfig(int i3, int i4, int i5, boolean z2, boolean z3, int i6) {
            this.f41214a = i3;
            this.f41215b = i4;
            this.f41216c = i5;
            this.f41217d = z2;
            this.f41218e = z3;
            this.f41219f = i6;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConfigurationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final Format f41220b;

        public ConfigurationException(String str, Format format) {
            super(str);
            this.f41220b = format;
        }

        public ConfigurationException(Throwable th, Format format) {
            super(th);
            this.f41220b = format;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class InitializationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f41221b;

        /* JADX INFO: renamed from: c */
        public final boolean f41222c;

        /* JADX INFO: renamed from: d */
        public final Format f41223d;

        public InitializationException(int i3, int i4, int i5, int i6, Format format, boolean z2, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i3);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(", ");
            sb.append(i6);
            sb.append(")");
            sb.append(" ");
            sb.append(format);
            sb.append(z2 ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.f41221b = i3;
            this.f41222c = z2;
            this.f41223d = format;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo34607a(Exception exc);

        /* JADX INFO: renamed from: b */
        void mo34608b(long j3);

        /* JADX INFO: renamed from: c */
        void mo34609c();

        /* JADX INFO: renamed from: d */
        void mo34610d();

        /* JADX INFO: renamed from: e */
        void mo34611e();

        /* JADX INFO: renamed from: j */
        void mo34612j(AudioTrackConfig audioTrackConfig);

        /* JADX INFO: renamed from: k */
        void mo34613k(AudioTrackConfig audioTrackConfig);

        void onPositionDiscontinuity();

        void onSkipSilenceEnabledChanged(boolean z2);

        void onUnderrun(int i3, long j3, long j4);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OffloadMode {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SinkFormatSupport {
    }

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* JADX INFO: renamed from: b */
        public final long f41224b;

        /* JADX INFO: renamed from: c */
        public final long f41225c;

        public UnexpectedDiscontinuityException(long j3, long j4) {
            super("Unexpected audio track timestamp discontinuity: expected " + j4 + ", got " + j3);
            this.f41224b = j3;
            this.f41225c = j4;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f41226b;

        /* JADX INFO: renamed from: c */
        public final boolean f41227c;

        /* JADX INFO: renamed from: d */
        public final Format f41228d;

        public WriteException(int i3, Format format, boolean z2) {
            super("AudioTrack write failed: " + i3);
            this.f41227c = z2;
            this.f41226b = i3;
            this.f41228d = format;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo34590a(Format format);

    /* JADX INFO: renamed from: b */
    void mo34591b(PlaybackParameters playbackParameters);

    /* JADX INFO: renamed from: c */
    void mo34592c();

    /* JADX INFO: renamed from: d */
    void mo34593d(AudioDeviceInfo audioDeviceInfo);

    void disableTunneling();

    /* JADX INFO: renamed from: e */
    boolean mo34594e(ByteBuffer byteBuffer, long j3, int i3);

    /* JADX INFO: renamed from: f */
    void mo34595f(long j3);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo34596g(boolean z2);

    long getCurrentPositionUs(boolean z2);

    PlaybackParameters getPlaybackParameters();

    /* JADX INFO: renamed from: h */
    void mo34597h(AudioAttributes audioAttributes);

    void handleDiscontinuity();

    boolean hasPendingData();

    /* JADX INFO: renamed from: i */
    void mo34598i(Listener listener);

    boolean isEnded();

    /* JADX INFO: renamed from: j */
    void mo34599j(int i3);

    /* JADX INFO: renamed from: k */
    void mo34600k(Format format, int i3, int[] iArr);

    /* JADX INFO: renamed from: l */
    int mo34601l(Format format);

    /* JADX INFO: renamed from: m */
    void mo34602m(AuxEffectInfo auxEffectInfo);

    /* JADX INFO: renamed from: n */
    void mo34603n(Clock clock);

    /* JADX INFO: renamed from: o */
    AudioOffloadSupport mo34604o(Format format);

    /* JADX INFO: renamed from: p */
    void mo34605p(int i3, int i4);

    void pause();

    void play();

    void playToEndOfStream();

    /* JADX INFO: renamed from: q */
    void mo34606q(PlayerId playerId);

    void release();

    void reset();

    void setAudioSessionId(int i3);

    void setVolume(float f3);
}
