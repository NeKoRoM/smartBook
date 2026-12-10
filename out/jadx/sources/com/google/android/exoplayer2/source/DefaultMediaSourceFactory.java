package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.p198ui.AdViewProvider;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.text.SubtitleDecoderFactory;
import com.google.android.exoplayer2.text.SubtitleExtractor;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DefaultMediaSourceFactory implements MediaSourceFactory {

    /* JADX INFO: renamed from: a */
    private final DelegateFactoryLoader f76975a;

    /* JADX INFO: renamed from: b */
    private DataSource.Factory f76976b;

    /* JADX INFO: renamed from: c */
    private MediaSource.Factory f76977c;

    /* JADX INFO: renamed from: d */
    private AdsLoader.Provider f76978d;

    /* JADX INFO: renamed from: e */
    private AdViewProvider f76979e;

    /* JADX INFO: renamed from: f */
    private LoadErrorHandlingPolicy f76980f;

    /* JADX INFO: renamed from: g */
    private long f76981g;

    /* JADX INFO: renamed from: h */
    private long f76982h;

    /* JADX INFO: renamed from: i */
    private long f76983i;

    /* JADX INFO: renamed from: j */
    private float f76984j;

    /* JADX INFO: renamed from: k */
    private float f76985k;

    /* JADX INFO: renamed from: l */
    private boolean f76986l;

    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public interface AdsLoaderProvider extends AdsLoader.Provider {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class DelegateFactoryLoader {

        /* JADX INFO: renamed from: a */
        private final ExtractorsFactory f76987a;

        /* JADX INFO: renamed from: b */
        private final Map f76988b;

        /* JADX INFO: renamed from: c */
        private final Set f76989c;

        /* JADX INFO: renamed from: d */
        private final Map f76990d;

        /* JADX INFO: renamed from: e */
        private DataSource.Factory f76991e;

        /* JADX INFO: renamed from: f */
        private CmcdConfiguration.Factory f76992f;

        /* JADX INFO: renamed from: g */
        private DrmSessionManagerProvider f76993g;

        /* JADX INFO: renamed from: h */
        private LoadErrorHandlingPolicy f76994h;

        /* JADX INFO: renamed from: f */
        private void m70765f() {
            m70771n(0);
            m70771n(1);
            m70771n(2);
            m70771n(3);
            m70771n(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public /* synthetic */ MediaSource.Factory m70770m(DataSource.Factory factory) {
            return new ProgressiveMediaSource.Factory(factory, this.f76987a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0078  */
        /* JADX INFO: renamed from: n */
        private Supplier m70771n(int i3) {
            Supplier supplier;
            Supplier supplier2;
            if (this.f76988b.containsKey(Integer.valueOf(i3))) {
                return (Supplier) this.f76988b.get(Integer.valueOf(i3));
            }
            final DataSource.Factory factory = (DataSource.Factory) Assertions.m73586e(this.f76991e);
            Supplier supplier3 = null;
            try {
                if (i3 == 0) {
                    final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(MediaSource.Factory.class);
                    supplier = new Supplier() { // from class: com.google.android.exoplayer2.source.e
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return DefaultMediaSourceFactory.m70747g(clsAsSubclass, factory);
                        }
                    };
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                final Class clsAsSubclass2 = RtspMediaSource.Factory.class.asSubclass(MediaSource.Factory.class);
                                supplier2 = new Supplier() { // from class: com.google.android.exoplayer2.source.h
                                    @Override // com.google.common.base.Supplier
                                    public final Object get() {
                                        return DefaultMediaSourceFactory.m70746f(clsAsSubclass2);
                                    }
                                };
                            } else if (i3 == 4) {
                                supplier2 = new Supplier() { // from class: com.google.android.exoplayer2.source.i
                                    @Override // com.google.common.base.Supplier
                                    public final Object get() {
                                        return this.f78178b.m70770m(factory);
                                    }
                                };
                            }
                            supplier3 = supplier2;
                        } else {
                            final Class clsAsSubclass3 = HlsMediaSource.Factory.class.asSubclass(MediaSource.Factory.class);
                            supplier = new Supplier() { // from class: com.google.android.exoplayer2.source.g
                                @Override // com.google.common.base.Supplier
                                public final Object get() {
                                    return DefaultMediaSourceFactory.m70747g(clsAsSubclass3, factory);
                                }
                            };
                        }
                        this.f76988b.put(Integer.valueOf(i3), supplier3);
                        if (supplier3 != null) {
                            this.f76989c.add(Integer.valueOf(i3));
                        }
                        return supplier3;
                    }
                    final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(MediaSource.Factory.class);
                    supplier = new Supplier() { // from class: com.google.android.exoplayer2.source.f
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return DefaultMediaSourceFactory.m70747g(clsAsSubclass4, factory);
                        }
                    };
                }
                supplier3 = supplier;
            } catch (ClassNotFoundException unused) {
            }
            this.f76988b.put(Integer.valueOf(i3), supplier3);
            if (supplier3 != null) {
                this.f76989c.add(Integer.valueOf(i3));
            }
            return supplier3;
        }

        /* JADX INFO: renamed from: g */
        public MediaSource.Factory m70772g(int i3) {
            MediaSource.Factory factory = (MediaSource.Factory) this.f76990d.get(Integer.valueOf(i3));
            if (factory != null) {
                return factory;
            }
            Supplier supplierM70771n = m70771n(i3);
            if (supplierM70771n == null) {
                return null;
            }
            MediaSource.Factory factory2 = (MediaSource.Factory) supplierM70771n.get();
            CmcdConfiguration.Factory factory3 = this.f76992f;
            if (factory3 != null) {
                factory2.mo70753a(factory3);
            }
            DrmSessionManagerProvider drmSessionManagerProvider = this.f76993g;
            if (drmSessionManagerProvider != null) {
                factory2.mo70754b(drmSessionManagerProvider);
            }
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f76994h;
            if (loadErrorHandlingPolicy != null) {
                factory2.mo70755c(loadErrorHandlingPolicy);
            }
            this.f76990d.put(Integer.valueOf(i3), factory2);
            return factory2;
        }

        /* JADX INFO: renamed from: h */
        public int[] m70773h() {
            m70765f();
            return Ints.m81720n(this.f76989c);
        }

        /* JADX INFO: renamed from: o */
        public void m70774o(CmcdConfiguration.Factory factory) {
            this.f76992f = factory;
            Iterator it = this.f76990d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo70753a(factory);
            }
        }

        /* JADX INFO: renamed from: p */
        public void m70775p(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f76993g = drmSessionManagerProvider;
            Iterator it = this.f76990d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo70754b(drmSessionManagerProvider);
            }
        }

        /* JADX INFO: renamed from: q */
        public void m70776q(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f76994h = loadErrorHandlingPolicy;
            Iterator it = this.f76990d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo70755c(loadErrorHandlingPolicy);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class UnknownSubtitlesExtractor implements Extractor {

        /* JADX INFO: renamed from: a */
        private final Format f76995a;

        public UnknownSubtitlesExtractor(Format format) {
            this.f76995a = format;
        }

        @Override // com.google.android.exoplayer2.extractor.Extractor
        /* JADX INFO: renamed from: c */
        public void mo69335c(ExtractorOutput extractorOutput) {
            TrackOutput trackOutputTrack = extractorOutput.track(0, 3);
            extractorOutput.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
            extractorOutput.endTracks();
            trackOutputTrack.mo69332d(this.f76995a.m67570b().m67634g0("text/x-unknown").m67612K(this.f76995a.f73597n).m67608G());
        }

        @Override // com.google.android.exoplayer2.extractor.Extractor
        /* JADX INFO: renamed from: d */
        public boolean mo69336d(ExtractorInput extractorInput) {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.Extractor
        /* JADX INFO: renamed from: e */
        public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
            return extractorInput.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // com.google.android.exoplayer2.extractor.Extractor
        public void release() {
        }

        @Override // com.google.android.exoplayer2.extractor.Extractor
        public void seek(long j3, long j4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ MediaSource.Factory m70746f(Class cls) {
        return m70751k(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ MediaSource.Factory m70747g(Class cls, DataSource.Factory factory) {
        return m70752l(cls, factory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Extractor[] m70748h(Format format) {
        SubtitleDecoderFactory subtitleDecoderFactory = SubtitleDecoderFactory.f78817a;
        return new Extractor[]{subtitleDecoderFactory.mo72244a(format) ? new SubtitleExtractor(subtitleDecoderFactory.mo72245b(format), format) : new UnknownSubtitlesExtractor(format)};
    }

    /* JADX INFO: renamed from: i */
    private static MediaSource m70749i(MediaItem mediaItem, MediaSource mediaSource) {
        MediaItem.ClippingConfiguration clippingConfiguration = mediaItem.f73665h;
        if (clippingConfiguration.f73694b == 0 && clippingConfiguration.f73695c == Long.MIN_VALUE && !clippingConfiguration.f73697f) {
            return mediaSource;
        }
        long jM73960B0 = Util.m73960B0(mediaItem.f73665h.f73694b);
        long jM73960B1 = Util.m73960B0(mediaItem.f73665h.f73695c);
        MediaItem.ClippingConfiguration clippingConfiguration2 = mediaItem.f73665h;
        return new ClippingMediaSource(mediaSource, jM73960B0, jM73960B1, !clippingConfiguration2.f73698g, clippingConfiguration2.f73696d, clippingConfiguration2.f73697f);
    }

    /* JADX INFO: renamed from: j */
    private MediaSource m70750j(MediaItem mediaItem, MediaSource mediaSource) {
        Assertions.m73586e(mediaItem.f73661c);
        MediaItem.AdsConfiguration adsConfiguration = mediaItem.f73661c.f73761f;
        if (adsConfiguration == null) {
            return mediaSource;
        }
        AdsLoader.Provider provider = this.f76978d;
        AdViewProvider adViewProvider = this.f76979e;
        if (provider == null || adViewProvider == null) {
            Log.m73742i("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return mediaSource;
        }
        AdsLoader adsLoaderM71078a = provider.m71078a(adsConfiguration);
        if (adsLoaderM71078a == null) {
            Log.m73742i("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return mediaSource;
        }
        DataSpec dataSpec = new DataSpec(adsConfiguration.f73670b);
        Object obj = adsConfiguration.f73671c;
        return new AdsMediaSource(mediaSource, dataSpec, obj != null ? obj : ImmutableList.m80196C(mediaItem.f73660b, mediaItem.f73661c.f73758b, adsConfiguration.f73670b), this, adsLoaderM71078a, adViewProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static MediaSource.Factory m70751k(Class cls) {
        try {
            return (MediaSource.Factory) cls.getConstructor(null).newInstance(null);
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static MediaSource.Factory m70752l(Class cls, DataSource.Factory factory) {
        try {
            return (MediaSource.Factory) cls.getConstructor(DataSource.Factory.class).newInstance(factory);
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.MediaSource.Factory
    /* JADX INFO: renamed from: d */
    public MediaSource mo70756d(MediaItem mediaItem) {
        Assertions.m73586e(mediaItem.f73661c);
        String scheme = mediaItem.f73661c.f73758b.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((MediaSource.Factory) Assertions.m73586e(this.f76977c)).mo70756d(mediaItem);
        }
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f73661c;
        int iM74047o0 = Util.m74047o0(localConfiguration.f73758b, localConfiguration.f73759c);
        MediaSource.Factory factoryM70772g = this.f76975a.m70772g(iM74047o0);
        Assertions.m73591j(factoryM70772g, "No suitable media source factory found for content type: " + iM74047o0);
        MediaItem.LiveConfiguration.Builder builderM67704b = mediaItem.f73663f.m67704b();
        if (mediaItem.f73663f.f73740b == C16907C.TIME_UNSET) {
            builderM67704b.m67715k(this.f76981g);
        }
        if (mediaItem.f73663f.f73743f == -3.4028235E38f) {
            builderM67704b.m67714j(this.f76984j);
        }
        if (mediaItem.f73663f.f73744g == -3.4028235E38f) {
            builderM67704b.m67712h(this.f76985k);
        }
        if (mediaItem.f73663f.f73741c == C16907C.TIME_UNSET) {
            builderM67704b.m67713i(this.f76982h);
        }
        if (mediaItem.f73663f.f73742d == C16907C.TIME_UNSET) {
            builderM67704b.m67711g(this.f76983i);
        }
        MediaItem.LiveConfiguration liveConfigurationM67710f = builderM67704b.m67710f();
        if (!liveConfigurationM67710f.equals(mediaItem.f73663f)) {
            mediaItem = mediaItem.m67649b().m67658d(liveConfigurationM67710f).m67655a();
        }
        MediaSource mediaSourceMo70756d = factoryM70772g.mo70756d(mediaItem);
        ImmutableList immutableList = ((MediaItem.LocalConfiguration) Util.m74036j(mediaItem.f73661c)).f73764i;
        if (!immutableList.isEmpty()) {
            MediaSource[] mediaSourceArr = new MediaSource[immutableList.size() + 1];
            mediaSourceArr[0] = mediaSourceMo70756d;
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                if (this.f76986l) {
                    final Format formatM67608G = new Format.Builder().m67634g0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73787c).m67625X(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73788d).m67636i0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73789f).m67632e0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73790g).m67624W(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73791h).m67622U(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73792i).m67608G();
                    ProgressiveMediaSource.Factory factory = new ProgressiveMediaSource.Factory(this.f76976b, new ExtractorsFactory() { // from class: com.google.android.exoplayer2.source.d
                        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
                        /* JADX INFO: renamed from: a */
                        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
                            return AbstractC9870e.m69457a(this, uri, map);
                        }

                        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
                        public final Extractor[] createExtractors() {
                            return DefaultMediaSourceFactory.m70748h(formatM67608G);
                        }
                    });
                    LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f76980f;
                    if (loadErrorHandlingPolicy != null) {
                        factory.mo70755c(loadErrorHandlingPolicy);
                    }
                    mediaSourceArr[i3 + 1] = factory.mo70756d(MediaItem.m67647d(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f73786b.toString()));
                } else {
                    SingleSampleMediaSource.Factory factory2 = new SingleSampleMediaSource.Factory(this.f76976b);
                    LoadErrorHandlingPolicy loadErrorHandlingPolicy2 = this.f76980f;
                    if (loadErrorHandlingPolicy2 != null) {
                        factory2.m71017b(loadErrorHandlingPolicy2);
                    }
                    mediaSourceArr[i3 + 1] = factory2.m71016a((MediaItem.SubtitleConfiguration) immutableList.get(i3), C16907C.TIME_UNSET);
                }
            }
            mediaSourceMo70756d = new MergingMediaSource(mediaSourceArr);
        }
        return m70750j(mediaItem, m70749i(mediaItem, mediaSourceMo70756d));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.Factory
    public int[] getSupportedTypes() {
        return this.f76975a.m70773h();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.Factory
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo70753a(CmcdConfiguration.Factory factory) {
        this.f76975a.m70774o((CmcdConfiguration.Factory) Assertions.m73586e(factory));
        return this;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.Factory
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
        this.f76975a.m70775p((DrmSessionManagerProvider) Assertions.m73587f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.Factory
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        this.f76980f = (LoadErrorHandlingPolicy) Assertions.m73587f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f76975a.m70776q(loadErrorHandlingPolicy);
        return this;
    }
}
