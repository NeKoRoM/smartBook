package androidx.media3.exoplayer.source;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleExtractor;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultMediaSourceFactory implements MediaSourceFactory {

    /* JADX INFO: renamed from: a */
    private final DelegateFactoryLoader f42573a;

    /* JADX INFO: renamed from: b */
    private DataSource.Factory f42574b;

    /* JADX INFO: renamed from: c */
    private MediaSource.Factory f42575c;

    /* JADX INFO: renamed from: d */
    private AdsLoader.Provider f42576d;

    /* JADX INFO: renamed from: e */
    private AdViewProvider f42577e;

    /* JADX INFO: renamed from: f */
    private LoadErrorHandlingPolicy f42578f;

    /* JADX INFO: renamed from: g */
    private long f42579g;

    /* JADX INFO: renamed from: h */
    private long f42580h;

    /* JADX INFO: renamed from: i */
    private long f42581i;

    /* JADX INFO: renamed from: j */
    private float f42582j;

    /* JADX INFO: renamed from: k */
    private float f42583k;

    /* JADX INFO: renamed from: l */
    private boolean f42584l;

    /* JADX INFO: loaded from: classes4.dex */
    @UnstableApi
    @Deprecated
    public interface AdsLoaderProvider extends AdsLoader.Provider {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    static final class DelegateFactoryLoader {

        /* JADX INFO: renamed from: a */
        private final ExtractorsFactory f42585a;

        /* JADX INFO: renamed from: b */
        private final Map f42586b = new HashMap();

        /* JADX INFO: renamed from: c */
        private final Set f42587c = new HashSet();

        /* JADX INFO: renamed from: d */
        private final Map f42588d = new HashMap();

        /* JADX INFO: renamed from: e */
        private DataSource.Factory f42589e;

        /* JADX INFO: renamed from: f */
        private CmcdConfiguration.Factory f42590f;

        /* JADX INFO: renamed from: g */
        private DrmSessionManagerProvider f42591g;

        /* JADX INFO: renamed from: h */
        private LoadErrorHandlingPolicy f42592h;

        public DelegateFactoryLoader(ExtractorsFactory extractorsFactory) {
            this.f42585a = extractorsFactory;
        }

        /* JADX INFO: renamed from: f */
        private void m35962f() {
            m35968n(0);
            m35968n(1);
            m35968n(2);
            m35968n(3);
            m35968n(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public /* synthetic */ MediaSource.Factory m35967m(DataSource.Factory factory) {
            return new ProgressiveMediaSource.Factory(factory, this.f42585a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0084  */
        /* JADX INFO: renamed from: n */
        private Supplier m35968n(int i3) {
            Supplier supplier;
            Supplier supplier2;
            if (this.f42586b.containsKey(Integer.valueOf(i3))) {
                return (Supplier) this.f42586b.get(Integer.valueOf(i3));
            }
            final DataSource.Factory factory = (DataSource.Factory) Assertions.m32644e(this.f42589e);
            Supplier supplier3 = null;
            try {
                if (i3 == 0) {
                    final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                    supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.e
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return DefaultMediaSourceFactory.m35948g(clsAsSubclass, factory);
                        }
                    };
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                                supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.h
                                    @Override // com.google.common.base.Supplier
                                    public final Object get() {
                                        return DefaultMediaSourceFactory.m35947f(clsAsSubclass2);
                                    }
                                };
                            } else if (i3 == 4) {
                                supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.i
                                    @Override // com.google.common.base.Supplier
                                    public final Object get() {
                                        return this.f43075b.m35967m(factory);
                                    }
                                };
                            }
                            supplier3 = supplier2;
                        } else {
                            final Class clsAsSubclass3 = HlsMediaSource.Factory.class.asSubclass(MediaSource.Factory.class);
                            supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.g
                                @Override // com.google.common.base.Supplier
                                public final Object get() {
                                    return DefaultMediaSourceFactory.m35948g(clsAsSubclass3, factory);
                                }
                            };
                        }
                        this.f42586b.put(Integer.valueOf(i3), supplier3);
                        if (supplier3 != null) {
                            this.f42587c.add(Integer.valueOf(i3));
                        }
                        return supplier3;
                    }
                    final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                    supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.f
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return DefaultMediaSourceFactory.m35948g(clsAsSubclass4, factory);
                        }
                    };
                }
                supplier3 = supplier;
            } catch (ClassNotFoundException unused) {
            }
            this.f42586b.put(Integer.valueOf(i3), supplier3);
            if (supplier3 != null) {
                this.f42587c.add(Integer.valueOf(i3));
            }
            return supplier3;
        }

        /* JADX INFO: renamed from: g */
        public MediaSource.Factory m35969g(int i3) {
            MediaSource.Factory factory = (MediaSource.Factory) this.f42588d.get(Integer.valueOf(i3));
            if (factory != null) {
                return factory;
            }
            Supplier supplierM35968n = m35968n(i3);
            if (supplierM35968n == null) {
                return null;
            }
            MediaSource.Factory factory2 = (MediaSource.Factory) supplierM35968n.get();
            CmcdConfiguration.Factory factory3 = this.f42590f;
            if (factory3 != null) {
                factory2.mo35153c(factory3);
            }
            DrmSessionManagerProvider drmSessionManagerProvider = this.f42591g;
            if (drmSessionManagerProvider != null) {
                factory2.mo35151a(drmSessionManagerProvider);
            }
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f42592h;
            if (loadErrorHandlingPolicy != null) {
                factory2.mo35152b(loadErrorHandlingPolicy);
            }
            this.f42588d.put(Integer.valueOf(i3), factory2);
            return factory2;
        }

        /* JADX INFO: renamed from: h */
        public int[] m35970h() {
            m35962f();
            return Ints.m81720n(this.f42587c);
        }

        /* JADX INFO: renamed from: o */
        public void m35971o(CmcdConfiguration.Factory factory) {
            this.f42590f = factory;
            Iterator it = this.f42588d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo35153c(factory);
            }
        }

        /* JADX INFO: renamed from: p */
        public void m35972p(DataSource.Factory factory) {
            if (factory != this.f42589e) {
                this.f42589e = factory;
                this.f42586b.clear();
                this.f42588d.clear();
            }
        }

        /* JADX INFO: renamed from: q */
        public void m35973q(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f42591g = drmSessionManagerProvider;
            Iterator it = this.f42588d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo35151a(drmSessionManagerProvider);
            }
        }

        /* JADX INFO: renamed from: r */
        public void m35974r(int i3) {
            ExtractorsFactory extractorsFactory = this.f42585a;
            if (extractorsFactory instanceof DefaultExtractorsFactory) {
                ((DefaultExtractorsFactory) extractorsFactory).m37243g(i3);
            }
        }

        /* JADX INFO: renamed from: s */
        public void m35975s(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f42592h = loadErrorHandlingPolicy;
            Iterator it = this.f42588d.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo35152b(loadErrorHandlingPolicy);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class UnknownSubtitlesExtractor implements Extractor {

        /* JADX INFO: renamed from: a */
        private final Format f42593a;

        public UnknownSubtitlesExtractor(Format format) {
            this.f42593a = format;
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: b */
        public /* synthetic */ Extractor mo35242b() {
            return AbstractC3080d.m37406a(this);
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: c */
        public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
            return extractorInput.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: d */
        public boolean mo35244d(ExtractorInput extractorInput) {
            return true;
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: e */
        public void mo35245e(ExtractorOutput extractorOutput) {
            TrackOutput trackOutputTrack = extractorOutput.track(0, 3);
            extractorOutput.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
            extractorOutput.endTracks();
            trackOutputTrack.mo35223d(this.f42593a.m31843b().m31909i0("text/x-unknown").m31886L(this.f42593a.f38947n).m31882H());
        }

        @Override // androidx.media3.extractor.Extractor
        public void release() {
        }

        @Override // androidx.media3.extractor.Extractor
        public void seek(long j3, long j4) {
        }
    }

    public DefaultMediaSourceFactory(Context context, ExtractorsFactory extractorsFactory) {
        this(new DefaultDataSource.Factory(context), extractorsFactory);
    }

    public DefaultMediaSourceFactory(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
        this.f42574b = factory;
        DelegateFactoryLoader delegateFactoryLoader = new DelegateFactoryLoader(extractorsFactory);
        this.f42573a = delegateFactoryLoader;
        delegateFactoryLoader.m35972p(factory);
        this.f42579g = C16907C.TIME_UNSET;
        this.f42580h = C16907C.TIME_UNSET;
        this.f42581i = C16907C.TIME_UNSET;
        this.f42582j = -3.4028235E38f;
        this.f42583k = -3.4028235E38f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ MediaSource.Factory m35947f(Class cls) {
        return m35952k(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ MediaSource.Factory m35948g(Class cls, DataSource.Factory factory) {
        return m35953l(cls, factory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Extractor[] m35949h(DefaultSubtitleParserFactory defaultSubtitleParserFactory, Format format) {
        return new Extractor[]{defaultSubtitleParserFactory.mo37894a(format) ? new SubtitleExtractor(defaultSubtitleParserFactory.mo37896c(format), format) : new UnknownSubtitlesExtractor(format)};
    }

    /* JADX INFO: renamed from: i */
    private static MediaSource m35950i(MediaItem mediaItem, MediaSource mediaSource) {
        MediaItem.ClippingConfiguration clippingConfiguration = mediaItem.f39031h;
        if (clippingConfiguration.f39061b == 0 && clippingConfiguration.f39062c == Long.MIN_VALUE && !clippingConfiguration.f39064f) {
            return mediaSource;
        }
        long jM32936G0 = Util.m32936G0(mediaItem.f39031h.f39061b);
        long jM32936G1 = Util.m32936G0(mediaItem.f39031h.f39062c);
        MediaItem.ClippingConfiguration clippingConfiguration2 = mediaItem.f39031h;
        return new ClippingMediaSource(mediaSource, jM32936G0, jM32936G1, !clippingConfiguration2.f39065g, clippingConfiguration2.f39063d, clippingConfiguration2.f39064f);
    }

    /* JADX INFO: renamed from: j */
    private MediaSource m35951j(MediaItem mediaItem, MediaSource mediaSource) {
        Assertions.m32644e(mediaItem.f39027c);
        MediaItem.AdsConfiguration adsConfiguration = mediaItem.f39027c.f39129f;
        if (adsConfiguration == null) {
            return mediaSource;
        }
        AdsLoader.Provider provider = this.f42576d;
        AdViewProvider adViewProvider = this.f42577e;
        if (provider == null || adViewProvider == null) {
            Log.m32767i("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return mediaSource;
        }
        AdsLoader adsLoaderM36229a = provider.m36229a(adsConfiguration);
        if (adsLoaderM36229a == null) {
            Log.m32767i("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return mediaSource;
        }
        DataSpec dataSpec = new DataSpec(adsConfiguration.f39036b);
        Object obj = adsConfiguration.f39037c;
        return new AdsMediaSource(mediaSource, dataSpec, obj != null ? obj : ImmutableList.m80196C(mediaItem.f39026b, mediaItem.f39027c.f39126b, adsConfiguration.f39036b), this, adsLoaderM36229a, adViewProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static MediaSource.Factory m35952k(Class cls) {
        try {
            return (MediaSource.Factory) cls.getConstructor(null).newInstance(null);
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static MediaSource.Factory m35953l(Class cls, DataSource.Factory factory) {
        try {
            return (MediaSource.Factory) cls.getConstructor(DataSource.Factory.class).newInstance(factory);
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: d */
    public MediaSource mo35154d(MediaItem mediaItem) {
        Assertions.m32644e(mediaItem.f39027c);
        String scheme = mediaItem.f39027c.f39126b.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((MediaSource.Factory) Assertions.m32644e(this.f42575c)).mo35154d(mediaItem);
        }
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f39027c;
        int iM33025r0 = Util.m33025r0(localConfiguration.f39126b, localConfiguration.f39127c);
        if (mediaItem.f39027c.f39135l != C16907C.TIME_UNSET) {
            this.f42573a.m35974r(1);
        }
        MediaSource.Factory factoryM35969g = this.f42573a.m35969g(iM33025r0);
        Assertions.m32649j(factoryM35969g, "No suitable media source factory found for content type: " + iM33025r0);
        MediaItem.LiveConfiguration.Builder builderM31984b = mediaItem.f39029f.m31984b();
        if (mediaItem.f39029f.f39107b == C16907C.TIME_UNSET) {
            builderM31984b.m31995k(this.f42579g);
        }
        if (mediaItem.f39029f.f39110f == -3.4028235E38f) {
            builderM31984b.m31994j(this.f42582j);
        }
        if (mediaItem.f39029f.f39111g == -3.4028235E38f) {
            builderM31984b.m31992h(this.f42583k);
        }
        if (mediaItem.f39029f.f39108c == C16907C.TIME_UNSET) {
            builderM31984b.m31993i(this.f42580h);
        }
        if (mediaItem.f39029f.f39109d == C16907C.TIME_UNSET) {
            builderM31984b.m31991g(this.f42581i);
        }
        MediaItem.LiveConfiguration liveConfigurationM31990f = builderM31984b.m31990f();
        if (!liveConfigurationM31990f.equals(mediaItem.f39029f)) {
            mediaItem = mediaItem.m31929b().m31938d(liveConfigurationM31990f).m31935a();
        }
        MediaSource mediaSourceMo35154d = factoryM35969g.mo35154d(mediaItem);
        ImmutableList immutableList = ((MediaItem.LocalConfiguration) Util.m32999i(mediaItem.f39027c)).f39132i;
        if (!immutableList.isEmpty()) {
            MediaSource[] mediaSourceArr = new MediaSource[immutableList.size() + 1];
            mediaSourceArr[0] = mediaSourceMo35154d;
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                if (this.f42584l) {
                    final Format formatM31882H = new Format.Builder().m31909i0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39156c).m31900Z(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39157d).m31911k0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39158f).m31907g0(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39159g).m31899Y(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39160h).m31897W(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39161i).m31882H();
                    final DefaultSubtitleParserFactory defaultSubtitleParserFactory = new DefaultSubtitleParserFactory();
                    ProgressiveMediaSource.Factory factory = new ProgressiveMediaSource.Factory(this.f42574b, new ExtractorsFactory() { // from class: androidx.media3.exoplayer.source.d
                        @Override // androidx.media3.extractor.ExtractorsFactory
                        /* JADX INFO: renamed from: a */
                        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
                            return AbstractC3082f.m37407a(this, uri, map);
                        }

                        @Override // androidx.media3.extractor.ExtractorsFactory
                        public final Extractor[] createExtractors() {
                            return DefaultMediaSourceFactory.m35949h(defaultSubtitleParserFactory, formatM31882H);
                        }
                    });
                    LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f42578f;
                    if (loadErrorHandlingPolicy != null) {
                        factory.mo35152b(loadErrorHandlingPolicy);
                    }
                    mediaSourceArr[i3 + 1] = factory.mo35154d(MediaItem.m31927e(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).f39155b.toString()));
                } else {
                    SingleSampleMediaSource.Factory factory2 = new SingleSampleMediaSource.Factory(this.f42574b);
                    LoadErrorHandlingPolicy loadErrorHandlingPolicy2 = this.f42578f;
                    if (loadErrorHandlingPolicy2 != null) {
                        factory2.m36205b(loadErrorHandlingPolicy2);
                    }
                    mediaSourceArr[i3 + 1] = factory2.m36204a((MediaItem.SubtitleConfiguration) immutableList.get(i3), C16907C.TIME_UNSET);
                }
            }
            mediaSourceMo35154d = new MergingMediaSource(mediaSourceArr);
        }
        return m35951j(mediaItem, m35950i(mediaItem, mediaSourceMo35154d));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public int[] getSupportedTypes() {
        return this.f42573a.m35970h();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo35153c(CmcdConfiguration.Factory factory) {
        this.f42573a.m35971o((CmcdConfiguration.Factory) Assertions.m32644e(factory));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo35151a(DrmSessionManagerProvider drmSessionManagerProvider) {
        this.f42573a.m35973q((DrmSessionManagerProvider) Assertions.m32645f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo35152b(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        this.f42578f = (LoadErrorHandlingPolicy) Assertions.m32645f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f42573a.m35975s(loadErrorHandlingPolicy);
        return this;
    }
}
