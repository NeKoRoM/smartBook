package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.AbstractC2740n0;
import androidx.media3.exoplayer.audio.AbstractC2759x;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: h0 */
    public static boolean f74748h0;

    /* JADX INFO: renamed from: i0 */
    private static final Object f74749i0 = new Object();

    /* JADX INFO: renamed from: j0 */
    private static ExecutorService f74750j0;

    /* JADX INFO: renamed from: k0 */
    private static int f74751k0;

    /* JADX INFO: renamed from: A */
    private MediaPositionParameters f74752A;

    /* JADX INFO: renamed from: B */
    private MediaPositionParameters f74753B;

    /* JADX INFO: renamed from: C */
    private PlaybackParameters f74754C;

    /* JADX INFO: renamed from: D */
    private boolean f74755D;

    /* JADX INFO: renamed from: E */
    private ByteBuffer f74756E;

    /* JADX INFO: renamed from: F */
    private int f74757F;

    /* JADX INFO: renamed from: G */
    private long f74758G;

    /* JADX INFO: renamed from: H */
    private long f74759H;

    /* JADX INFO: renamed from: I */
    private long f74760I;

    /* JADX INFO: renamed from: J */
    private long f74761J;

    /* JADX INFO: renamed from: K */
    private int f74762K;

    /* JADX INFO: renamed from: L */
    private boolean f74763L;

    /* JADX INFO: renamed from: M */
    private boolean f74764M;

    /* JADX INFO: renamed from: N */
    private long f74765N;

    /* JADX INFO: renamed from: O */
    private float f74766O;

    /* JADX INFO: renamed from: P */
    private ByteBuffer f74767P;

    /* JADX INFO: renamed from: Q */
    private int f74768Q;

    /* JADX INFO: renamed from: R */
    private ByteBuffer f74769R;

    /* JADX INFO: renamed from: S */
    private byte[] f74770S;

    /* JADX INFO: renamed from: T */
    private int f74771T;

    /* JADX INFO: renamed from: U */
    private boolean f74772U;

    /* JADX INFO: renamed from: V */
    private boolean f74773V;

    /* JADX INFO: renamed from: W */
    private boolean f74774W;

    /* JADX INFO: renamed from: X */
    private boolean f74775X;

    /* JADX INFO: renamed from: Y */
    private int f74776Y;

    /* JADX INFO: renamed from: Z */
    private AuxEffectInfo f74777Z;

    /* JADX INFO: renamed from: a */
    private final Context f74778a;

    /* JADX INFO: renamed from: a0 */
    private AudioDeviceInfoApi23 f74779a0;

    /* JADX INFO: renamed from: b */
    private final com.google.android.exoplayer2.audio.AudioProcessorChain f74780b;

    /* JADX INFO: renamed from: b0 */
    private boolean f74781b0;

    /* JADX INFO: renamed from: c */
    private final boolean f74782c;

    /* JADX INFO: renamed from: c0 */
    private long f74783c0;

    /* JADX INFO: renamed from: d */
    private final ChannelMappingAudioProcessor f74784d;

    /* JADX INFO: renamed from: d0 */
    private long f74785d0;

    /* JADX INFO: renamed from: e */
    private final TrimmingAudioProcessor f74786e;

    /* JADX INFO: renamed from: e0 */
    private boolean f74787e0;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f74788f;

    /* JADX INFO: renamed from: f0 */
    private boolean f74789f0;

    /* JADX INFO: renamed from: g */
    private final ImmutableList f74790g;

    /* JADX INFO: renamed from: g0 */
    private Looper f74791g0;

    /* JADX INFO: renamed from: h */
    private final ConditionVariable f74792h;

    /* JADX INFO: renamed from: i */
    private final AudioTrackPositionTracker f74793i;

    /* JADX INFO: renamed from: j */
    private final ArrayDeque f74794j;

    /* JADX INFO: renamed from: k */
    private final boolean f74795k;

    /* JADX INFO: renamed from: l */
    private final int f74796l;

    /* JADX INFO: renamed from: m */
    private StreamEventCallbackV29 f74797m;

    /* JADX INFO: renamed from: n */
    private final PendingExceptionHolder f74798n;

    /* JADX INFO: renamed from: o */
    private final PendingExceptionHolder f74799o;

    /* JADX INFO: renamed from: p */
    private final AudioTrackBufferSizeProvider f74800p;

    /* JADX INFO: renamed from: q */
    private final ExoPlayer.AudioOffloadListener f74801q;

    /* JADX INFO: renamed from: r */
    private PlayerId f74802r;

    /* JADX INFO: renamed from: s */
    private AudioSink.Listener f74803s;

    /* JADX INFO: renamed from: t */
    private Configuration f74804t;

    /* JADX INFO: renamed from: u */
    private Configuration f74805u;

    /* JADX INFO: renamed from: v */
    private AudioProcessingPipeline f74806v;

    /* JADX INFO: renamed from: w */
    private AudioTrack f74807w;

    /* JADX INFO: renamed from: x */
    private AudioCapabilities f74808x;

    /* JADX INFO: renamed from: y */
    private AudioCapabilitiesReceiver f74809y;

    /* JADX INFO: renamed from: z */
    private AudioAttributes f74810z;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68871a(AudioTrack audioTrack, @Nullable AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            audioTrack.setPreferredDevice(audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.f74811a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68872a(AudioTrack audioTrack, PlayerId playerId) {
            LogSessionId logSessionIdM68574a = playerId.m68574a();
            if (logSessionIdM68574a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM68574a);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class AudioDeviceInfoApi23 {

        /* JADX INFO: renamed from: a */
        public final AudioDeviceInfo f74811a;

        public AudioDeviceInfoApi23(AudioDeviceInfo audioDeviceInfo) {
            this.f74811a = audioDeviceInfo;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Deprecated
    public interface AudioProcessorChain extends com.google.android.exoplayer2.audio.AudioProcessorChain {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface AudioTrackBufferSizeProvider {
        /* JADX INFO: renamed from: a */
        int mo68873a(int i3, int i4, int i5, int i6, int i7, int i8, double d3);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class Configuration {

        /* JADX INFO: renamed from: a */
        public final Format f74812a;

        /* JADX INFO: renamed from: b */
        public final int f74813b;

        /* JADX INFO: renamed from: c */
        public final int f74814c;

        /* JADX INFO: renamed from: d */
        public final int f74815d;

        /* JADX INFO: renamed from: e */
        public final int f74816e;

        /* JADX INFO: renamed from: f */
        public final int f74817f;

        /* JADX INFO: renamed from: g */
        public final int f74818g;

        /* JADX INFO: renamed from: h */
        public final int f74819h;

        /* JADX INFO: renamed from: i */
        public final AudioProcessingPipeline f74820i;

        /* JADX INFO: renamed from: j */
        public final boolean f74821j;

        public Configuration(Format format, int i3, int i4, int i5, int i6, int i7, int i8, int i9, AudioProcessingPipeline audioProcessingPipeline, boolean z2) {
            this.f74812a = format;
            this.f74813b = i3;
            this.f74814c = i4;
            this.f74815d = i5;
            this.f74816e = i6;
            this.f74817f = i7;
            this.f74818g = i8;
            this.f74819h = i9;
            this.f74820i = audioProcessingPipeline;
            this.f74821j = z2;
        }

        /* JADX INFO: renamed from: d */
        private AudioTrack m68874d(boolean z2, AudioAttributes audioAttributes, int i3) {
            int i4 = Util.f80617a;
            if (i4 >= 29) {
                return m68876f(z2, audioAttributes, i3);
            }
            return i4 >= 21 ? m68875e(z2, audioAttributes, i3) : m68877g(audioAttributes, i3);
        }

        /* JADX INFO: renamed from: e */
        private AudioTrack m68875e(boolean z2, AudioAttributes audioAttributes, int i3) {
            return new AudioTrack(m68878i(audioAttributes, z2), DefaultAudioSink.m68827C(this.f74816e, this.f74817f, this.f74818g), this.f74819h, 1, i3);
        }

        /* JADX INFO: renamed from: f */
        private AudioTrack m68876f(boolean z2, AudioAttributes audioAttributes, int i3) {
            return AbstractC2740n0.m34850a().setAudioAttributes(m68878i(audioAttributes, z2)).setAudioFormat(DefaultAudioSink.m68827C(this.f74816e, this.f74817f, this.f74818g)).setTransferMode(1).setBufferSizeInBytes(this.f74819h).setSessionId(i3).setOffloadedPlayback(this.f74814c == 1).build();
        }

        /* JADX INFO: renamed from: g */
        private AudioTrack m68877g(AudioAttributes audioAttributes, int i3) {
            int iM74016c0 = Util.m74016c0(audioAttributes.f74610d);
            return i3 == 0 ? new AudioTrack(iM74016c0, this.f74816e, this.f74817f, this.f74818g, this.f74819h, 1) : new AudioTrack(iM74016c0, this.f74816e, this.f74817f, this.f74818g, this.f74819h, 1, i3);
        }

        /* JADX INFO: renamed from: i */
        private static android.media.AudioAttributes m68878i(AudioAttributes audioAttributes, boolean z2) {
            return z2 ? m68879j() : audioAttributes.m68667b().f74614a;
        }

        /* JADX INFO: renamed from: j */
        private static android.media.AudioAttributes m68879j() {
            return new android.media.AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* JADX INFO: renamed from: a */
        public AudioTrack m68880a(boolean z2, AudioAttributes audioAttributes, int i3) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackM68874d = m68874d(z2, audioAttributes, i3);
                int state = audioTrackM68874d.getState();
                if (state == 1) {
                    return audioTrackM68874d;
                }
                try {
                    audioTrackM68874d.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f74816e, this.f74817f, this.f74819h, this.f74812a, m68885l(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e3) {
                throw new AudioSink.InitializationException(0, this.f74816e, this.f74817f, this.f74819h, this.f74812a, m68885l(), e3);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m68881b(Configuration configuration) {
            return configuration.f74814c == this.f74814c && configuration.f74818g == this.f74818g && configuration.f74816e == this.f74816e && configuration.f74817f == this.f74817f && configuration.f74815d == this.f74815d && configuration.f74821j == this.f74821j;
        }

        /* JADX INFO: renamed from: c */
        public Configuration m68882c(int i3) {
            return new Configuration(this.f74812a, this.f74813b, this.f74814c, this.f74815d, this.f74816e, this.f74817f, this.f74818g, i3, this.f74820i, this.f74821j);
        }

        /* JADX INFO: renamed from: h */
        public long m68883h(long j3) {
            return Util.m73984N0(j3, this.f74816e);
        }

        /* JADX INFO: renamed from: k */
        public long m68884k(long j3) {
            return Util.m73984N0(j3, this.f74812a.f73577B);
        }

        /* JADX INFO: renamed from: l */
        public boolean m68885l() {
            return this.f74814c == 1;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class DefaultAudioProcessorChain implements AudioProcessorChain {

        /* JADX INFO: renamed from: a */
        private final AudioProcessor[] f74822a;

        /* JADX INFO: renamed from: b */
        private final SilenceSkippingAudioProcessor f74823b;

        /* JADX INFO: renamed from: c */
        private final SonicAudioProcessor f74824c;

        @Override // com.google.android.exoplayer2.audio.AudioProcessorChain
        /* JADX INFO: renamed from: a */
        public boolean mo68711a(boolean z2) {
            this.f74823b.m68971q(z2);
            return z2;
        }

        @Override // com.google.android.exoplayer2.audio.AudioProcessorChain
        /* JADX INFO: renamed from: b */
        public PlaybackParameters mo68712b(PlaybackParameters playbackParameters) {
            this.f74824c.m68997d(playbackParameters.f74015b);
            this.f74824c.m68996c(playbackParameters.f74016c);
            return playbackParameters;
        }

        @Override // com.google.android.exoplayer2.audio.AudioProcessorChain
        public AudioProcessor[] getAudioProcessors() {
            return this.f74822a;
        }

        @Override // com.google.android.exoplayer2.audio.AudioProcessorChain
        public long getMediaDuration(long j3) {
            return this.f74824c.m68995b(j3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioProcessorChain
        public long getSkippedOutputFrameCount() {
            return this.f74823b.m68970k();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MediaPositionParameters {

        /* JADX INFO: renamed from: a */
        public final PlaybackParameters f74825a;

        /* JADX INFO: renamed from: b */
        public final long f74826b;

        /* JADX INFO: renamed from: c */
        public final long f74827c;

        private MediaPositionParameters(PlaybackParameters playbackParameters, long j3, long j4) {
            this.f74825a = playbackParameters;
            this.f74826b = j3;
            this.f74827c = j4;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OffloadMode {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputMode {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class PendingExceptionHolder<T extends Exception> {

        /* JADX INFO: renamed from: a */
        private final long f74828a;

        /* JADX INFO: renamed from: b */
        private Exception f74829b;

        /* JADX INFO: renamed from: c */
        private long f74830c;

        /* JADX INFO: renamed from: a */
        public void m68886a() {
            this.f74829b = null;
        }

        /* JADX INFO: renamed from: b */
        public void m68887b(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f74829b == null) {
                this.f74829b = exc;
                this.f74830c = this.f74828a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f74830c) {
                Exception exc2 = this.f74829b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f74829b;
                m68886a();
                throw exc3;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DefaultAudioSink f74831a;

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: b */
        public void mo68793b(long j3) {
            if (this.f74831a.f74803s != null) {
                this.f74831a.f74803s.mo68757b(j3);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onInvalidLatency(long j3) {
            Log.m73742i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onPositionFramesMismatch(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + this.f74831a.m68831G() + ", " + this.f74831a.m68832H();
            if (DefaultAudioSink.f74748h0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m73742i("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onSystemTimeUsMismatch(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + this.f74831a.m68831G() + ", " + this.f74831a.m68832H();
            if (DefaultAudioSink.f74748h0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m73742i("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onUnderrun(int i3, long j3) {
            if (this.f74831a.f74803s != null) {
                this.f74831a.f74803s.onUnderrun(i3, j3, SystemClock.elapsedRealtime() - this.f74831a.f74785d0);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private final class StreamEventCallbackV29 {

        /* JADX INFO: renamed from: a */
        private final Handler f74832a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b */
        private final AudioTrack.StreamEventCallback f74833b;

        public StreamEventCallbackV29() {
            this.f74833b = new AudioTrack.StreamEventCallback() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.StreamEventCallbackV29.1
                @Override // android.media.AudioTrack.StreamEventCallback
                public void onDataRequest(AudioTrack audioTrack, int i3) {
                    if (audioTrack.equals(DefaultAudioSink.this.f74807w) && DefaultAudioSink.this.f74803s != null && DefaultAudioSink.this.f74774W) {
                        DefaultAudioSink.this.f74803s.mo68760e();
                    }
                }

                @Override // android.media.AudioTrack.StreamEventCallback
                public void onTearDown(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.f74807w) && DefaultAudioSink.this.f74803s != null && DefaultAudioSink.this.f74774W) {
                        DefaultAudioSink.this.f74803s.mo68760e();
                    }
                }
            };
        }

        /* JADX INFO: renamed from: a */
        public void m68888a(AudioTrack audioTrack) {
            Handler handler = this.f74832a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC2760x0(handler), this.f74833b);
        }

        /* JADX INFO: renamed from: b */
        public void m68889b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f74833b);
            this.f74832a.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m68825A() throws Exception {
        if (!this.f74806v.m68706f()) {
            ByteBuffer byteBuffer = this.f74769R;
            if (byteBuffer == null) {
                return true;
            }
            m68854e0(byteBuffer, Long.MIN_VALUE);
            return this.f74769R == null;
        }
        this.f74806v.m68707h();
        m68840Q(Long.MIN_VALUE);
        if (!this.f74806v.m68705e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.f74769R;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    /* JADX INFO: renamed from: B */
    private AudioCapabilities m68826B() {
        if (this.f74809y == null && this.f74778a != null) {
            this.f74791g0 = Looper.myLooper();
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.f74778a, new AudioCapabilitiesReceiver.Listener() { // from class: com.google.android.exoplayer2.audio.o
                @Override // com.google.android.exoplayer2.audio.AudioCapabilitiesReceiver.Listener
                /* JADX INFO: renamed from: a */
                public final void mo68699a(AudioCapabilities audioCapabilities) {
                    this.f74972a.m68870O(audioCapabilities);
                }
            });
            this.f74809y = audioCapabilitiesReceiver;
            this.f74808x = audioCapabilitiesReceiver.m68693d();
        }
        return this.f74808x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static AudioFormat m68827C(int i3, int i4, int i5) {
        return new AudioFormat.Builder().setSampleRate(i3).setChannelMask(i4).setEncoding(i5).build();
    }

    /* JADX INFO: renamed from: D */
    private static int m68828D(int i3, int i4, int i5) {
        int minBufferSize = AudioTrack.getMinBufferSize(i3, i4, i5);
        Assertions.m73588g(minBufferSize != -2);
        return minBufferSize;
    }

    /* JADX INFO: renamed from: E */
    private static int m68829E(int i3, ByteBuffer byteBuffer) {
        switch (i3) {
            case 5:
            case 6:
            case 18:
                return Ac3Util.m68653e(byteBuffer);
            case 7:
            case 8:
                return DtsUtil.m68900e(byteBuffer);
            case 9:
                int iM68943m = MpegAudioUtil.m68943m(Util.m73973I(byteBuffer, byteBuffer.position()));
                if (iM68943m != -1) {
                    return iM68943m;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return C13781a.f101803n;
            case 13:
            case 19:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i3);
            case 14:
                int iM68650b = Ac3Util.m68650b(byteBuffer);
                if (iM68650b == -1) {
                    return 0;
                }
                return Ac3Util.m68657i(byteBuffer, iM68650b) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return Ac4Util.m68661c(byteBuffer);
            case 20:
                return OpusUtil.m68957g(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: F */
    private int m68830F(AudioFormat audioFormat, android.media.AudioAttributes audioAttributes) {
        int i3 = Util.f80617a;
        if (i3 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i3 == 30 && Util.f80620d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public long m68831G() {
        Configuration configuration = this.f74805u;
        return configuration.f74814c == 0 ? this.f74758G / ((long) configuration.f74813b) : this.f74759H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public long m68832H() {
        Configuration configuration = this.f74805u;
        return configuration.f74814c == 0 ? this.f74760I / ((long) configuration.f74815d) : this.f74761J;
    }

    /* JADX INFO: renamed from: I */
    private boolean m68833I() throws AudioSink.InitializationException {
        PlayerId playerId;
        if (!this.f74792h.m73630e()) {
            return false;
        }
        AudioTrack audioTrackM68869z = m68869z();
        this.f74807w = audioTrackM68869z;
        if (m68836L(audioTrackM68869z)) {
            m68841R(this.f74807w);
            if (this.f74796l != 3) {
                AudioTrack audioTrack = this.f74807w;
                Format format = this.f74805u.f74812a;
                audioTrack.setOffloadDelayPadding(format.f73579D, format.f73580E);
            }
        }
        int i3 = Util.f80617a;
        if (i3 >= 31 && (playerId = this.f74802r) != null) {
            Api31.m68872a(this.f74807w, playerId);
        }
        this.f74776Y = this.f74807w.getAudioSessionId();
        AudioTrackPositionTracker audioTrackPositionTracker = this.f74793i;
        AudioTrack audioTrack2 = this.f74807w;
        Configuration configuration = this.f74805u;
        audioTrackPositionTracker.m68790r(audioTrack2, configuration.f74814c == 2, configuration.f74818g, configuration.f74815d, configuration.f74819h);
        m68846W();
        int i4 = this.f74777Z.f74706a;
        if (i4 != 0) {
            this.f74807w.attachAuxEffect(i4);
            this.f74807w.setAuxEffectSendLevel(this.f74777Z.f74707b);
        }
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = this.f74779a0;
        if (audioDeviceInfoApi23 != null && i3 >= 23) {
            Api23.m68871a(this.f74807w, audioDeviceInfoApi23);
        }
        this.f74764M = true;
        return true;
    }

    /* JADX INFO: renamed from: J */
    private static boolean m68834J(int i3) {
        return (Util.f80617a >= 24 && i3 == -6) || i3 == -32;
    }

    /* JADX INFO: renamed from: K */
    private boolean m68835K() {
        return this.f74807w != null;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m68836L(AudioTrack audioTrack) {
        return Util.f80617a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m68837M(AudioTrack audioTrack, ConditionVariable conditionVariable) {
        try {
            audioTrack.flush();
            audioTrack.release();
            conditionVariable.m73631f();
            synchronized (f74749i0) {
                try {
                    int i3 = f74751k0 - 1;
                    f74751k0 = i3;
                    if (i3 == 0) {
                        f74750j0.shutdown();
                        f74750j0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            conditionVariable.m73631f();
            synchronized (f74749i0) {
                try {
                    int i4 = f74751k0 - 1;
                    f74751k0 = i4;
                    if (i4 == 0) {
                        f74750j0.shutdown();
                        f74750j0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m68838N() {
        if (this.f74805u.m68885l()) {
            this.f74787e0 = true;
        }
    }

    /* JADX INFO: renamed from: P */
    private void m68839P() {
        if (this.f74773V) {
            return;
        }
        this.f74773V = true;
        this.f74793i.m68783f(m68832H());
        this.f74807w.stop();
        this.f74757F = 0;
    }

    /* JADX INFO: renamed from: Q */
    private void m68840Q(long j3) throws Exception {
        ByteBuffer byteBufferM68704d;
        if (!this.f74806v.m68706f()) {
            ByteBuffer byteBuffer = this.f74767P;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f74645a;
            }
            m68854e0(byteBuffer, j3);
            return;
        }
        while (!this.f74806v.m68705e()) {
            do {
                byteBufferM68704d = this.f74806v.m68704d();
                if (byteBufferM68704d.hasRemaining()) {
                    m68854e0(byteBufferM68704d, j3);
                } else {
                    ByteBuffer byteBuffer2 = this.f74767P;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f74806v.m68708i(this.f74767P);
                    }
                }
            } while (!byteBufferM68704d.hasRemaining());
            return;
        }
    }

    /* JADX INFO: renamed from: R */
    private void m68841R(AudioTrack audioTrack) {
        if (this.f74797m == null) {
            this.f74797m = new StreamEventCallbackV29();
        }
        this.f74797m.m68888a(audioTrack);
    }

    /* JADX INFO: renamed from: S */
    private static void m68842S(final AudioTrack audioTrack, final ConditionVariable conditionVariable) {
        conditionVariable.m73629d();
        synchronized (f74749i0) {
            try {
                if (f74750j0 == null) {
                    f74750j0 = Util.m73962C0("ExoPlayer:AudioTrackReleaseThread");
                }
                f74751k0++;
                f74750j0.execute(new Runnable() { // from class: com.google.android.exoplayer2.audio.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.m68837M(audioTrack, conditionVariable);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: T */
    private void m68843T() {
        this.f74758G = 0L;
        this.f74759H = 0L;
        this.f74760I = 0L;
        this.f74761J = 0L;
        this.f74789f0 = false;
        this.f74762K = 0;
        this.f74753B = new MediaPositionParameters(this.f74754C, 0L, 0L);
        this.f74765N = 0L;
        this.f74752A = null;
        this.f74794j.clear();
        this.f74767P = null;
        this.f74768Q = 0;
        this.f74769R = null;
        this.f74773V = false;
        this.f74772U = false;
        this.f74756E = null;
        this.f74757F = 0;
        this.f74786e.m69008i();
        m68849Z();
    }

    /* JADX INFO: renamed from: U */
    private void m68844U(PlaybackParameters playbackParameters) {
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        if (m68835K()) {
            this.f74752A = mediaPositionParameters;
        } else {
            this.f74753B = mediaPositionParameters;
        }
    }

    /* JADX INFO: renamed from: V */
    private void m68845V() {
        if (m68835K()) {
            try {
                this.f74807w.setPlaybackParams(AbstractC2759x.m34871a().allowDefaults().setSpeed(this.f74754C.f74015b).setPitch(this.f74754C.f74016c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e3) {
                Log.m73743j("DefaultAudioSink", "Failed to set playback params", e3);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.f74807w.getPlaybackParams().getSpeed(), this.f74807w.getPlaybackParams().getPitch());
            this.f74754C = playbackParameters;
            this.f74793i.m68791s(playbackParameters.f74015b);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m68846W() {
        if (m68835K()) {
            if (Util.f80617a >= 21) {
                m68847X(this.f74807w, this.f74766O);
            } else {
                m68848Y(this.f74807w, this.f74766O);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private static void m68847X(AudioTrack audioTrack, float f3) {
        audioTrack.setVolume(f3);
    }

    /* JADX INFO: renamed from: Y */
    private static void m68848Y(AudioTrack audioTrack, float f3) {
        audioTrack.setStereoVolume(f3, f3);
    }

    /* JADX INFO: renamed from: Z */
    private void m68849Z() {
        AudioProcessingPipeline audioProcessingPipeline = this.f74805u.f74820i;
        this.f74806v = audioProcessingPipeline;
        audioProcessingPipeline.m68703b();
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m68850a0() {
        if (!this.f74781b0) {
            Configuration configuration = this.f74805u;
            if (configuration.f74814c == 0 && !m68851b0(configuration.f74812a.f73578C)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m68851b0(int i3) {
        return this.f74782c && Util.m74055s0(i3);
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m68852c0() {
        Configuration configuration = this.f74805u;
        return configuration != null && configuration.f74821j && Util.f80617a >= 23;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m68853d0(Format format, AudioAttributes audioAttributes) {
        int iM73769f;
        int iM73969G;
        int iM68830F;
        if (Util.f80617a < 29 || this.f74796l == 0 || (iM73769f = MimeTypes.m73769f((String) Assertions.m73586e(format.f73597n), format.f73594k)) == 0 || (iM73969G = Util.m73969G(format.f73576A)) == 0 || (iM68830F = m68830F(m68827C(format.f73577B, iM73969G, iM73769f), audioAttributes.m68667b().f74614a)) == 0) {
            return false;
        }
        if (iM68830F == 1) {
            return ((format.f73579D != 0 || format.f73580E != 0) && (this.f74796l == 1)) ? false : true;
        }
        if (iM68830F == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: e0 */
    private void m68854e0(ByteBuffer byteBuffer, long j3) throws Exception {
        int iM68855f0;
        AudioSink.Listener listener;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f74769R;
            if (byteBuffer2 != null) {
                Assertions.m73582a(byteBuffer2 == byteBuffer);
            } else {
                this.f74769R = byteBuffer;
                if (Util.f80617a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f74770S;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f74770S = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f74770S, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f74771T = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Util.f80617a < 21) {
                int iM68781b = this.f74793i.m68781b(this.f74760I);
                if (iM68781b > 0) {
                    iM68855f0 = this.f74807w.write(this.f74770S, this.f74771T, Math.min(iRemaining2, iM68781b));
                    if (iM68855f0 > 0) {
                        this.f74771T += iM68855f0;
                        byteBuffer.position(byteBuffer.position() + iM68855f0);
                    }
                } else {
                    iM68855f0 = 0;
                }
            } else if (this.f74781b0) {
                Assertions.m73588g(j3 != C16907C.TIME_UNSET);
                if (j3 == Long.MIN_VALUE) {
                    j3 = this.f74783c0;
                } else {
                    this.f74783c0 = j3;
                }
                iM68855f0 = m68856g0(this.f74807w, byteBuffer, iRemaining2, j3);
            } else {
                iM68855f0 = m68855f0(this.f74807w, byteBuffer, iRemaining2);
            }
            this.f74785d0 = SystemClock.elapsedRealtime();
            if (iM68855f0 < 0) {
                AudioSink.WriteException writeException = new AudioSink.WriteException(iM68855f0, this.f74805u.f74812a, m68834J(iM68855f0) && this.f74761J > 0);
                AudioSink.Listener listener2 = this.f74803s;
                if (listener2 != null) {
                    listener2.mo68756a(writeException);
                }
                if (writeException.f74660c) {
                    this.f74808x = AudioCapabilities.f74620c;
                    throw writeException;
                }
                this.f74799o.m68887b(writeException);
                return;
            }
            this.f74799o.m68886a();
            if (m68836L(this.f74807w)) {
                if (this.f74761J > 0) {
                    this.f74789f0 = false;
                }
                if (this.f74774W && (listener = this.f74803s) != null && iM68855f0 < iRemaining2 && !this.f74789f0) {
                    listener.mo68759d();
                }
            }
            int i3 = this.f74805u.f74814c;
            if (i3 == 0) {
                this.f74760I += (long) iM68855f0;
            }
            if (iM68855f0 == iRemaining2) {
                if (i3 != 0) {
                    Assertions.m73588g(byteBuffer == this.f74767P);
                    this.f74761J += ((long) this.f74762K) * ((long) this.f74768Q);
                }
                this.f74769R = null;
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    private static int m68855f0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3) {
        return audioTrack.write(byteBuffer, i3, 1);
    }

    /* JADX INFO: renamed from: g0 */
    private int m68856g0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3, long j3) {
        if (Util.f80617a >= 26) {
            return audioTrack.write(byteBuffer, i3, 1, j3 * 1000);
        }
        if (this.f74756E == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f74756E = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f74756E.putInt(1431633921);
        }
        if (this.f74757F == 0) {
            this.f74756E.putInt(4, i3);
            this.f74756E.putLong(8, j3 * 1000);
            this.f74756E.position(0);
            this.f74757F = i3;
        }
        int iRemaining = this.f74756E.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f74756E, iRemaining, 1);
            if (iWrite < 0) {
                this.f74757F = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM68855f0 = m68855f0(audioTrack, byteBuffer, i3);
        if (iM68855f0 < 0) {
            this.f74757F = 0;
            return iM68855f0;
        }
        this.f74757F -= iM68855f0;
        return iM68855f0;
    }

    /* JADX INFO: renamed from: v */
    private void m68865v(long j3) {
        PlaybackParameters playbackParametersMo68712b;
        if (m68852c0()) {
            playbackParametersMo68712b = PlaybackParameters.f74011f;
        } else {
            playbackParametersMo68712b = m68850a0() ? this.f74780b.mo68712b(this.f74754C) : PlaybackParameters.f74011f;
            this.f74754C = playbackParametersMo68712b;
        }
        PlaybackParameters playbackParameters = playbackParametersMo68712b;
        this.f74755D = m68850a0() ? this.f74780b.mo68711a(this.f74755D) : false;
        this.f74794j.add(new MediaPositionParameters(playbackParameters, Math.max(0L, j3), this.f74805u.m68883h(m68832H())));
        m68849Z();
        AudioSink.Listener listener = this.f74803s;
        if (listener != null) {
            listener.onSkipSilenceEnabledChanged(this.f74755D);
        }
    }

    /* JADX INFO: renamed from: w */
    private long m68866w(long j3) {
        while (!this.f74794j.isEmpty() && j3 >= ((MediaPositionParameters) this.f74794j.getFirst()).f74827c) {
            this.f74753B = (MediaPositionParameters) this.f74794j.remove();
        }
        MediaPositionParameters mediaPositionParameters = this.f74753B;
        long j4 = j3 - mediaPositionParameters.f74827c;
        if (mediaPositionParameters.f74825a.equals(PlaybackParameters.f74011f)) {
            return this.f74753B.f74826b + j4;
        }
        if (this.f74794j.isEmpty()) {
            return this.f74753B.f74826b + this.f74780b.getMediaDuration(j4);
        }
        MediaPositionParameters mediaPositionParameters2 = (MediaPositionParameters) this.f74794j.getFirst();
        return mediaPositionParameters2.f74826b - Util.m74001W(mediaPositionParameters2.f74827c - j3, this.f74753B.f74825a.f74015b);
    }

    /* JADX INFO: renamed from: x */
    private long m68867x(long j3) {
        return j3 + this.f74805u.m68883h(this.f74780b.getSkippedOutputFrameCount());
    }

    /* JADX INFO: renamed from: y */
    private AudioTrack m68868y(Configuration configuration) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackM68880a = configuration.m68880a(this.f74781b0, this.f74810z, this.f74776Y);
            ExoPlayer.AudioOffloadListener audioOffloadListener = this.f74801q;
            if (audioOffloadListener != null) {
                audioOffloadListener.mo67276x(m68836L(audioTrackM68880a));
            }
            return audioTrackM68880a;
        } catch (AudioSink.InitializationException e3) {
            AudioSink.Listener listener = this.f74803s;
            if (listener != null) {
                listener.mo68756a(e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: z */
    private AudioTrack m68869z() throws AudioSink.InitializationException {
        try {
            return m68868y((Configuration) Assertions.m73586e(this.f74805u));
        } catch (AudioSink.InitializationException e3) {
            Configuration configuration = this.f74805u;
            if (configuration.f74819h > 1000000) {
                Configuration configurationM68882c = configuration.m68882c(1000000);
                try {
                    AudioTrack audioTrackM68868y = m68868y(configurationM68882c);
                    this.f74805u = configurationM68882c;
                    return audioTrackM68868y;
                } catch (AudioSink.InitializationException e4) {
                    e3.addSuppressed(e4);
                    m68838N();
                    throw e3;
                }
            }
            m68838N();
            throw e3;
        }
    }

    /* JADX INFO: renamed from: O */
    public void m68870O(AudioCapabilities audioCapabilities) {
        Assertions.m73588g(this.f74791g0 == Looper.myLooper());
        if (audioCapabilities.equals(m68826B())) {
            return;
        }
        this.f74808x = audioCapabilities;
        AudioSink.Listener listener = this.f74803s;
        if (listener != null) {
            listener.mo68758c();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: a */
    public boolean mo68743a(Format format) {
        return mo68753k(format) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: b */
    public void mo68744b(PlaybackParameters playbackParameters) {
        this.f74754C = new PlaybackParameters(Util.m74048p(playbackParameters.f74015b, 0.1f, 8.0f), Util.m74048p(playbackParameters.f74016c, 0.1f, 8.0f));
        if (m68852c0()) {
            m68845V();
        } else {
            m68844U(playbackParameters);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: c */
    public void mo68745c() {
        Assertions.m73588g(Util.f80617a >= 21);
        Assertions.m73588g(this.f74775X);
        if (this.f74781b0) {
            return;
        }
        this.f74781b0 = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: d */
    public void mo68746d(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = audioDeviceInfo == null ? null : new AudioDeviceInfoApi23(audioDeviceInfo);
        this.f74779a0 = audioDeviceInfoApi23;
        AudioTrack audioTrack = this.f74807w;
        if (audioTrack != null) {
            Api23.m68871a(audioTrack, audioDeviceInfoApi23);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
        if (this.f74781b0) {
            this.f74781b0 = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: e */
    public boolean mo68747e(ByteBuffer byteBuffer, long j3, int i3) throws Exception {
        ByteBuffer byteBuffer2 = this.f74767P;
        Assertions.m73582a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f74804t != null) {
            if (!m68825A()) {
                return false;
            }
            if (this.f74804t.m68881b(this.f74805u)) {
                this.f74805u = this.f74804t;
                this.f74804t = null;
                if (m68836L(this.f74807w) && this.f74796l != 3) {
                    if (this.f74807w.getPlayState() == 3) {
                        this.f74807w.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.f74807w;
                    Format format = this.f74805u.f74812a;
                    audioTrack.setOffloadDelayPadding(format.f73579D, format.f73580E);
                    this.f74789f0 = true;
                }
            } else {
                m68839P();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            m68865v(j3);
        }
        if (!m68835K()) {
            try {
                if (!m68833I()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e3) {
                if (e3.f74655c) {
                    throw e3;
                }
                this.f74798n.m68887b(e3);
                return false;
            }
        }
        this.f74798n.m68886a();
        if (this.f74764M) {
            this.f74765N = Math.max(0L, j3);
            this.f74763L = false;
            this.f74764M = false;
            if (m68852c0()) {
                m68845V();
            }
            m68865v(j3);
            if (this.f74774W) {
                play();
            }
        }
        if (!this.f74793i.m68787j(m68832H())) {
            return false;
        }
        if (this.f74767P == null) {
            Assertions.m73582a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            Configuration configuration = this.f74805u;
            if (configuration.f74814c != 0 && this.f74762K == 0) {
                int iM68829E = m68829E(configuration.f74818g, byteBuffer);
                this.f74762K = iM68829E;
                if (iM68829E == 0) {
                    return true;
                }
            }
            if (this.f74752A != null) {
                if (!m68825A()) {
                    return false;
                }
                m68865v(j3);
                this.f74752A = null;
            }
            long jM68884k = this.f74765N + this.f74805u.m68884k(m68831G() - this.f74786e.m69007h());
            if (!this.f74763L && Math.abs(jM68884k - j3) > 200000) {
                AudioSink.Listener listener = this.f74803s;
                if (listener != null) {
                    listener.mo68756a(new AudioSink.UnexpectedDiscontinuityException(j3, jM68884k));
                }
                this.f74763L = true;
            }
            if (this.f74763L) {
                if (!m68825A()) {
                    return false;
                }
                long j4 = j3 - jM68884k;
                this.f74765N += j4;
                this.f74763L = false;
                m68865v(j3);
                AudioSink.Listener listener2 = this.f74803s;
                if (listener2 != null && j4 != 0) {
                    listener2.onPositionDiscontinuity();
                }
            }
            if (this.f74805u.f74814c == 0) {
                this.f74758G += (long) byteBuffer.remaining();
            } else {
                this.f74759H += ((long) this.f74762K) * ((long) i3);
            }
            this.f74767P = byteBuffer;
            this.f74768Q = i3;
        }
        m68840Q(j3);
        if (!this.f74767P.hasRemaining()) {
            this.f74767P = null;
            this.f74768Q = 0;
            return true;
        }
        if (!this.f74793i.m68786i(m68832H())) {
            return false;
        }
        Log.m73742i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo68748f(long j3) {
        AbstractC9808m.m69024b(this, j3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (m68835K()) {
            m68843T();
            if (this.f74793i.m68785h()) {
                this.f74807w.pause();
            }
            if (m68836L(this.f74807w)) {
                ((StreamEventCallbackV29) Assertions.m73586e(this.f74797m)).m68889b(this.f74807w);
            }
            if (Util.f80617a < 21 && !this.f74775X) {
                this.f74776Y = 0;
            }
            Configuration configuration = this.f74804t;
            if (configuration != null) {
                this.f74805u = configuration;
                this.f74804t = null;
            }
            this.f74793i.m68789p();
            m68842S(this.f74807w, this.f74792h);
            this.f74807w = null;
        }
        this.f74799o.m68886a();
        this.f74798n.m68886a();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: g */
    public void mo68749g(boolean z2) {
        this.f74755D = z2;
        m68844U(m68852c0() ? PlaybackParameters.f74011f : this.f74754C);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z2) {
        if (!m68835K() || this.f74764M) {
            return Long.MIN_VALUE;
        }
        return m68867x(m68866w(Math.min(this.f74793i.m68782c(z2), this.f74805u.m68883h(m68832H()))));
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return this.f74754C;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: h */
    public void mo68750h(AudioAttributes audioAttributes) {
        if (this.f74810z.equals(audioAttributes)) {
            return;
        }
        this.f74810z = audioAttributes;
        if (this.f74781b0) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        this.f74763L = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        return m68835K() && this.f74793i.m68784g(m68832H());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: i */
    public void mo68751i(PlayerId playerId) {
        this.f74802r = playerId;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        return !m68835K() || (this.f74772U && !hasPendingData());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: j */
    public void mo68752j() {
        if (Util.f80617a < 25) {
            flush();
            return;
        }
        this.f74799o.m68886a();
        this.f74798n.m68886a();
        if (m68835K()) {
            m68843T();
            if (this.f74793i.m68785h()) {
                this.f74807w.pause();
            }
            this.f74807w.flush();
            this.f74793i.m68789p();
            AudioTrackPositionTracker audioTrackPositionTracker = this.f74793i;
            AudioTrack audioTrack = this.f74807w;
            Configuration configuration = this.f74805u;
            audioTrackPositionTracker.m68790r(audioTrack, configuration.f74814c == 2, configuration.f74818g, configuration.f74815d, configuration.f74819h);
            this.f74764M = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: k */
    public int mo68753k(Format format) {
        if (!com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(format.f73597n)) {
            return ((this.f74787e0 || !m68853d0(format, this.f74810z)) && !m68826B().m68684i(format)) ? 0 : 2;
        }
        if (Util.m74057t0(format.f73578C)) {
            int i3 = format.f73578C;
            return (i3 == 2 || (this.f74782c && i3 == 4)) ? 2 : 1;
        }
        Log.m73742i("DefaultAudioSink", "Invalid PCM encoding: " + format.f73578C);
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: l */
    public void mo68754l(AuxEffectInfo auxEffectInfo) {
        if (this.f74777Z.equals(auxEffectInfo)) {
            return;
        }
        int i3 = auxEffectInfo.f74706a;
        float f3 = auxEffectInfo.f74707b;
        AudioTrack audioTrack = this.f74807w;
        if (audioTrack != null) {
            if (this.f74777Z.f74706a != i3) {
                audioTrack.attachAuxEffect(i3);
            }
            if (i3 != 0) {
                this.f74807w.setAuxEffectSendLevel(f3);
            }
        }
        this.f74777Z = auxEffectInfo;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: m */
    public void mo68755m(Format format, int i3, int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessingPipeline audioProcessingPipeline;
        int i4;
        int iIntValue;
        int iM73769f;
        boolean z2;
        int iM74010a0;
        int iM74010a1;
        int i5;
        int[] iArr2;
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(format.f73597n)) {
            Assertions.m73582a(Util.m74057t0(format.f73578C));
            iM74010a0 = Util.m74010a0(format.f73578C, format.f73576A);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (m68851b0(format.f73578C)) {
                builder.m80216k(this.f74790g);
            } else {
                builder.m80216k(this.f74788f);
                builder.m80215j(this.f74780b.getAudioProcessors());
            }
            AudioProcessingPipeline audioProcessingPipeline2 = new AudioProcessingPipeline(builder.m80218m());
            if (audioProcessingPipeline2.equals(this.f74806v)) {
                audioProcessingPipeline2 = this.f74806v;
            }
            this.f74786e.m69009j(format.f73579D, format.f73580E);
            if (Util.f80617a < 21 && format.f73576A == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i6 = 0; i6 < 6; i6++) {
                    iArr2[i6] = i6;
                }
            } else {
                iArr2 = iArr;
            }
            this.f74784d.m68800h(iArr2);
            try {
                AudioProcessor.AudioFormat audioFormatM68702a = audioProcessingPipeline2.m68702a(new AudioProcessor.AudioFormat(format.f73577B, format.f73576A, format.f73578C));
                int i7 = audioFormatM68702a.f74649c;
                int i8 = audioFormatM68702a.f74647a;
                int iM73969G = Util.m73969G(audioFormatM68702a.f74648b);
                iM74010a1 = Util.m74010a0(i7, audioFormatM68702a.f74648b);
                audioProcessingPipeline = audioProcessingPipeline2;
                i4 = i8;
                iIntValue = iM73969G;
                z2 = this.f74795k;
                i5 = 0;
                iM73769f = i7;
            } catch (AudioProcessor.UnhandledAudioFormatException e3) {
                throw new AudioSink.ConfigurationException(e3, format);
            }
        } else {
            AudioProcessingPipeline audioProcessingPipeline3 = new AudioProcessingPipeline(ImmutableList.m80208z());
            int i9 = format.f73577B;
            if (m68853d0(format, this.f74810z)) {
                audioProcessingPipeline = audioProcessingPipeline3;
                i4 = i9;
                iM73769f = MimeTypes.m73769f((String) Assertions.m73586e(format.f73597n), format.f73594k);
                iIntValue = Util.m73969G(format.f73576A);
                iM74010a0 = -1;
                iM74010a1 = -1;
                i5 = 1;
                z2 = true;
            } else {
                Pair pairM68683f = m68826B().m68683f(format);
                if (pairM68683f == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int iIntValue2 = ((Integer) pairM68683f.first).intValue();
                audioProcessingPipeline = audioProcessingPipeline3;
                i4 = i9;
                iIntValue = ((Integer) pairM68683f.second).intValue();
                iM73769f = iIntValue2;
                z2 = this.f74795k;
                iM74010a0 = -1;
                iM74010a1 = -1;
                i5 = 2;
            }
        }
        if (iM73769f == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i5 + ") for: " + format, format);
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i5 + ") for: " + format, format);
        }
        int iMo68873a = i3 != 0 ? i3 : this.f74800p.mo68873a(m68828D(i4, iIntValue, iM73769f), iM73769f, i5, iM74010a1 != -1 ? iM74010a1 : 1, i4, format.f73593j, z2 ? 8.0d : 1.0d);
        this.f74787e0 = false;
        Configuration configuration = new Configuration(format, iM74010a0, i5, iM74010a1, i4, iIntValue, iM73769f, iMo68873a, audioProcessingPipeline, z2);
        if (m68835K()) {
            this.f74804t = configuration;
        } else {
            this.f74805u = configuration;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.f74774W = false;
        if (m68835K() && this.f74793i.m68788o()) {
            this.f74807w.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.f74774W = true;
        if (m68835K()) {
            this.f74793i.m68792t();
            this.f74807w.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() {
        if (!this.f74772U && m68835K() && m68825A()) {
            m68839P();
            this.f74772U = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void release() {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f74809y;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m68694e();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        UnmodifiableIterator it = this.f74788f.iterator();
        while (it.hasNext()) {
            ((AudioProcessor) it.next()).reset();
        }
        UnmodifiableIterator it2 = this.f74790g.iterator();
        while (it2.hasNext()) {
            ((AudioProcessor) it2.next()).reset();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.f74806v;
        if (audioProcessingPipeline != null) {
            audioProcessingPipeline.m68709j();
        }
        this.f74774W = false;
        this.f74787e0 = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int i3) {
        if (this.f74776Y != i3) {
            this.f74776Y = i3;
            this.f74775X = i3 != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f3) {
        if (this.f74766O != f3) {
            this.f74766O = f3;
            m68846W();
        }
    }
}
