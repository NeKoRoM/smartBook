package androidx.media3.exoplayer.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.CompositeMediaSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {

    /* JADX INFO: renamed from: z */
    private static final MediaSource.MediaPeriodId f42905z = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: m */
    private final MediaSource f42906m;

    /* JADX INFO: renamed from: n */
    final MediaItem.DrmConfiguration f42907n;

    /* JADX INFO: renamed from: o */
    private final MediaSource.Factory f42908o;

    /* JADX INFO: renamed from: p */
    private final AdsLoader f42909p;

    /* JADX INFO: renamed from: q */
    private final AdViewProvider f42910q;

    /* JADX INFO: renamed from: r */
    private final DataSpec f42911r;

    /* JADX INFO: renamed from: s */
    private final Object f42912s;

    /* JADX INFO: renamed from: v */
    private ComponentListener f42915v;

    /* JADX INFO: renamed from: w */
    private Timeline f42916w;

    /* JADX INFO: renamed from: x */
    private AdPlaybackState f42917x;

    /* JADX INFO: renamed from: t */
    private final Handler f42913t = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u */
    private final Timeline.Period f42914u = new Timeline.Period();

    /* JADX INFO: renamed from: y */
    private AdMediaSourceHolder[][] f42918y = new AdMediaSourceHolder[0][];

    /* JADX INFO: loaded from: classes5.dex */
    public static final class AdLoadException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f42919b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        private AdLoadException(int i3, Exception exc) {
            super(exc);
            this.f42919b = i3;
        }

        /* JADX INFO: renamed from: a */
        public static AdLoadException m36247a(Exception exc) {
            return new AdLoadException(0, exc);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private final class AdMediaSourceHolder {

        /* JADX INFO: renamed from: a */
        private final MediaSource.MediaPeriodId f42920a;

        /* JADX INFO: renamed from: b */
        private final List f42921b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private Uri f42922c;

        /* JADX INFO: renamed from: d */
        private MediaSource f42923d;

        /* JADX INFO: renamed from: e */
        private Timeline f42924e;

        public AdMediaSourceHolder(MediaSource.MediaPeriodId mediaPeriodId) {
            this.f42920a = mediaPeriodId;
        }

        /* JADX INFO: renamed from: a */
        public MediaPeriod m36248a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
            this.f42921b.add(maskingMediaPeriod);
            MediaSource mediaSource = this.f42923d;
            if (mediaSource != null) {
                maskingMediaPeriod.m35988o(mediaSource);
                maskingMediaPeriod.m35989p(AdsMediaSource.this.new AdPrepareListener((Uri) Assertions.m32644e(this.f42922c)));
            }
            Timeline timeline = this.f42924e;
            if (timeline != null) {
                maskingMediaPeriod.m35982a(new MediaSource.MediaPeriodId(timeline.mo32288q(0), mediaPeriodId.f42657d));
            }
            return maskingMediaPeriod;
        }

        /* JADX INFO: renamed from: b */
        public long m36249b() {
            Timeline timeline = this.f42924e;
            return timeline == null ? C16907C.TIME_UNSET : timeline.m32358j(0, AdsMediaSource.this.f42914u).m32377n();
        }

        /* JADX INFO: renamed from: c */
        public void m36250c(Timeline timeline) {
            Assertions.m32640a(timeline.mo32286m() == 1);
            if (this.f42924e == null) {
                Object objMo32288q = timeline.mo32288q(0);
                for (int i3 = 0; i3 < this.f42921b.size(); i3++) {
                    MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f42921b.get(i3);
                    maskingMediaPeriod.m35982a(new MediaSource.MediaPeriodId(objMo32288q, maskingMediaPeriod.f42620b.f42657d));
                }
            }
            this.f42924e = timeline;
        }

        /* JADX INFO: renamed from: d */
        public boolean m36251d() {
            return this.f42923d != null;
        }

        /* JADX INFO: renamed from: e */
        public void m36252e(MediaSource mediaSource, Uri uri) {
            this.f42923d = mediaSource;
            this.f42922c = uri;
            for (int i3 = 0; i3 < this.f42921b.size(); i3++) {
                MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f42921b.get(i3);
                maskingMediaPeriod.m35988o(mediaSource);
                maskingMediaPeriod.m35989p(AdsMediaSource.this.new AdPrepareListener(uri));
            }
            AdsMediaSource.this.m35895r0(this.f42920a, mediaSource);
        }

        /* JADX INFO: renamed from: f */
        public boolean m36253f() {
            return this.f42921b.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        public void m36254g() {
            if (m36251d()) {
                AdsMediaSource.this.m35896s0(this.f42920a);
            }
        }

        /* JADX INFO: renamed from: h */
        public void m36255h(MaskingMediaPeriod maskingMediaPeriod) {
            this.f42921b.remove(maskingMediaPeriod);
            maskingMediaPeriod.m35987n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes5.dex */
    final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {

        /* JADX INFO: renamed from: a */
        private final Uri f42926a;

        public AdPrepareListener(Uri uri) {
            this.f42926a = uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m36258e(MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f42909p.handlePrepareComplete(AdsMediaSource.this, mediaPeriodId.f42655b, mediaPeriodId.f42656c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m36259f(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
            AdsMediaSource.this.f42909p.handlePrepareError(AdsMediaSource.this, mediaPeriodId.f42655b, mediaPeriodId.f42656c, iOException);
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: a */
        public void mo35990a(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f42913t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42969b.m36258e(mediaPeriodId);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: b */
        public void mo35991b(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.m35863b0(mediaPeriodId).m36036w(new LoadEventInfo(LoadEventInfo.m35979a(), new DataSpec(this.f42926a), SystemClock.elapsedRealtime()), 6, AdLoadException.m36247a(iOException), true);
            AdsMediaSource.this.f42913t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42966b.m36259f(mediaPeriodId, iOException);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes10.dex */
    final class ComponentListener implements AdsLoader.EventListener {

        /* JADX INFO: renamed from: a */
        private final Handler f42928a = Util.m33032v();

        /* JADX INFO: renamed from: b */
        private volatile boolean f42929b;

        public ComponentListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m36261c(AdPlaybackState adPlaybackState) {
            if (this.f42929b) {
                return;
            }
            AdsMediaSource.this.m36237I0(adPlaybackState);
        }

        @Override // androidx.media3.exoplayer.source.ads.AdsLoader.EventListener
        /* JADX INFO: renamed from: a */
        public void mo36228a(final AdPlaybackState adPlaybackState) {
            if (this.f42929b) {
                return;
            }
            this.f42928a.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42971b.m36261c(adPlaybackState);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public void m36262d() {
            this.f42929b = true;
            this.f42928a.removeCallbacksAndMessages(null);
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSource.Factory factory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.f42906m = mediaSource;
        this.f42907n = ((MediaItem.LocalConfiguration) Assertions.m32644e(mediaSource.getMediaItem().f39027c)).f39128d;
        this.f42908o = factory;
        this.f42909p = adsLoader;
        this.f42910q = adViewProvider;
        this.f42911r = dataSpec;
        this.f42912s = obj;
        adsLoader.setSupportedContentTypes(factory.getSupportedTypes());
    }

    /* JADX INFO: renamed from: C0 */
    private long[][] m36232C0() {
        long[][] jArr = new long[this.f42918y.length][];
        int i3 = 0;
        while (true) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f42918y;
            if (i3 >= adMediaSourceHolderArr.length) {
                return jArr;
            }
            jArr[i3] = new long[adMediaSourceHolderArr[i3].length];
            int i4 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr2 = this.f42918y[i3];
                if (i4 < adMediaSourceHolderArr2.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr2[i4];
                    jArr[i3][i4] = adMediaSourceHolder == null ? C16907C.TIME_UNSET : adMediaSourceHolder.m36249b();
                    i4++;
                }
            }
            i3++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public /* synthetic */ void m36233E0(ComponentListener componentListener) {
        this.f42909p.start(this, this.f42911r, this.f42912s, this.f42910q, componentListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public /* synthetic */ void m36234F0(ComponentListener componentListener) {
        this.f42909p.stop(this, componentListener);
    }

    /* JADX INFO: renamed from: G0 */
    private void m36235G0() {
        Uri uri;
        AdPlaybackState adPlaybackState = this.f42917x;
        if (adPlaybackState == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f42918y.length; i3++) {
            int i4 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr = this.f42918y[i3];
                if (i4 < adMediaSourceHolderArr.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr[i4];
                    AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(i3);
                    if (adMediaSourceHolder != null && !adMediaSourceHolder.m36251d()) {
                        Uri[] uriArr = adGroupM31735d.f38808f;
                        if (i4 < uriArr.length && (uri = uriArr[i4]) != null) {
                            MediaItem.Builder builderM31944j = new MediaItem.Builder().m31944j(uri);
                            MediaItem.DrmConfiguration drmConfiguration = this.f42907n;
                            if (drmConfiguration != null) {
                                builderM31944j.m31937c(drmConfiguration);
                            }
                            adMediaSourceHolder.m36252e(this.f42908o.mo35154d(builderM31944j.m31935a()), uri);
                        }
                    }
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m36236H0() {
        Timeline timeline = this.f42916w;
        AdPlaybackState adPlaybackState = this.f42917x;
        if (adPlaybackState == null || timeline == null) {
            return;
        }
        if (adPlaybackState.f38791c == 0) {
            m35868h0(timeline);
        } else {
            this.f42917x = adPlaybackState.m31741k(m36232C0());
            m35868h0(new SinglePeriodAdTimeline(timeline, this.f42917x));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public void m36237I0(AdPlaybackState adPlaybackState) {
        AdPlaybackState adPlaybackState2 = this.f42917x;
        if (adPlaybackState2 == null) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = new AdMediaSourceHolder[adPlaybackState.f38791c][];
            this.f42918y = adMediaSourceHolderArr;
            Arrays.fill(adMediaSourceHolderArr, new AdMediaSourceHolder[0]);
        } else {
            Assertions.m32646g(adPlaybackState.f38791c == adPlaybackState2.f38791c);
        }
        this.f42917x = adPlaybackState;
        m36235G0();
        m36236H0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.f42620b;
        if (!mediaPeriodId.m36008c()) {
            maskingMediaPeriod.m35987n();
            return;
        }
        AdMediaSourceHolder adMediaSourceHolder = (AdMediaSourceHolder) Assertions.m32644e(this.f42918y[mediaPeriodId.f42655b][mediaPeriodId.f42656c]);
        adMediaSourceHolder.m36255h(maskingMediaPeriod);
        if (adMediaSourceHolder.m36253f()) {
            adMediaSourceHolder.m36254g();
            this.f42918y[mediaPeriodId.f42655b][mediaPeriodId.f42656c] = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo35891m0(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.m36008c() ? mediaPeriodId : mediaPeriodId2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void m35888p0(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        if (mediaPeriodId.m36008c()) {
            ((AdMediaSourceHolder) Assertions.m32644e(this.f42918y[mediaPeriodId.f42655b][mediaPeriodId.f42656c])).m36250c(timeline);
        } else {
            Assertions.m32640a(timeline.mo32286m() == 1);
            this.f42916w = timeline;
        }
        m36236H0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        if (((AdPlaybackState) Assertions.m32644e(this.f42917x)).f38791c <= 0 || !mediaPeriodId.m36008c()) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
            maskingMediaPeriod.m35988o(this.f42906m);
            maskingMediaPeriod.m35982a(mediaPeriodId);
            return maskingMediaPeriod;
        }
        int i3 = mediaPeriodId.f42655b;
        int i4 = mediaPeriodId.f42656c;
        AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f42918y;
        AdMediaSourceHolder[] adMediaSourceHolderArr2 = adMediaSourceHolderArr[i3];
        if (adMediaSourceHolderArr2.length <= i4) {
            adMediaSourceHolderArr[i3] = (AdMediaSourceHolder[]) Arrays.copyOf(adMediaSourceHolderArr2, i4 + 1);
        }
        AdMediaSourceHolder adMediaSourceHolder = this.f42918y[i3][i4];
        if (adMediaSourceHolder == null) {
            adMediaSourceHolder = new AdMediaSourceHolder(mediaPeriodId);
            this.f42918y[i3][i4] = adMediaSourceHolder;
            m36235G0();
        }
        return adMediaSourceHolder.m36248a(mediaPeriodId, allocator, j3);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public void mo35148U(MediaItem mediaItem) {
        this.f42906m.mo35148U(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        super.mo35149g0(transferListener);
        final ComponentListener componentListener = new ComponentListener();
        this.f42915v = componentListener;
        m35895r0(f42905z, this.f42906m);
        this.f42913t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f42962b.m36233E0(componentListener);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f42906m.getMediaItem();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        super.mo35150i0();
        final ComponentListener componentListener = (ComponentListener) Assertions.m32644e(this.f42915v);
        this.f42915v = null;
        componentListener.m36262d();
        this.f42916w = null;
        this.f42917x = null;
        this.f42918y = new AdMediaSourceHolder[0][];
        this.f42913t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f42964b.m36234F0(componentListener);
            }
        });
    }
}
