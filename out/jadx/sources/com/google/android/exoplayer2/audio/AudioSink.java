package com.google.android.exoplayer2.audio;

import android.media.AudioDeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface AudioSink {

    /* JADX INFO: loaded from: classes8.dex */
    public static final class ConfigurationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final Format f74653b;

        public ConfigurationException(String str, Format format) {
            super(str);
            this.f74653b = format;
        }

        public ConfigurationException(Throwable th, Format format) {
            super(th);
            this.f74653b = format;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class InitializationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f74654b;

        /* JADX INFO: renamed from: c */
        public final boolean f74655c;

        /* JADX INFO: renamed from: d */
        public final Format f74656d;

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
            this.f74654b = i3;
            this.f74655c = z2;
            this.f74656d = format;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo68756a(Exception exc);

        /* JADX INFO: renamed from: b */
        void mo68757b(long j3);

        /* JADX INFO: renamed from: c */
        void mo68758c();

        /* JADX INFO: renamed from: d */
        void mo68759d();

        /* JADX INFO: renamed from: e */
        void mo68760e();

        void onPositionDiscontinuity();

        void onSkipSilenceEnabledChanged(boolean z2);

        void onUnderrun(int i3, long j3, long j4);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SinkFormatSupport {
    }

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* JADX INFO: renamed from: b */
        public final long f74657b;

        /* JADX INFO: renamed from: c */
        public final long f74658c;

        public UnexpectedDiscontinuityException(long j3, long j4) {
            super("Unexpected audio track timestamp discontinuity: expected " + j4 + ", got " + j3);
            this.f74657b = j3;
            this.f74658c = j4;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f74659b;

        /* JADX INFO: renamed from: c */
        public final boolean f74660c;

        /* JADX INFO: renamed from: d */
        public final Format f74661d;

        public WriteException(int i3, Format format, boolean z2) {
            super("AudioTrack write failed: " + i3);
            this.f74660c = z2;
            this.f74659b = i3;
            this.f74661d = format;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo68743a(Format format);

    /* JADX INFO: renamed from: b */
    void mo68744b(PlaybackParameters playbackParameters);

    /* JADX INFO: renamed from: c */
    void mo68745c();

    /* JADX INFO: renamed from: d */
    void mo68746d(AudioDeviceInfo audioDeviceInfo);

    void disableTunneling();

    /* JADX INFO: renamed from: e */
    boolean mo68747e(ByteBuffer byteBuffer, long j3, int i3);

    /* JADX INFO: renamed from: f */
    void mo68748f(long j3);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo68749g(boolean z2);

    long getCurrentPositionUs(boolean z2);

    PlaybackParameters getPlaybackParameters();

    /* JADX INFO: renamed from: h */
    void mo68750h(AudioAttributes audioAttributes);

    void handleDiscontinuity();

    boolean hasPendingData();

    /* JADX INFO: renamed from: i */
    void mo68751i(PlayerId playerId);

    boolean isEnded();

    /* JADX INFO: renamed from: j */
    void mo68752j();

    /* JADX INFO: renamed from: k */
    int mo68753k(Format format);

    /* JADX INFO: renamed from: l */
    void mo68754l(AuxEffectInfo auxEffectInfo);

    /* JADX INFO: renamed from: m */
    void mo68755m(Format format, int i3, int[] iArr);

    void pause();

    void play();

    void playToEndOfStream();

    void release();

    void reset();

    void setAudioSessionId(int i3);

    void setVolume(float f3);
}
