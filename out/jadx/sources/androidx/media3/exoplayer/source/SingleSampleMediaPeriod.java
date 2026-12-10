package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback<SourceLoadable> {

    /* JADX INFO: renamed from: b */
    private final DataSpec f42850b;

    /* JADX INFO: renamed from: c */
    private final DataSource.Factory f42851c;

    /* JADX INFO: renamed from: d */
    private final TransferListener f42852d;

    /* JADX INFO: renamed from: f */
    private final LoadErrorHandlingPolicy f42853f;

    /* JADX INFO: renamed from: g */
    private final MediaSourceEventListener.EventDispatcher f42854g;

    /* JADX INFO: renamed from: h */
    private final TrackGroupArray f42855h;

    /* JADX INFO: renamed from: j */
    private final long f42857j;

    /* JADX INFO: renamed from: l */
    final Format f42859l;

    /* JADX INFO: renamed from: m */
    final boolean f42860m;

    /* JADX INFO: renamed from: n */
    boolean f42861n;

    /* JADX INFO: renamed from: o */
    byte[] f42862o;

    /* JADX INFO: renamed from: p */
    int f42863p;

    /* JADX INFO: renamed from: i */
    private final ArrayList f42856i = new ArrayList();

    /* JADX INFO: renamed from: k */
    final Loader f42858k = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: loaded from: classes5.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private int f42864b;

        /* JADX INFO: renamed from: c */
        private boolean f42865c;

        private SampleStreamImpl() {
        }

        /* JADX INFO: renamed from: b */
        private void m36200b() {
            if (this.f42865c) {
                return;
            }
            SingleSampleMediaPeriod.this.f42854g.m36027h(MimeTypes.m32123k(SingleSampleMediaPeriod.this.f42859l.f38947n), SingleSampleMediaPeriod.this.f42859l, 0, null, 0L);
            this.f42865c = true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            m36200b();
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            boolean z2 = singleSampleMediaPeriod.f42861n;
            if (z2 && singleSampleMediaPeriod.f42862o == null) {
                this.f42864b = 2;
            }
            int i4 = this.f42864b;
            if (i4 == 2) {
                decoderInputBuffer.m33349a(4);
                return -4;
            }
            if ((i3 & 2) != 0 || i4 == 0) {
                formatHolder.f40669b = singleSampleMediaPeriod.f42859l;
                this.f42864b = 1;
                return -5;
            }
            if (!z2) {
                return -3;
            }
            Assertions.m32644e(singleSampleMediaPeriod.f42862o);
            decoderInputBuffer.m33349a(1);
            decoderInputBuffer.f40327h = 0L;
            if ((i3 & 4) == 0) {
                decoderInputBuffer.m33368n(SingleSampleMediaPeriod.this.f42863p);
                ByteBuffer byteBuffer = decoderInputBuffer.f40325f;
                SingleSampleMediaPeriod singleSampleMediaPeriod2 = SingleSampleMediaPeriod.this;
                byteBuffer.put(singleSampleMediaPeriod2.f42862o, 0, singleSampleMediaPeriod2.f42863p);
            }
            if ((i3 & 1) == 0) {
                this.f42864b = 2;
            }
            return -4;
        }

        /* JADX INFO: renamed from: c */
        public void m36201c() {
            if (this.f42864b == 2) {
                this.f42864b = 1;
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return SingleSampleMediaPeriod.this.f42861n;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() throws IOException {
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            if (singleSampleMediaPeriod.f42860m) {
                return;
            }
            singleSampleMediaPeriod.f42858k.m36784j();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            m36200b();
            if (j3 <= 0 || this.f42864b == 2) {
                return 0;
            }
            this.f42864b = 2;
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SourceLoadable implements Loader.Loadable {

        /* JADX INFO: renamed from: a */
        public final long f42867a = LoadEventInfo.m35979a();

        /* JADX INFO: renamed from: b */
        public final DataSpec f42868b;

        /* JADX INFO: renamed from: c */
        private final StatsDataSource f42869c;

        /* JADX INFO: renamed from: d */
        private byte[] f42870d;

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.f42868b = dataSpec;
            this.f42869c = new StatsDataSource(dataSource);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() {
            this.f42869c.m33190g();
            try {
                this.f42869c.mo33106b(this.f42868b);
                int i3 = 0;
                while (i3 != -1) {
                    int iM33187d = (int) this.f42869c.m33187d();
                    byte[] bArr = this.f42870d;
                    if (bArr == null) {
                        this.f42870d = new byte[1024];
                    } else if (iM33187d == bArr.length) {
                        this.f42870d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    StatsDataSource statsDataSource = this.f42869c;
                    byte[] bArr2 = this.f42870d;
                    i3 = statsDataSource.read(bArr2, iM33187d, bArr2.length - iM33187d);
                }
            } finally {
                DataSourceUtil.m33122a(this.f42869c);
            }
        }
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z2) {
        this.f42850b = dataSpec;
        this.f42851c = factory;
        this.f42852d = transferListener;
        this.f42859l = format;
        this.f42857j = j3;
        this.f42853f = loadErrorHandlingPolicy;
        this.f42854g = eventDispatcher;
        this.f42860m = z2;
        this.f42855h = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        if (this.f42861n || this.f42858k.m36783i() || this.f42858k.m36782h()) {
            return false;
        }
        DataSource dataSourceCreateDataSource = this.f42851c.createDataSource();
        TransferListener transferListener = this.f42852d;
        if (transferListener != null) {
            dataSourceCreateDataSource.mo33107c(transferListener);
        }
        SourceLoadable sourceLoadable = new SourceLoadable(this.f42850b, dataSourceCreateDataSource);
        this.f42854g.m36039z(new LoadEventInfo(sourceLoadable.f42867a, this.f42850b, this.f42858k.m36788n(sourceLoadable, this, this.f42853f.mo36770b(1))), 1, -1, this.f42859l, 0, null, 0L, this.f42857j);
        return true;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo35214m(SourceLoadable sourceLoadable, long j3, long j4, boolean z2) {
        StatsDataSource statsDataSource = sourceLoadable.f42869c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f42867a, sourceLoadable.f42868b, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, statsDataSource.m33187d());
        this.f42853f.mo36769a(sourceLoadable.f42867a);
        this.f42854g.m36030q(loadEventInfo, 1, -1, null, 0, null, 0L, this.f42857j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                this.f42856i.remove(sampleStream);
                sampleStreamArr[i3] = null;
            }
            if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
                this.f42856i.add(sampleStreamImpl);
                sampleStreamArr[i3] = sampleStreamImpl;
                zArr2[i3] = true;
            }
        }
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        callback.mo33808g(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo35215o(SourceLoadable sourceLoadable, long j3, long j4) {
        this.f42863p = (int) sourceLoadable.f42869c.m33187d();
        this.f42862o = (byte[]) Assertions.m32644e(sourceLoadable.f42870d);
        this.f42861n = true;
        StatsDataSource statsDataSource = sourceLoadable.f42869c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f42867a, sourceLoadable.f42868b, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, this.f42863p);
        this.f42853f.mo36769a(sourceLoadable.f42867a);
        this.f42854g.m36033t(loadEventInfo, 1, -1, this.f42859l, 0, null, 0L, this.f42857j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f42861n ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return (this.f42861n || this.f42858k.m36783i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f42855h;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo35212j(SourceLoadable sourceLoadable, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM36779g;
        StatsDataSource statsDataSource = sourceLoadable.f42869c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f42867a, sourceLoadable.f42868b, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, statsDataSource.m33187d());
        long jMo36772d = this.f42853f.mo36772d(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.f42859l, 0, null, 0L, Util.m33016n1(this.f42857j)), iOException, i3));
        boolean z2 = jMo36772d == C16907C.TIME_UNSET || i3 >= this.f42853f.mo36770b(1);
        if (this.f42860m && z2) {
            Log.m32768j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f42861n = true;
            loadErrorActionM36779g = Loader.f43485f;
        } else {
            loadErrorActionM36779g = jMo36772d != C16907C.TIME_UNSET ? Loader.m36779g(false, jMo36772d) : Loader.f43486g;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionM36779g;
        boolean zM36791c = loadErrorAction.m36791c();
        this.f42854g.m36035v(loadEventInfo, 1, -1, this.f42859l, 0, null, 0L, this.f42857j, iOException, !zM36791c);
        if (!zM36791c) {
            this.f42853f.mo36769a(sourceLoadable.f42867a);
        }
        return loadErrorAction;
    }

    /* JADX INFO: renamed from: i */
    public void m36199i() {
        this.f42858k.m36786l();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f42858k.m36783i();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        for (int i3 = 0; i3 < this.f42856i.size(); i3++) {
            ((SampleStreamImpl) this.f42856i.get(i3)).m36201c();
        }
        return j3;
    }
}
