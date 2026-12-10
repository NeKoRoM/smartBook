package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.ToInt16PcmAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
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
@UnstableApi
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: i0 */
    public static boolean f41304i0;

    /* JADX INFO: renamed from: j0 */
    private static final Object f41305j0 = new Object();

    /* JADX INFO: renamed from: k0 */
    private static ExecutorService f41306k0;

    /* JADX INFO: renamed from: l0 */
    private static int f41307l0;

    /* JADX INFO: renamed from: A */
    private AudioAttributes f41308A;

    /* JADX INFO: renamed from: B */
    private MediaPositionParameters f41309B;

    /* JADX INFO: renamed from: C */
    private MediaPositionParameters f41310C;

    /* JADX INFO: renamed from: D */
    private PlaybackParameters f41311D;

    /* JADX INFO: renamed from: E */
    private boolean f41312E;

    /* JADX INFO: renamed from: F */
    private ByteBuffer f41313F;

    /* JADX INFO: renamed from: G */
    private int f41314G;

    /* JADX INFO: renamed from: H */
    private long f41315H;

    /* JADX INFO: renamed from: I */
    private long f41316I;

    /* JADX INFO: renamed from: J */
    private long f41317J;

    /* JADX INFO: renamed from: K */
    private long f41318K;

    /* JADX INFO: renamed from: L */
    private int f41319L;

    /* JADX INFO: renamed from: M */
    private boolean f41320M;

    /* JADX INFO: renamed from: N */
    private boolean f41321N;

    /* JADX INFO: renamed from: O */
    private long f41322O;

    /* JADX INFO: renamed from: P */
    private float f41323P;

    /* JADX INFO: renamed from: Q */
    private ByteBuffer f41324Q;

    /* JADX INFO: renamed from: R */
    private int f41325R;

    /* JADX INFO: renamed from: S */
    private ByteBuffer f41326S;

    /* JADX INFO: renamed from: T */
    private byte[] f41327T;

    /* JADX INFO: renamed from: U */
    private int f41328U;

    /* JADX INFO: renamed from: V */
    private boolean f41329V;

    /* JADX INFO: renamed from: W */
    private boolean f41330W;

    /* JADX INFO: renamed from: X */
    private boolean f41331X;

    /* JADX INFO: renamed from: Y */
    private boolean f41332Y;

    /* JADX INFO: renamed from: Z */
    private int f41333Z;

    /* JADX INFO: renamed from: a */
    private final Context f41334a;

    /* JADX INFO: renamed from: a0 */
    private AuxEffectInfo f41335a0;

    /* JADX INFO: renamed from: b */
    private final androidx.media3.common.audio.AudioProcessorChain f41336b;

    /* JADX INFO: renamed from: b0 */
    private AudioDeviceInfoApi23 f41337b0;

    /* JADX INFO: renamed from: c */
    private final boolean f41338c;

    /* JADX INFO: renamed from: c0 */
    private boolean f41339c0;

    /* JADX INFO: renamed from: d */
    private final ChannelMappingAudioProcessor f41340d;

    /* JADX INFO: renamed from: d0 */
    private long f41341d0;

    /* JADX INFO: renamed from: e */
    private final TrimmingAudioProcessor f41342e;

    /* JADX INFO: renamed from: e0 */
    private long f41343e0;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f41344f;

    /* JADX INFO: renamed from: f0 */
    private boolean f41345f0;

    /* JADX INFO: renamed from: g */
    private final ImmutableList f41346g;

    /* JADX INFO: renamed from: g0 */
    private boolean f41347g0;

    /* JADX INFO: renamed from: h */
    private final ConditionVariable f41348h;

    /* JADX INFO: renamed from: h0 */
    private Looper f41349h0;

    /* JADX INFO: renamed from: i */
    private final AudioTrackPositionTracker f41350i;

    /* JADX INFO: renamed from: j */
    private final ArrayDeque f41351j;

    /* JADX INFO: renamed from: k */
    private final boolean f41352k;

    /* JADX INFO: renamed from: l */
    private int f41353l;

    /* JADX INFO: renamed from: m */
    private StreamEventCallbackV29 f41354m;

    /* JADX INFO: renamed from: n */
    private final PendingExceptionHolder f41355n;

    /* JADX INFO: renamed from: o */
    private final PendingExceptionHolder f41356o;

    /* JADX INFO: renamed from: p */
    private final AudioTrackBufferSizeProvider f41357p;

    /* JADX INFO: renamed from: q */
    private final AudioOffloadSupportProvider f41358q;

    /* JADX INFO: renamed from: r */
    private final ExoPlayer.AudioOffloadListener f41359r;

    /* JADX INFO: renamed from: s */
    private PlayerId f41360s;

    /* JADX INFO: renamed from: t */
    private AudioSink.Listener f41361t;

    /* JADX INFO: renamed from: u */
    private Configuration f41362u;

    /* JADX INFO: renamed from: v */
    private Configuration f41363v;

    /* JADX INFO: renamed from: w */
    private AudioProcessingPipeline f41364w;

    /* JADX INFO: renamed from: x */
    private AudioTrack f41365x;

    /* JADX INFO: renamed from: y */
    private AudioCapabilities f41366y;

    /* JADX INFO: renamed from: z */
    private AudioCapabilitiesReceiver f41367z;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m34718a(AudioTrack audioTrack, @Nullable AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            audioTrack.setPreferredDevice(audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.f41368a);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m34719a(AudioTrack audioTrack, PlayerId playerId) {
            LogSessionId logSessionIdM34397a = playerId.m34397a();
            if (logSessionIdM34397a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM34397a);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class AudioDeviceInfoApi23 {

        /* JADX INFO: renamed from: a */
        public final AudioDeviceInfo f41368a;

        public AudioDeviceInfoApi23(AudioDeviceInfo audioDeviceInfo) {
            this.f41368a = audioDeviceInfo;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface AudioOffloadSupportProvider {
        /* JADX INFO: renamed from: a */
        AudioOffloadSupport mo34671a(Format format, AudioAttributes audioAttributes);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Deprecated
    public interface AudioProcessorChain extends androidx.media3.common.audio.AudioProcessorChain {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface AudioTrackBufferSizeProvider {

        /* JADX INFO: renamed from: a */
        public static final AudioTrackBufferSizeProvider f41369a = new DefaultAudioTrackBufferSizeProvider.Builder().m34762h();

        /* JADX INFO: renamed from: a */
        int mo34720a(int i3, int i4, int i5, int i6, int i7, int i8, double d3);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final Context f41370a;

        /* JADX INFO: renamed from: c */
        private androidx.media3.common.audio.AudioProcessorChain f41372c;

        /* JADX INFO: renamed from: d */
        private boolean f41373d;

        /* JADX INFO: renamed from: e */
        private boolean f41374e;

        /* JADX INFO: renamed from: f */
        private boolean f41375f;

        /* JADX INFO: renamed from: h */
        private AudioOffloadSupportProvider f41377h;

        /* JADX INFO: renamed from: i */
        private ExoPlayer.AudioOffloadListener f41378i;

        /* JADX INFO: renamed from: b */
        private AudioCapabilities f41371b = AudioCapabilities.f41186c;

        /* JADX INFO: renamed from: g */
        private AudioTrackBufferSizeProvider f41376g = AudioTrackBufferSizeProvider.f41369a;

        public Builder(Context context) {
            this.f41370a = context;
        }

        /* JADX INFO: renamed from: i */
        public DefaultAudioSink m34729i() {
            Assertions.m32646g(!this.f41375f);
            this.f41375f = true;
            if (this.f41372c == null) {
                this.f41372c = new DefaultAudioProcessorChain(new AudioProcessor[0]);
            }
            if (this.f41377h == null) {
                this.f41377h = new DefaultAudioOffloadSupportProvider(this.f41370a);
            }
            return new DefaultAudioSink(this);
        }

        /* JADX INFO: renamed from: j */
        public Builder m34730j(boolean z2) {
            this.f41374e = z2;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m34731k(boolean z2) {
            this.f41373d = z2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Configuration {

        /* JADX INFO: renamed from: a */
        public final Format f41379a;

        /* JADX INFO: renamed from: b */
        public final int f41380b;

        /* JADX INFO: renamed from: c */
        public final int f41381c;

        /* JADX INFO: renamed from: d */
        public final int f41382d;

        /* JADX INFO: renamed from: e */
        public final int f41383e;

        /* JADX INFO: renamed from: f */
        public final int f41384f;

        /* JADX INFO: renamed from: g */
        public final int f41385g;

        /* JADX INFO: renamed from: h */
        public final int f41386h;

        /* JADX INFO: renamed from: i */
        public final AudioProcessingPipeline f41387i;

        /* JADX INFO: renamed from: j */
        public final boolean f41388j;

        /* JADX INFO: renamed from: k */
        public final boolean f41389k;

        /* JADX INFO: renamed from: l */
        public final boolean f41390l;

        public Configuration(Format format, int i3, int i4, int i5, int i6, int i7, int i8, int i9, AudioProcessingPipeline audioProcessingPipeline, boolean z2, boolean z3, boolean z4) {
            this.f41379a = format;
            this.f41380b = i3;
            this.f41381c = i4;
            this.f41382d = i5;
            this.f41383e = i6;
            this.f41384f = i7;
            this.f41385g = i8;
            this.f41386h = i9;
            this.f41387i = audioProcessingPipeline;
            this.f41388j = z2;
            this.f41389k = z3;
            this.f41390l = z4;
        }

        /* JADX INFO: renamed from: e */
        private AudioTrack m34732e(AudioAttributes audioAttributes, int i3) {
            int i4 = Util.f39943a;
            if (i4 >= 29) {
                return m34734g(audioAttributes, i3);
            }
            return i4 >= 21 ? m34733f(audioAttributes, i3) : m34735h(audioAttributes, i3);
        }

        /* JADX INFO: renamed from: f */
        private AudioTrack m34733f(AudioAttributes audioAttributes, int i3) {
            return new AudioTrack(m34736j(audioAttributes, this.f41390l), Util.m32937H(this.f41383e, this.f41384f, this.f41385g), this.f41386h, 1, i3);
        }

        /* JADX INFO: renamed from: g */
        private AudioTrack m34734g(AudioAttributes audioAttributes, int i3) {
            return AbstractC2740n0.m34850a().setAudioAttributes(m34736j(audioAttributes, this.f41390l)).setAudioFormat(Util.m32937H(this.f41383e, this.f41384f, this.f41385g)).setTransferMode(1).setBufferSizeInBytes(this.f41386h).setSessionId(i3).setOffloadedPlayback(this.f41381c == 1).build();
        }

        /* JADX INFO: renamed from: h */
        private AudioTrack m34735h(AudioAttributes audioAttributes, int i3) {
            int iM32997h0 = Util.m32997h0(audioAttributes.f38822d);
            return i3 == 0 ? new AudioTrack(iM32997h0, this.f41383e, this.f41384f, this.f41385g, this.f41386h, 1) : new AudioTrack(iM32997h0, this.f41383e, this.f41384f, this.f41385g, this.f41386h, 1, i3);
        }

        /* JADX INFO: renamed from: j */
        private static android.media.AudioAttributes m34736j(AudioAttributes audioAttributes, boolean z2) {
            return z2 ? m34737k() : audioAttributes.m31764b().f38826a;
        }

        /* JADX INFO: renamed from: k */
        private static android.media.AudioAttributes m34737k() {
            return new android.media.AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* JADX INFO: renamed from: a */
        public AudioTrack m34738a(AudioAttributes audioAttributes, int i3) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackM34732e = m34732e(audioAttributes, i3);
                int state = audioTrackM34732e.getState();
                if (state == 1) {
                    return audioTrackM34732e;
                }
                try {
                    audioTrackM34732e.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f41383e, this.f41384f, this.f41386h, this.f41379a, m34744m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e3) {
                throw new AudioSink.InitializationException(0, this.f41383e, this.f41384f, this.f41386h, this.f41379a, m34744m(), e3);
            }
        }

        /* JADX INFO: renamed from: b */
        public AudioSink.AudioTrackConfig m34739b() {
            return new AudioSink.AudioTrackConfig(this.f41385g, this.f41383e, this.f41384f, this.f41390l, this.f41381c == 1, this.f41386h);
        }

        /* JADX INFO: renamed from: c */
        public boolean m34740c(Configuration configuration) {
            return configuration.f41381c == this.f41381c && configuration.f41385g == this.f41385g && configuration.f41383e == this.f41383e && configuration.f41384f == this.f41384f && configuration.f41382d == this.f41382d && configuration.f41388j == this.f41388j && configuration.f41389k == this.f41389k;
        }

        /* JADX INFO: renamed from: d */
        public Configuration m34741d(int i3) {
            return new Configuration(this.f41379a, this.f41380b, this.f41381c, this.f41382d, this.f41383e, this.f41384f, this.f41385g, i3, this.f41387i, this.f41388j, this.f41389k, this.f41390l);
        }

        /* JADX INFO: renamed from: i */
        public long m34742i(long j3) {
            return Util.m32958R0(j3, this.f41383e);
        }

        /* JADX INFO: renamed from: l */
        public long m34743l(long j3) {
            return Util.m32958R0(j3, this.f41379a.f38926B);
        }

        /* JADX INFO: renamed from: m */
        public boolean m34744m() {
            return this.f41381c == 1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class DefaultAudioProcessorChain implements AudioProcessorChain {

        /* JADX INFO: renamed from: a */
        private final AudioProcessor[] f41391a;

        /* JADX INFO: renamed from: b */
        private final SilenceSkippingAudioProcessor f41392b;

        /* JADX INFO: renamed from: c */
        private final androidx.media3.common.audio.SonicAudioProcessor f41393c;

        public DefaultAudioProcessorChain(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new SilenceSkippingAudioProcessor(), new androidx.media3.common.audio.SonicAudioProcessor());
        }

        public DefaultAudioProcessorChain(AudioProcessor[] audioProcessorArr, SilenceSkippingAudioProcessor silenceSkippingAudioProcessor, androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f41391a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f41392b = silenceSkippingAudioProcessor;
            this.f41393c = sonicAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length] = silenceSkippingAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: a */
        public boolean mo32524a(boolean z2) {
            this.f41392b.m34809q(z2);
            return z2;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: b */
        public PlaybackParameters mo32525b(PlaybackParameters playbackParameters) {
            this.f41393c.m32566d(playbackParameters.f39299b);
            this.f41393c.m32565c(playbackParameters.f39300c);
            return playbackParameters;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public AudioProcessor[] getAudioProcessors() {
            return this.f41391a;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public long getMediaDuration(long j3) {
            return this.f41393c.m32564b(j3);
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public long getSkippedOutputFrameCount() {
            return this.f41392b.m34808k();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class MediaPositionParameters {

        /* JADX INFO: renamed from: a */
        public final PlaybackParameters f41394a;

        /* JADX INFO: renamed from: b */
        public final long f41395b;

        /* JADX INFO: renamed from: c */
        public final long f41396c;

        private MediaPositionParameters(PlaybackParameters playbackParameters, long j3, long j4) {
            this.f41394a = playbackParameters;
            this.f41395b = j3;
            this.f41396c = j4;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputMode {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class PendingExceptionHolder<T extends Exception> {

        /* JADX INFO: renamed from: a */
        private final long f41397a;

        /* JADX INFO: renamed from: b */
        private Exception f41398b;

        /* JADX INFO: renamed from: c */
        private long f41399c;

        public PendingExceptionHolder(long j3) {
            this.f41397a = j3;
        }

        /* JADX INFO: renamed from: a */
        public void m34745a() {
            this.f41398b = null;
        }

        /* JADX INFO: renamed from: b */
        public void m34746b(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f41398b == null) {
                this.f41398b = exc;
                this.f41399c = this.f41397a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f41399c) {
                Exception exc2 = this.f41398b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f41398b;
                m34745a();
                throw exc3;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
        private PositionTrackerListener() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: b */
        public void mo34648b(long j3) {
            if (DefaultAudioSink.this.f41361t != null) {
                DefaultAudioSink.this.f41361t.mo34608b(j3);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public void onInvalidLatency(long j3) {
            Log.m32767i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public void onPositionFramesMismatch(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + DefaultAudioSink.this.m34682I() + ", " + DefaultAudioSink.this.m34683J();
            if (DefaultAudioSink.f41304i0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m32767i("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public void onSystemTimeUsMismatch(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + DefaultAudioSink.this.m34682I() + ", " + DefaultAudioSink.this.m34683J();
            if (DefaultAudioSink.f41304i0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m32767i("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public void onUnderrun(int i3, long j3) {
            if (DefaultAudioSink.this.f41361t != null) {
                DefaultAudioSink.this.f41361t.onUnderrun(i3, j3, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f41343e0);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private final class StreamEventCallbackV29 {

        /* JADX INFO: renamed from: a */
        private final Handler f41401a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b */
        private final AudioTrack.StreamEventCallback f41402b;

        public StreamEventCallbackV29() {
            this.f41402b = new AudioTrack.StreamEventCallback() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink.StreamEventCallbackV29.1
                @Override // android.media.AudioTrack.StreamEventCallback
                public void onDataRequest(AudioTrack audioTrack, int i3) {
                    if (audioTrack.equals(DefaultAudioSink.this.f41365x) && DefaultAudioSink.this.f41361t != null && DefaultAudioSink.this.f41331X) {
                        DefaultAudioSink.this.f41361t.mo34611e();
                    }
                }

                @Override // android.media.AudioTrack.StreamEventCallback
                public void onTearDown(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.f41365x) && DefaultAudioSink.this.f41361t != null && DefaultAudioSink.this.f41331X) {
                        DefaultAudioSink.this.f41361t.mo34611e();
                    }
                }
            };
        }

        /* JADX INFO: renamed from: a */
        public void m34747a(AudioTrack audioTrack) {
            Handler handler = this.f41401a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC2760x0(handler), this.f41402b);
        }

        /* JADX INFO: renamed from: b */
        public void m34748b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f41402b);
            this.f41401a.removeCallbacksAndMessages(null);
        }
    }

    private DefaultAudioSink(Builder builder) {
        Context context = builder.f41370a;
        this.f41334a = context;
        this.f41366y = context != null ? AudioCapabilities.m34525c(context) : builder.f41371b;
        this.f41336b = builder.f41372c;
        int i3 = Util.f39943a;
        this.f41338c = i3 >= 21 && builder.f41373d;
        this.f41352k = i3 >= 23 && builder.f41374e;
        this.f41353l = 0;
        this.f41357p = builder.f41376g;
        this.f41358q = (AudioOffloadSupportProvider) Assertions.m32644e(builder.f41377h);
        ConditionVariable conditionVariable = new ConditionVariable(Clock.f39840a);
        this.f41348h = conditionVariable;
        conditionVariable.m32685f();
        this.f41350i = new AudioTrackPositionTracker(new PositionTrackerListener());
        ChannelMappingAudioProcessor channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.f41340d = channelMappingAudioProcessor;
        TrimmingAudioProcessor trimmingAudioProcessor = new TrimmingAudioProcessor();
        this.f41342e = trimmingAudioProcessor;
        this.f41344f = ImmutableList.m80196C(new ToInt16PcmAudioProcessor(), channelMappingAudioProcessor, trimmingAudioProcessor);
        this.f41346g = ImmutableList.m80194A(new ToFloatPcmAudioProcessor());
        this.f41323P = 1.0f;
        this.f41308A = AudioAttributes.f38813i;
        this.f41333Z = 0;
        this.f41335a0 = new AuxEffectInfo(0, 0.0f);
        PlaybackParameters playbackParameters = PlaybackParameters.f39295f;
        this.f41310C = new MediaPositionParameters(playbackParameters, 0L, 0L);
        this.f41311D = playbackParameters;
        this.f41312E = false;
        this.f41351j = new ArrayDeque();
        this.f41355n = new PendingExceptionHolder(100L);
        this.f41356o = new PendingExceptionHolder(100L);
        this.f41359r = builder.f41378i;
    }

    /* JADX INFO: renamed from: A */
    private long m34674A(long j3) {
        while (!this.f41351j.isEmpty() && j3 >= ((MediaPositionParameters) this.f41351j.getFirst()).f41396c) {
            this.f41310C = (MediaPositionParameters) this.f41351j.remove();
        }
        MediaPositionParameters mediaPositionParameters = this.f41310C;
        long j4 = j3 - mediaPositionParameters.f41396c;
        if (mediaPositionParameters.f41394a.equals(PlaybackParameters.f39295f)) {
            return this.f41310C.f41395b + j4;
        }
        if (this.f41351j.isEmpty()) {
            return this.f41310C.f41395b + this.f41336b.getMediaDuration(j4);
        }
        MediaPositionParameters mediaPositionParameters2 = (MediaPositionParameters) this.f41351j.getFirst();
        return mediaPositionParameters2.f41395b - Util.m32979b0(mediaPositionParameters2.f41396c - j3, this.f41310C.f41394a.f39299b);
    }

    /* JADX INFO: renamed from: B */
    private long m34675B(long j3) {
        return j3 + this.f41363v.m34742i(this.f41336b.getSkippedOutputFrameCount());
    }

    /* JADX INFO: renamed from: C */
    private AudioTrack m34676C(Configuration configuration) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackM34738a = configuration.m34738a(this.f41308A, this.f41333Z);
            ExoPlayer.AudioOffloadListener audioOffloadListener = this.f41359r;
            if (audioOffloadListener != null) {
                audioOffloadListener.mo33514x(m34687N(audioTrackM34738a));
            }
            return audioTrackM34738a;
        } catch (AudioSink.InitializationException e3) {
            AudioSink.Listener listener = this.f41361t;
            if (listener != null) {
                listener.mo34607a(e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: D */
    private AudioTrack m34677D() throws AudioSink.InitializationException {
        try {
            return m34676C((Configuration) Assertions.m32644e(this.f41363v));
        } catch (AudioSink.InitializationException e3) {
            Configuration configuration = this.f41363v;
            if (configuration.f41386h > 1000000) {
                Configuration configurationM34741d = configuration.m34741d(1000000);
                try {
                    AudioTrack audioTrackM34676C = m34676C(configurationM34741d);
                    this.f41363v = configurationM34741d;
                    return audioTrackM34676C;
                } catch (AudioSink.InitializationException e4) {
                    e3.addSuppressed(e4);
                    m34690Q();
                    throw e3;
                }
            }
            m34690Q();
            throw e3;
        }
    }

    /* JADX INFO: renamed from: E */
    private boolean m34678E() throws Exception {
        if (!this.f41364w.m32519f()) {
            ByteBuffer byteBuffer = this.f41326S;
            if (byteBuffer == null) {
                return true;
            }
            m34705g0(byteBuffer, Long.MIN_VALUE);
            return this.f41326S == null;
        }
        this.f41364w.m32520h();
        m34692T(Long.MIN_VALUE);
        if (!this.f41364w.m32518e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.f41326S;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    /* JADX INFO: renamed from: F */
    private AudioCapabilities m34679F() {
        if (this.f41367z == null && this.f41334a != null) {
            this.f41349h0 = Looper.myLooper();
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.f41334a, new AudioCapabilitiesReceiver.Listener() { // from class: androidx.media3.exoplayer.audio.i0
                @Override // androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver.Listener
                /* JADX INFO: renamed from: a */
                public final void mo34546a(AudioCapabilities audioCapabilities) {
                    this.f41499a.m34717R(audioCapabilities);
                }
            });
            this.f41367z = audioCapabilitiesReceiver;
            this.f41366y = audioCapabilitiesReceiver.m34540d();
        }
        return this.f41366y;
    }

    /* JADX INFO: renamed from: G */
    private static int m34680G(int i3, int i4, int i5) {
        int minBufferSize = AudioTrack.getMinBufferSize(i3, i4, i5);
        Assertions.m32646g(minBufferSize != -2);
        return minBufferSize;
    }

    /* JADX INFO: renamed from: H */
    private static int m34681H(int i3, ByteBuffer byteBuffer) {
        switch (i3) {
            case 5:
            case 6:
            case 18:
                return Ac3Util.m37169e(byteBuffer);
            case 7:
            case 8:
                return DtsUtil.m37252e(byteBuffer);
            case 9:
                int iM37309m = MpegAudioUtil.m37309m(Util.m32943K(byteBuffer, byteBuffer.position()));
                if (iM37309m != -1) {
                    return iM37309m;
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
                int iM37166b = Ac3Util.m37166b(byteBuffer);
                if (iM37166b == -1) {
                    return 0;
                }
                return Ac3Util.m37173i(byteBuffer, iM37166b) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return Ac4Util.m37177c(byteBuffer);
            case 20:
                return OpusUtil.m37318h(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public long m34682I() {
        Configuration configuration = this.f41363v;
        return configuration.f41381c == 0 ? this.f41315H / ((long) configuration.f41380b) : this.f41316I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public long m34683J() {
        Configuration configuration = this.f41363v;
        return configuration.f41381c == 0 ? Util.m33008l(this.f41317J, configuration.f41382d) : this.f41318K;
    }

    /* JADX INFO: renamed from: K */
    private boolean m34684K() throws AudioSink.InitializationException {
        PlayerId playerId;
        if (!this.f41348h.m32684e()) {
            return false;
        }
        AudioTrack audioTrackM34677D = m34677D();
        this.f41365x = audioTrackM34677D;
        if (m34687N(audioTrackM34677D)) {
            m34693U(this.f41365x);
            Configuration configuration = this.f41363v;
            if (configuration.f41389k) {
                AudioTrack audioTrack = this.f41365x;
                Format format = configuration.f41379a;
                audioTrack.setOffloadDelayPadding(format.f38928D, format.f38929E);
            }
        }
        int i3 = Util.f39943a;
        if (i3 >= 31 && (playerId = this.f41360s) != null) {
            Api31.m34719a(this.f41365x, playerId);
        }
        this.f41333Z = this.f41365x.getAudioSessionId();
        AudioTrackPositionTracker audioTrackPositionTracker = this.f41350i;
        AudioTrack audioTrack2 = this.f41365x;
        Configuration configuration2 = this.f41363v;
        audioTrackPositionTracker.m34644s(audioTrack2, configuration2.f41381c == 2, configuration2.f41385g, configuration2.f41382d, configuration2.f41386h);
        m34698Z();
        int i4 = this.f41335a0.f38832a;
        if (i4 != 0) {
            this.f41365x.attachAuxEffect(i4);
            this.f41365x.setAuxEffectSendLevel(this.f41335a0.f38833b);
        }
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = this.f41337b0;
        if (audioDeviceInfoApi23 != null && i3 >= 23) {
            Api23.m34718a(this.f41365x, audioDeviceInfoApi23);
        }
        this.f41321N = true;
        AudioSink.Listener listener = this.f41361t;
        if (listener != null) {
            listener.mo34612j(this.f41363v.m34739b());
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m34685L(int i3) {
        return (Util.f39943a >= 24 && i3 == -6) || i3 == -32;
    }

    /* JADX INFO: renamed from: M */
    private boolean m34686M() {
        return this.f41365x != null;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m34687N(AudioTrack audioTrack) {
        return Util.f39943a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m34689P(AudioTrack audioTrack, final AudioSink.Listener listener, Handler handler, final AudioSink.AudioTrackConfig audioTrackConfig, ConditionVariable conditionVariable) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.mo34613k(audioTrackConfig);
                    }
                });
            }
            conditionVariable.m32685f();
            synchronized (f41305j0) {
                try {
                    int i3 = f41307l0 - 1;
                    f41307l0 = i3;
                    if (i3 == 0) {
                        f41306k0.shutdown();
                        f41306k0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.mo34613k(audioTrackConfig);
                    }
                });
            }
            conditionVariable.m32685f();
            synchronized (f41305j0) {
                try {
                    int i4 = f41307l0 - 1;
                    f41307l0 = i4;
                    if (i4 == 0) {
                        f41306k0.shutdown();
                        f41306k0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m34690Q() {
        if (this.f41363v.m34744m()) {
            this.f41345f0 = true;
        }
    }

    /* JADX INFO: renamed from: S */
    private void m34691S() {
        if (this.f41330W) {
            return;
        }
        this.f41330W = true;
        this.f41350i.m34637g(m34683J());
        this.f41365x.stop();
        this.f41314G = 0;
    }

    /* JADX INFO: renamed from: T */
    private void m34692T(long j3) throws Exception {
        ByteBuffer byteBufferM32517d;
        if (!this.f41364w.m32519f()) {
            ByteBuffer byteBuffer = this.f41324Q;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f39662a;
            }
            m34705g0(byteBuffer, j3);
            return;
        }
        while (!this.f41364w.m32518e()) {
            do {
                byteBufferM32517d = this.f41364w.m32517d();
                if (byteBufferM32517d.hasRemaining()) {
                    m34705g0(byteBufferM32517d, j3);
                } else {
                    ByteBuffer byteBuffer2 = this.f41324Q;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f41364w.m32521i(this.f41324Q);
                    }
                }
            } while (!byteBufferM32517d.hasRemaining());
            return;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m34693U(AudioTrack audioTrack) {
        if (this.f41354m == null) {
            this.f41354m = new StreamEventCallbackV29();
        }
        this.f41354m.m34747a(audioTrack);
    }

    /* JADX INFO: renamed from: V */
    private static void m34694V(final AudioTrack audioTrack, final ConditionVariable conditionVariable, final AudioSink.Listener listener, final AudioSink.AudioTrackConfig audioTrackConfig) {
        conditionVariable.m32683d();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f41305j0) {
            try {
                if (f41306k0 == null) {
                    f41306k0 = Util.m32938H0("ExoPlayer:AudioTrackReleaseThread");
                }
                f41307l0++;
                f41306k0.execute(new Runnable() { // from class: androidx.media3.exoplayer.audio.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.m34689P(audioTrack, listener, handler, audioTrackConfig, conditionVariable);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    private void m34695W() {
        this.f41315H = 0L;
        this.f41316I = 0L;
        this.f41317J = 0L;
        this.f41318K = 0L;
        this.f41347g0 = false;
        this.f41319L = 0;
        this.f41310C = new MediaPositionParameters(this.f41311D, 0L, 0L);
        this.f41322O = 0L;
        this.f41309B = null;
        this.f41351j.clear();
        this.f41324Q = null;
        this.f41325R = 0;
        this.f41326S = null;
        this.f41330W = false;
        this.f41329V = false;
        this.f41313F = null;
        this.f41314G = 0;
        this.f41342e.m34820i();
        m34701c0();
    }

    /* JADX INFO: renamed from: X */
    private void m34696X(PlaybackParameters playbackParameters) {
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        if (m34686M()) {
            this.f41309B = mediaPositionParameters;
        } else {
            this.f41310C = mediaPositionParameters;
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m34697Y() {
        if (m34686M()) {
            try {
                this.f41365x.setPlaybackParams(AbstractC2759x.m34871a().allowDefaults().setSpeed(this.f41311D.f39299b).setPitch(this.f41311D.f39300c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e3) {
                Log.m32768j("DefaultAudioSink", "Failed to set playback params", e3);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.f41365x.getPlaybackParams().getSpeed(), this.f41365x.getPlaybackParams().getPitch());
            this.f41311D = playbackParameters;
            this.f41350i.m34645t(playbackParameters.f39299b);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m34698Z() {
        if (m34686M()) {
            if (Util.f39943a >= 21) {
                m34699a0(this.f41365x, this.f41323P);
            } else {
                m34700b0(this.f41365x, this.f41323P);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private static void m34699a0(AudioTrack audioTrack, float f3) {
        audioTrack.setVolume(f3);
    }

    /* JADX INFO: renamed from: b0 */
    private static void m34700b0(AudioTrack audioTrack, float f3) {
        audioTrack.setStereoVolume(f3, f3);
    }

    /* JADX INFO: renamed from: c0 */
    private void m34701c0() {
        AudioProcessingPipeline audioProcessingPipeline = this.f41363v.f41387i;
        this.f41364w = audioProcessingPipeline;
        audioProcessingPipeline.m32516b();
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m34702d0() {
        if (!this.f41339c0) {
            Configuration configuration = this.f41363v;
            if (configuration.f41381c == 0 && !m34703e0(configuration.f41379a.f38927C)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m34703e0(int i3) {
        return this.f41338c && Util.m33033v0(i3);
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m34704f0() {
        Configuration configuration = this.f41363v;
        return configuration != null && configuration.f41388j && Util.f39943a >= 23;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX INFO: renamed from: g0 */
    private void m34705g0(ByteBuffer byteBuffer, long j3) throws Exception {
        int iM34706h0;
        AudioSink.Listener listener;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f41326S;
            boolean z2 = true;
            if (byteBuffer2 != null) {
                Assertions.m32640a(byteBuffer2 == byteBuffer);
            } else {
                this.f41326S = byteBuffer;
                if (Util.f39943a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f41327T;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f41327T = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f41327T, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f41328U = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Util.f39943a < 21) {
                int iM34635c = this.f41350i.m34635c(this.f41317J);
                if (iM34635c > 0) {
                    iM34706h0 = this.f41365x.write(this.f41327T, this.f41328U, Math.min(iRemaining2, iM34635c));
                    if (iM34706h0 > 0) {
                        this.f41328U += iM34706h0;
                        byteBuffer.position(byteBuffer.position() + iM34706h0);
                    }
                } else {
                    iM34706h0 = 0;
                }
            } else if (this.f41339c0) {
                Assertions.m32646g(j3 != C16907C.TIME_UNSET);
                if (j3 == Long.MIN_VALUE) {
                    j3 = this.f41341d0;
                } else {
                    this.f41341d0 = j3;
                }
                iM34706h0 = m34707i0(this.f41365x, byteBuffer, iRemaining2, j3);
            } else {
                iM34706h0 = m34706h0(this.f41365x, byteBuffer, iRemaining2);
            }
            this.f41343e0 = SystemClock.elapsedRealtime();
            if (iM34706h0 < 0) {
                if (!m34685L(iM34706h0)) {
                    z2 = false;
                } else if (m34683J() <= 0) {
                    if (m34687N(this.f41365x)) {
                        m34690Q();
                    } else {
                        z2 = false;
                    }
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iM34706h0, this.f41363v.f41379a, z2);
                AudioSink.Listener listener2 = this.f41361t;
                if (listener2 != null) {
                    listener2.mo34607a(writeException);
                }
                if (writeException.f41227c) {
                    this.f41366y = AudioCapabilities.f41186c;
                    throw writeException;
                }
                this.f41356o.m34746b(writeException);
                return;
            }
            this.f41356o.m34745a();
            if (m34687N(this.f41365x)) {
                if (this.f41318K > 0) {
                    this.f41347g0 = false;
                }
                if (this.f41331X && (listener = this.f41361t) != null && iM34706h0 < iRemaining2 && !this.f41347g0) {
                    listener.mo34610d();
                }
            }
            int i3 = this.f41363v.f41381c;
            if (i3 == 0) {
                this.f41317J += (long) iM34706h0;
            }
            if (iM34706h0 == iRemaining2) {
                if (i3 != 0) {
                    Assertions.m32646g(byteBuffer == this.f41324Q);
                    this.f41318K += ((long) this.f41319L) * ((long) this.f41325R);
                }
                this.f41326S = null;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private static int m34706h0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3) {
        return audioTrack.write(byteBuffer, i3, 1);
    }

    /* JADX INFO: renamed from: i0 */
    private int m34707i0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3, long j3) {
        if (Util.f39943a >= 26) {
            return audioTrack.write(byteBuffer, i3, 1, j3 * 1000);
        }
        if (this.f41313F == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f41313F = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f41313F.putInt(1431633921);
        }
        if (this.f41314G == 0) {
            this.f41313F.putInt(4, i3);
            this.f41313F.putLong(8, j3 * 1000);
            this.f41313F.position(0);
            this.f41314G = i3;
        }
        int iRemaining = this.f41313F.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f41313F, iRemaining, 1);
            if (iWrite < 0) {
                this.f41314G = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM34706h0 = m34706h0(audioTrack, byteBuffer, i3);
        if (iM34706h0 < 0) {
            this.f41314G = 0;
            return iM34706h0;
        }
        this.f41314G -= iM34706h0;
        return iM34706h0;
    }

    /* JADX INFO: renamed from: z */
    private void m34716z(long j3) {
        PlaybackParameters playbackParametersMo32525b;
        if (m34704f0()) {
            playbackParametersMo32525b = PlaybackParameters.f39295f;
        } else {
            playbackParametersMo32525b = m34702d0() ? this.f41336b.mo32525b(this.f41311D) : PlaybackParameters.f39295f;
            this.f41311D = playbackParametersMo32525b;
        }
        PlaybackParameters playbackParameters = playbackParametersMo32525b;
        this.f41312E = m34702d0() ? this.f41336b.mo32524a(this.f41312E) : false;
        this.f41351j.add(new MediaPositionParameters(playbackParameters, Math.max(0L, j3), this.f41363v.m34742i(m34683J())));
        m34701c0();
        AudioSink.Listener listener = this.f41361t;
        if (listener != null) {
            listener.onSkipSilenceEnabledChanged(this.f41312E);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m34717R(AudioCapabilities audioCapabilities) {
        Assertions.m32646g(this.f41349h0 == Looper.myLooper());
        if (audioCapabilities.equals(m34679F())) {
            return;
        }
        this.f41366y = audioCapabilities;
        AudioSink.Listener listener = this.f41361t;
        if (listener != null) {
            listener.mo34609c();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: a */
    public boolean mo34590a(Format format) {
        return mo34601l(format) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: b */
    public void mo34591b(PlaybackParameters playbackParameters) {
        this.f41311D = new PlaybackParameters(Util.m33017o(playbackParameters.f39299b, 0.1f, 8.0f), Util.m33017o(playbackParameters.f39300c, 0.1f, 8.0f));
        if (m34704f0()) {
            m34697Y();
        } else {
            m34696X(playbackParameters);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: c */
    public void mo34592c() {
        Assertions.m32646g(Util.f39943a >= 21);
        Assertions.m32646g(this.f41332Y);
        if (this.f41339c0) {
            return;
        }
        this.f41339c0 = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: d */
    public void mo34593d(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = audioDeviceInfo == null ? null : new AudioDeviceInfoApi23(audioDeviceInfo);
        this.f41337b0 = audioDeviceInfoApi23;
        AudioTrack audioTrack = this.f41365x;
        if (audioTrack != null) {
            Api23.m34718a(audioTrack, audioDeviceInfoApi23);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void disableTunneling() {
        if (this.f41339c0) {
            this.f41339c0 = false;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: e */
    public boolean mo34594e(ByteBuffer byteBuffer, long j3, int i3) throws Exception {
        ByteBuffer byteBuffer2 = this.f41324Q;
        Assertions.m32640a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f41362u != null) {
            if (!m34678E()) {
                return false;
            }
            if (this.f41362u.m34740c(this.f41363v)) {
                this.f41363v = this.f41362u;
                this.f41362u = null;
                AudioTrack audioTrack = this.f41365x;
                if (audioTrack != null && m34687N(audioTrack) && this.f41363v.f41389k) {
                    if (this.f41365x.getPlayState() == 3) {
                        this.f41365x.setOffloadEndOfStream();
                        this.f41350i.m34634a();
                    }
                    AudioTrack audioTrack2 = this.f41365x;
                    Format format = this.f41363v.f41379a;
                    audioTrack2.setOffloadDelayPadding(format.f38928D, format.f38929E);
                    this.f41347g0 = true;
                }
            } else {
                m34691S();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            m34716z(j3);
        }
        if (!m34686M()) {
            try {
                if (!m34684K()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e3) {
                if (e3.f41222c) {
                    throw e3;
                }
                this.f41355n.m34746b(e3);
                return false;
            }
        }
        this.f41355n.m34745a();
        if (this.f41321N) {
            this.f41322O = Math.max(0L, j3);
            this.f41320M = false;
            this.f41321N = false;
            if (m34704f0()) {
                m34697Y();
            }
            m34716z(j3);
            if (this.f41331X) {
                play();
            }
        }
        if (!this.f41350i.m34641k(m34683J())) {
            return false;
        }
        if (this.f41324Q == null) {
            Assertions.m32640a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            Configuration configuration = this.f41363v;
            if (configuration.f41381c != 0 && this.f41319L == 0) {
                int iM34681H = m34681H(configuration.f41385g, byteBuffer);
                this.f41319L = iM34681H;
                if (iM34681H == 0) {
                    return true;
                }
            }
            if (this.f41309B != null) {
                if (!m34678E()) {
                    return false;
                }
                m34716z(j3);
                this.f41309B = null;
            }
            long jM34743l = this.f41322O + this.f41363v.m34743l(m34682I() - this.f41342e.m34819h());
            if (!this.f41320M && Math.abs(jM34743l - j3) > 200000) {
                AudioSink.Listener listener = this.f41361t;
                if (listener != null) {
                    listener.mo34607a(new AudioSink.UnexpectedDiscontinuityException(j3, jM34743l));
                }
                this.f41320M = true;
            }
            if (this.f41320M) {
                if (!m34678E()) {
                    return false;
                }
                long j4 = j3 - jM34743l;
                this.f41322O += j4;
                this.f41320M = false;
                m34716z(j3);
                AudioSink.Listener listener2 = this.f41361t;
                if (listener2 != null && j4 != 0) {
                    listener2.onPositionDiscontinuity();
                }
            }
            if (this.f41363v.f41381c == 0) {
                this.f41315H += (long) byteBuffer.remaining();
            } else {
                this.f41316I += ((long) this.f41319L) * ((long) i3);
            }
            this.f41324Q = byteBuffer;
            this.f41325R = i3;
        }
        m34692T(j3);
        if (!this.f41324Q.hasRemaining()) {
            this.f41324Q = null;
            this.f41325R = 0;
            return true;
        }
        if (!this.f41350i.m34640j(m34683J())) {
            return false;
        }
        Log.m32767i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo34595f(long j3) {
        AbstractC2743p.m34853b(this, j3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        if (m34686M()) {
            m34695W();
            if (this.f41350i.m34639i()) {
                this.f41365x.pause();
            }
            if (m34687N(this.f41365x)) {
                ((StreamEventCallbackV29) Assertions.m32644e(this.f41354m)).m34748b(this.f41365x);
            }
            if (Util.f39943a < 21 && !this.f41332Y) {
                this.f41333Z = 0;
            }
            AudioSink.AudioTrackConfig audioTrackConfigM34739b = this.f41363v.m34739b();
            Configuration configuration = this.f41362u;
            if (configuration != null) {
                this.f41363v = configuration;
                this.f41362u = null;
            }
            this.f41350i.m34643q();
            m34694V(this.f41365x, this.f41348h, this.f41361t, audioTrackConfigM34739b);
            this.f41365x = null;
        }
        this.f41356o.m34745a();
        this.f41355n.m34745a();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: g */
    public void mo34596g(boolean z2) {
        this.f41312E = z2;
        m34696X(m34704f0() ? PlaybackParameters.f39295f : this.f41311D);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long getCurrentPositionUs(boolean z2) {
        if (!m34686M() || this.f41321N) {
            return Long.MIN_VALUE;
        }
        return m34675B(m34674A(Math.min(this.f41350i.m34636d(z2), this.f41363v.m34742i(m34683J()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return this.f41311D;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: h */
    public void mo34597h(AudioAttributes audioAttributes) {
        if (this.f41308A.equals(audioAttributes)) {
            return;
        }
        this.f41308A = audioAttributes;
        if (this.f41339c0) {
            return;
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void handleDiscontinuity() {
        this.f41320M = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean hasPendingData() {
        return m34686M() && this.f41350i.m34638h(m34683J());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: i */
    public void mo34598i(AudioSink.Listener listener) {
        this.f41361t = listener;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean isEnded() {
        return !m34686M() || (this.f41329V && !hasPendingData());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: j */
    public void mo34599j(int i3) {
        Assertions.m32646g(Util.f39943a >= 29);
        this.f41353l = i3;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: k */
    public void mo34600k(Format format, int i3, int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessingPipeline audioProcessingPipeline;
        int i4;
        int iIntValue;
        int i5;
        boolean z2;
        int iM32991f0;
        int iM32991f1;
        int i6;
        boolean z3;
        int[] iArr2;
        if (MimeTypes.AUDIO_RAW.equals(format.f38947n)) {
            Assertions.m32640a(Util.m33035w0(format.f38927C));
            iM32991f0 = Util.m32991f0(format.f38927C, format.f38925A);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (m34703e0(format.f38927C)) {
                builder.m80216k(this.f41346g);
            } else {
                builder.m80216k(this.f41344f);
                builder.m80215j(this.f41336b.getAudioProcessors());
            }
            AudioProcessingPipeline audioProcessingPipeline2 = new AudioProcessingPipeline(builder.m80218m());
            if (audioProcessingPipeline2.equals(this.f41364w)) {
                audioProcessingPipeline2 = this.f41364w;
            }
            this.f41342e.m34821j(format.f38928D, format.f38929E);
            if (Util.f39943a < 21 && format.f38925A == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i7 = 0; i7 < 6; i7++) {
                    iArr2[i7] = i7;
                }
            } else {
                iArr2 = iArr;
            }
            this.f41340d.m34649h(iArr2);
            try {
                AudioProcessor.AudioFormat audioFormatM32515a = audioProcessingPipeline2.m32515a(new AudioProcessor.AudioFormat(format));
                int i8 = audioFormatM32515a.f39666c;
                int i9 = audioFormatM32515a.f39664a;
                int iM32939I = Util.m32939I(audioFormatM32515a.f39665b);
                iM32991f1 = Util.m32991f0(i8, audioFormatM32515a.f39665b);
                audioProcessingPipeline = audioProcessingPipeline2;
                i4 = i9;
                iIntValue = iM32939I;
                z2 = this.f41352k;
                i6 = 0;
                z3 = false;
                i5 = i8;
            } catch (AudioProcessor.UnhandledAudioFormatException e3) {
                throw new AudioSink.ConfigurationException(e3, format);
            }
        } else {
            AudioProcessingPipeline audioProcessingPipeline3 = new AudioProcessingPipeline(ImmutableList.m80208z());
            int i10 = format.f38926B;
            AudioOffloadSupport audioOffloadSupportMo34604o = this.f41353l != 0 ? mo34604o(format) : AudioOffloadSupport.f41205d;
            if (this.f41353l == 0 || !audioOffloadSupportMo34604o.f41206a) {
                Pair pairM34530f = m34679F().m34530f(format);
                if (pairM34530f == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int iIntValue2 = ((Integer) pairM34530f.first).intValue();
                audioProcessingPipeline = audioProcessingPipeline3;
                i4 = i10;
                iIntValue = ((Integer) pairM34530f.second).intValue();
                i5 = iIntValue2;
                z2 = this.f41352k;
                iM32991f0 = -1;
                iM32991f1 = -1;
                i6 = 2;
                z3 = false;
            } else {
                int iM32118f = androidx.media3.common.MimeTypes.m32118f((String) Assertions.m32644e(format.f38947n), format.f38944k);
                int iM32939I2 = Util.m32939I(format.f38925A);
                audioProcessingPipeline = audioProcessingPipeline3;
                i4 = i10;
                z3 = audioOffloadSupportMo34604o.f41207b;
                i5 = iM32118f;
                iIntValue = iM32939I2;
                iM32991f0 = -1;
                iM32991f1 = -1;
                i6 = 1;
                z2 = true;
            }
        }
        if (i5 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i6 + ") for: " + format, format);
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i6 + ") for: " + format, format);
        }
        int iMo34720a = i3 != 0 ? i3 : this.f41357p.mo34720a(m34680G(i4, iIntValue, i5), i5, i6, iM32991f1 != -1 ? iM32991f1 : 1, i4, format.f38943j, z2 ? 8.0d : 1.0d);
        this.f41345f0 = false;
        Configuration configuration = new Configuration(format, iM32991f0, i6, iM32991f1, i4, iIntValue, i5, iMo34720a, audioProcessingPipeline, z2, z3, this.f41339c0);
        if (m34686M()) {
            this.f41362u = configuration;
        } else {
            this.f41363v = configuration;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: l */
    public int mo34601l(Format format) {
        if (!MimeTypes.AUDIO_RAW.equals(format.f38947n)) {
            return m34679F().m34531i(format) ? 2 : 0;
        }
        if (Util.m33035w0(format.f38927C)) {
            int i3 = format.f38927C;
            return (i3 == 2 || (this.f41338c && i3 == 4)) ? 2 : 1;
        }
        Log.m32767i("DefaultAudioSink", "Invalid PCM encoding: " + format.f38927C);
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: m */
    public void mo34602m(AuxEffectInfo auxEffectInfo) {
        if (this.f41335a0.equals(auxEffectInfo)) {
            return;
        }
        int i3 = auxEffectInfo.f38832a;
        float f3 = auxEffectInfo.f38833b;
        AudioTrack audioTrack = this.f41365x;
        if (audioTrack != null) {
            if (this.f41335a0.f38832a != i3) {
                audioTrack.attachAuxEffect(i3);
            }
            if (i3 != 0) {
                this.f41365x.setAuxEffectSendLevel(f3);
            }
        }
        this.f41335a0 = auxEffectInfo;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: n */
    public void mo34603n(Clock clock) {
        this.f41350i.m34646u(clock);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: o */
    public AudioOffloadSupport mo34604o(Format format) {
        return this.f41345f0 ? AudioOffloadSupport.f41205d : this.f41358q.mo34671a(format, this.f41308A);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: p */
    public void mo34605p(int i3, int i4) {
        Configuration configuration;
        AudioTrack audioTrack = this.f41365x;
        if (audioTrack == null || !m34687N(audioTrack) || (configuration = this.f41363v) == null || !configuration.f41389k) {
            return;
        }
        this.f41365x.setOffloadDelayPadding(i3, i4);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.f41331X = false;
        if (m34686M()) {
            if (this.f41350i.m34642p() || m34687N(this.f41365x)) {
                this.f41365x.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        this.f41331X = true;
        if (m34686M()) {
            this.f41350i.m34647v();
            this.f41365x.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void playToEndOfStream() {
        if (!this.f41329V && m34686M() && m34678E()) {
            m34691S();
            this.f41329V = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: q */
    public void mo34606q(PlayerId playerId) {
        this.f41360s = playerId;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f41367z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m34541e();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        flush();
        UnmodifiableIterator it = this.f41344f.iterator();
        while (it.hasNext()) {
            ((AudioProcessor) it.next()).reset();
        }
        UnmodifiableIterator it2 = this.f41346g.iterator();
        while (it2.hasNext()) {
            ((AudioProcessor) it2.next()).reset();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.f41364w;
        if (audioProcessingPipeline != null) {
            audioProcessingPipeline.m32522j();
        }
        this.f41331X = false;
        this.f41345f0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setAudioSessionId(int i3) {
        if (this.f41333Z != i3) {
            this.f41333Z = i3;
            this.f41332Y = i3 != 0;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setVolume(float f3) {
        if (this.f41323P != f3) {
            this.f41323P = f3;
            m34698Z();
        }
    }
}
