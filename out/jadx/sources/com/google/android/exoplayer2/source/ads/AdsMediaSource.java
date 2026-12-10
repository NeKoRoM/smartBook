package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.p198ui.AdViewProvider;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {

    /* JADX INFO: renamed from: z */
    private static final MediaSource.MediaPeriodId f77342z = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: m */
    private final MediaSource f77343m;

    /* JADX INFO: renamed from: n */
    final MediaItem.DrmConfiguration f77344n;

    /* JADX INFO: renamed from: o */
    private final MediaSource.Factory f77345o;

    /* JADX INFO: renamed from: p */
    private final AdsLoader f77346p;

    /* JADX INFO: renamed from: q */
    private final AdViewProvider f77347q;

    /* JADX INFO: renamed from: r */
    private final DataSpec f77348r;

    /* JADX INFO: renamed from: s */
    private final Object f77349s;

    /* JADX INFO: renamed from: v */
    private ComponentListener f77352v;

    /* JADX INFO: renamed from: w */
    private Timeline f77353w;

    /* JADX INFO: renamed from: x */
    private AdPlaybackState f77354x;

    /* JADX INFO: renamed from: t */
    private final Handler f77350t = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u */
    private final Timeline.Period f77351u = new Timeline.Period();

    /* JADX INFO: renamed from: y */
    private AdMediaSourceHolder[][] f77355y = new AdMediaSourceHolder[0][];

    /* JADX INFO: loaded from: classes.dex */
    public static final class AdLoadException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f77356b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        private AdLoadException(int i3, Exception exc) {
            super(exc);
            this.f77356b = i3;
        }

        /* JADX INFO: renamed from: a */
        public static AdLoadException m71096a(Exception exc) {
            return new AdLoadException(0, exc);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class AdMediaSourceHolder {

        /* JADX INFO: renamed from: a */
        private final MediaSource.MediaPeriodId f77357a;

        /* JADX INFO: renamed from: b */
        private final List f77358b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private Uri f77359c;

        /* JADX INFO: renamed from: d */
        private MediaSource f77360d;

        /* JADX INFO: renamed from: e */
        private Timeline f77361e;

        public AdMediaSourceHolder(MediaSource.MediaPeriodId mediaPeriodId) {
            this.f77357a = mediaPeriodId;
        }

        /* JADX INFO: renamed from: a */
        public MediaPeriod m71097a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
            this.f77358b.add(maskingMediaPeriod);
            MediaSource mediaSource = this.f77360d;
            if (mediaSource != null) {
                maskingMediaPeriod.m70791n(mediaSource);
                maskingMediaPeriod.m70792o(AdsMediaSource.this.new AdPrepareListener((Uri) Assertions.m73586e(this.f77359c)));
            }
            Timeline timeline = this.f77361e;
            if (timeline != null) {
                maskingMediaPeriod.m70785a(new MediaSource.MediaPeriodId(timeline.mo67162q(0), mediaPeriodId.f77058d));
            }
            return maskingMediaPeriod;
        }

        /* JADX INFO: renamed from: b */
        public long m71098b() {
            Timeline timeline = this.f77361e;
            return timeline == null ? C16907C.TIME_UNSET : timeline.m68257j(0, AdsMediaSource.this.f77351u).m68276n();
        }

        /* JADX INFO: renamed from: c */
        public void m71099c(Timeline timeline) {
            Assertions.m73582a(timeline.mo68032m() == 1);
            if (this.f77361e == null) {
                Object objMo67162q = timeline.mo67162q(0);
                for (int i3 = 0; i3 < this.f77358b.size(); i3++) {
                    MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f77358b.get(i3);
                    maskingMediaPeriod.m70785a(new MediaSource.MediaPeriodId(objMo67162q, maskingMediaPeriod.f77022b.f77058d));
                }
            }
            this.f77361e = timeline;
        }

        /* JADX INFO: renamed from: d */
        public boolean m71100d() {
            return this.f77360d != null;
        }

        /* JADX INFO: renamed from: e */
        public void m71101e(MediaSource mediaSource, Uri uri) {
            this.f77360d = mediaSource;
            this.f77359c = uri;
            for (int i3 = 0; i3 < this.f77358b.size(); i3++) {
                MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f77358b.get(i3);
                maskingMediaPeriod.m70791n(mediaSource);
                maskingMediaPeriod.m70792o(AdsMediaSource.this.new AdPrepareListener(uri));
            }
            AdsMediaSource.this.m70696q0(this.f77357a, mediaSource);
        }

        /* JADX INFO: renamed from: f */
        public boolean m71102f() {
            return this.f77358b.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        public void m71103g() {
            if (m71100d()) {
                AdsMediaSource.this.m70697r0(this.f77357a);
            }
        }

        /* JADX INFO: renamed from: h */
        public void m71104h(MaskingMediaPeriod maskingMediaPeriod) {
            this.f77358b.remove(maskingMediaPeriod);
            maskingMediaPeriod.m70790m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {

        /* JADX INFO: renamed from: a */
        private final Uri f77363a;

        public AdPrepareListener(Uri uri) {
            this.f77363a = uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m71107e(MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f77346p.handlePrepareComplete(AdsMediaSource.this, mediaPeriodId.f77056b, mediaPeriodId.f77057c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m71108f(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
            AdsMediaSource.this.f77346p.handlePrepareError(AdsMediaSource.this, mediaPeriodId.f77056b, mediaPeriodId.f77057c, iOException);
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: a */
        public void mo70793a(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.m70656a0(mediaPeriodId).m70837w(new LoadEventInfo(LoadEventInfo.m70782a(), new DataSpec(this.f77363a), SystemClock.elapsedRealtime()), 6, AdLoadException.m71096a(iOException), true);
            AdsMediaSource.this.f77350t.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77403b.m71108f(mediaPeriodId, iOException);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: b */
        public void mo70794b(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f77350t.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77406b.m71107e(mediaPeriodId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    final class ComponentListener implements AdsLoader.EventListener {

        /* JADX INFO: renamed from: a */
        private final Handler f77365a = Util.m74062w();

        /* JADX INFO: renamed from: b */
        private volatile boolean f77366b;

        public ComponentListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m71110c(AdPlaybackState adPlaybackState) {
            if (this.f77366b) {
                return;
            }
            AdsMediaSource.this.m71085H0(adPlaybackState);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        /* JADX INFO: renamed from: a */
        public void mo71077a(final AdPlaybackState adPlaybackState) {
            if (this.f77366b) {
                return;
            }
            this.f77365a.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77408b.m71110c(adPlaybackState);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public void m71111d() {
            this.f77366b = true;
            this.f77365a.removeCallbacksAndMessages(null);
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSource.Factory factory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.f77343m = mediaSource;
        this.f77344n = ((MediaItem.LocalConfiguration) Assertions.m73586e(mediaSource.getMediaItem().f73661c)).f73760d;
        this.f77345o = factory;
        this.f77346p = adsLoader;
        this.f77347q = adViewProvider;
        this.f77348r = dataSpec;
        this.f77349s = obj;
        adsLoader.setSupportedContentTypes(factory.getSupportedTypes());
    }

    /* JADX INFO: renamed from: B0 */
    private long[][] m71080B0() {
        long[][] jArr = new long[this.f77355y.length][];
        int i3 = 0;
        while (true) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f77355y;
            if (i3 >= adMediaSourceHolderArr.length) {
                return jArr;
            }
            jArr[i3] = new long[adMediaSourceHolderArr[i3].length];
            int i4 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr2 = this.f77355y[i3];
                if (i4 < adMediaSourceHolderArr2.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr2[i4];
                    jArr[i3][i4] = adMediaSourceHolder == null ? C16907C.TIME_UNSET : adMediaSourceHolder.m71098b();
                    i4++;
                }
            }
            i3++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ void m71081D0(ComponentListener componentListener) {
        this.f77346p.start(this, this.f77348r, this.f77349s, this.f77347q, componentListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public /* synthetic */ void m71082E0(ComponentListener componentListener) {
        this.f77346p.stop(this, componentListener);
    }

    /* JADX INFO: renamed from: F0 */
    private void m71083F0() {
        Uri uri;
        AdPlaybackState adPlaybackState = this.f77354x;
        if (adPlaybackState == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f77355y.length; i3++) {
            int i4 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr = this.f77355y[i3];
                if (i4 < adMediaSourceHolderArr.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr[i4];
                    AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(i3);
                    if (adMediaSourceHolder != null && !adMediaSourceHolder.m71100d()) {
                        Uri[] uriArr = adGroupM71050d.f77337f;
                        if (i4 < uriArr.length && (uri = uriArr[i4]) != null) {
                            MediaItem.Builder builderM67664j = new MediaItem.Builder().m67664j(uri);
                            MediaItem.DrmConfiguration drmConfiguration = this.f77344n;
                            if (drmConfiguration != null) {
                                builderM67664j.m67657c(drmConfiguration);
                            }
                            adMediaSourceHolder.m71101e(this.f77345o.mo70756d(builderM67664j.m67655a()), uri);
                        }
                    }
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m71084G0() {
        Timeline timeline = this.f77353w;
        AdPlaybackState adPlaybackState = this.f77354x;
        if (adPlaybackState == null || timeline == null) {
            return;
        }
        if (adPlaybackState.f77320c == 0) {
            m70662g0(timeline);
        } else {
            this.f77354x = adPlaybackState.m71056k(m71080B0());
            m70662g0(new SinglePeriodAdTimeline(timeline, this.f77354x));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public void m71085H0(AdPlaybackState adPlaybackState) {
        AdPlaybackState adPlaybackState2 = this.f77354x;
        if (adPlaybackState2 == null) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = new AdMediaSourceHolder[adPlaybackState.f77320c][];
            this.f77355y = adMediaSourceHolderArr;
            Arrays.fill(adMediaSourceHolderArr, new AdMediaSourceHolder[0]);
        } else {
            Assertions.m73588g(adPlaybackState.f77320c == adPlaybackState2.f77320c);
        }
        this.f77354x = adPlaybackState;
        m71083F0();
        m71084G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo70692l0(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.m70807c() ? mediaPeriodId : mediaPeriodId2;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        if (((AdPlaybackState) Assertions.m73586e(this.f77354x)).f77320c <= 0 || !mediaPeriodId.m70807c()) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
            maskingMediaPeriod.m70791n(this.f77343m);
            maskingMediaPeriod.m70785a(mediaPeriodId);
            return maskingMediaPeriod;
        }
        int i3 = mediaPeriodId.f77056b;
        int i4 = mediaPeriodId.f77057c;
        AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f77355y;
        AdMediaSourceHolder[] adMediaSourceHolderArr2 = adMediaSourceHolderArr[i3];
        if (adMediaSourceHolderArr2.length <= i4) {
            adMediaSourceHolderArr[i3] = (AdMediaSourceHolder[]) Arrays.copyOf(adMediaSourceHolderArr2, i4 + 1);
        }
        AdMediaSourceHolder adMediaSourceHolder = this.f77355y[i3][i4];
        if (adMediaSourceHolder == null) {
            adMediaSourceHolder = new AdMediaSourceHolder(mediaPeriodId);
            this.f77355y[i3][i4] = adMediaSourceHolder;
            m71083F0();
        }
        return adMediaSourceHolder.m71097a(mediaPeriodId, allocator, j3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public void m70689o0(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        if (mediaPeriodId.m70807c()) {
            ((AdMediaSourceHolder) Assertions.m73586e(this.f77355y[mediaPeriodId.f77056b][mediaPeriodId.f77057c])).m71099c(timeline);
        } else {
            Assertions.m73582a(timeline.mo68032m() == 1);
            this.f77353w = timeline;
        }
        m71084G0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.f77022b;
        if (!mediaPeriodId.m70807c()) {
            maskingMediaPeriod.m70790m();
            return;
        }
        AdMediaSourceHolder adMediaSourceHolder = (AdMediaSourceHolder) Assertions.m73586e(this.f77355y[mediaPeriodId.f77056b][mediaPeriodId.f77057c]);
        adMediaSourceHolder.m71104h(maskingMediaPeriod);
        if (adMediaSourceHolder.m71102f()) {
            adMediaSourceHolder.m71103g();
            this.f77355y[mediaPeriodId.f77056b][mediaPeriodId.f77057c] = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        super.mo70661f0(transferListener);
        final ComponentListener componentListener = new ComponentListener();
        this.f77352v = componentListener;
        m70696q0(f77342z, this.f77343m);
        this.f77350t.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f77399b.m71081D0(componentListener);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77343m.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        super.mo70663h0();
        final ComponentListener componentListener = (ComponentListener) Assertions.m73586e(this.f77352v);
        this.f77352v = null;
        componentListener.m71111d();
        this.f77353w = null;
        this.f77354x = null;
        this.f77355y = new AdMediaSourceHolder[0][];
        this.f77350t.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f77401b.m71082E0(componentListener);
            }
        });
    }
}
