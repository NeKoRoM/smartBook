package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.common.base.Function;
import com.google.common.base.Supplier;

/* JADX INFO: loaded from: classes8.dex */
public interface ExoPlayer extends Player {

    /* JADX INFO: loaded from: classes13.dex */
    @UnstableApi
    @Deprecated
    public interface AudioComponent {
    }

    /* JADX INFO: loaded from: classes13.dex */
    @UnstableApi
    public interface AudioOffloadListener {
        /* JADX INFO: renamed from: x */
        void mo33514x(boolean z2);

        /* JADX INFO: renamed from: y */
        void mo33515y(boolean z2);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        boolean f40479A;

        /* JADX INFO: renamed from: B */
        boolean f40480B;

        /* JADX INFO: renamed from: C */
        Looper f40481C;

        /* JADX INFO: renamed from: D */
        boolean f40482D;

        /* JADX INFO: renamed from: E */
        boolean f40483E;

        /* JADX INFO: renamed from: a */
        final Context f40484a;

        /* JADX INFO: renamed from: b */
        Clock f40485b;

        /* JADX INFO: renamed from: c */
        long f40486c;

        /* JADX INFO: renamed from: d */
        Supplier f40487d;

        /* JADX INFO: renamed from: e */
        Supplier f40488e;

        /* JADX INFO: renamed from: f */
        Supplier f40489f;

        /* JADX INFO: renamed from: g */
        Supplier f40490g;

        /* JADX INFO: renamed from: h */
        Supplier f40491h;

        /* JADX INFO: renamed from: i */
        Function f40492i;

        /* JADX INFO: renamed from: j */
        Looper f40493j;

        /* JADX INFO: renamed from: k */
        PriorityTaskManager f40494k;

        /* JADX INFO: renamed from: l */
        AudioAttributes f40495l;

        /* JADX INFO: renamed from: m */
        boolean f40496m;

        /* JADX INFO: renamed from: n */
        int f40497n;

        /* JADX INFO: renamed from: o */
        boolean f40498o;

        /* JADX INFO: renamed from: p */
        boolean f40499p;

        /* JADX INFO: renamed from: q */
        boolean f40500q;

        /* JADX INFO: renamed from: r */
        int f40501r;

        /* JADX INFO: renamed from: s */
        int f40502s;

        /* JADX INFO: renamed from: t */
        boolean f40503t;

        /* JADX INFO: renamed from: u */
        SeekParameters f40504u;

        /* JADX INFO: renamed from: v */
        long f40505v;

        /* JADX INFO: renamed from: w */
        long f40506w;

        /* JADX INFO: renamed from: x */
        LivePlaybackSpeedControl f40507x;

        /* JADX INFO: renamed from: y */
        long f40508y;

        /* JADX INFO: renamed from: z */
        long f40509z;

        public Builder(final Context context) {
            this(context, new Supplier() { // from class: androidx.media3.exoplayer.m
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.m33520f(context);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.n
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.m33521g(context);
                }
            });
        }

        private Builder(final Context context, Supplier supplier, Supplier supplier2) {
            this(context, supplier, supplier2, new Supplier() { // from class: androidx.media3.exoplayer.o
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.m33522h(context);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.p
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return new DefaultLoadControl();
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.q
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return DefaultBandwidthMeter.m36763m(context);
                }
            }, new Function() { // from class: androidx.media3.exoplayer.s
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return new DefaultAnalyticsCollector((Clock) obj);
                }
            });
        }

        private Builder(Context context, Supplier supplier, Supplier supplier2, Supplier supplier3, Supplier supplier4, Supplier supplier5, Function function) {
            this.f40484a = (Context) Assertions.m32644e(context);
            this.f40487d = supplier;
            this.f40488e = supplier2;
            this.f40489f = supplier3;
            this.f40490g = supplier4;
            this.f40491h = supplier5;
            this.f40492i = function;
            this.f40493j = Util.m32957R();
            this.f40495l = AudioAttributes.f38813i;
            this.f40497n = 0;
            this.f40501r = 1;
            this.f40502s = 0;
            this.f40503t = true;
            this.f40504u = SeekParameters.f40809g;
            this.f40505v = com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            this.f40506w = 15000L;
            this.f40507x = new DefaultLivePlaybackSpeedControl.Builder().m33475a();
            this.f40485b = Clock.f39840a;
            this.f40508y = 500L;
            this.f40509z = 2000L;
            this.f40480B = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ RenderersFactory m33520f(Context context) {
            return new DefaultRenderersFactory(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static /* synthetic */ MediaSource.Factory m33521g(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static /* synthetic */ TrackSelector m33522h(Context context) {
            return new DefaultTrackSelector(context);
        }

        /* JADX INFO: renamed from: e */
        public ExoPlayer m33524e() {
            Assertions.m32646g(!this.f40482D);
            this.f40482D = true;
            return new ExoPlayerImpl(this, null);
        }
    }

    @UnstableApi
    @Deprecated
    public interface DeviceComponent {
    }

    @UnstableApi
    @Deprecated
    public interface TextComponent {
    }

    @UnstableApi
    @Deprecated
    public interface VideoComponent {
    }

    /* JADX INFO: renamed from: e */
    DecoderCounters mo33508e();

    /* JADX INFO: renamed from: f */
    DecoderCounters mo33509f();

    /* JADX INFO: renamed from: h */
    Format mo33510h();

    /* JADX INFO: renamed from: i */
    Format mo33511i();

    /* JADX INFO: renamed from: j */
    void mo33512j(MediaSource mediaSource, boolean z2);

    /* JADX INFO: renamed from: m */
    void mo33513m(MediaSource mediaSource);
}
