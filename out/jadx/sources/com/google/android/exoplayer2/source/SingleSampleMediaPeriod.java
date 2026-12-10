package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback<SourceLoadable> {

    /* JADX INFO: renamed from: b */
    private final DataSpec f77255b;

    /* JADX INFO: renamed from: c */
    private final DataSource.Factory f77256c;

    /* JADX INFO: renamed from: d */
    private final TransferListener f77257d;

    /* JADX INFO: renamed from: f */
    private final LoadErrorHandlingPolicy f77258f;

    /* JADX INFO: renamed from: g */
    private final MediaSourceEventListener.EventDispatcher f77259g;

    /* JADX INFO: renamed from: h */
    private final TrackGroupArray f77260h;

    /* JADX INFO: renamed from: j */
    private final long f77262j;

    /* JADX INFO: renamed from: l */
    final Format f77264l;

    /* JADX INFO: renamed from: m */
    final boolean f77265m;

    /* JADX INFO: renamed from: n */
    boolean f77266n;

    /* JADX INFO: renamed from: o */
    byte[] f77267o;

    /* JADX INFO: renamed from: p */
    int f77268p;

    /* JADX INFO: renamed from: i */
    private final ArrayList f77261i = new ArrayList();

    /* JADX INFO: renamed from: k */
    final Loader f77263k = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: loaded from: classes2.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private int f77269b;

        /* JADX INFO: renamed from: c */
        private boolean f77270c;

        private SampleStreamImpl() {
        }

        /* JADX INFO: renamed from: b */
        private void m71012b() {
            if (this.f77270c) {
                return;
            }
            SingleSampleMediaPeriod.this.f77259g.m70828h(MimeTypes.m73774k(SingleSampleMediaPeriod.this.f77264l.f73597n), SingleSampleMediaPeriod.this.f77264l, 0, null, 0L);
            this.f77270c = true;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            m71012b();
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            boolean z2 = singleSampleMediaPeriod.f77266n;
            if (z2 && singleSampleMediaPeriod.f77267o == null) {
                this.f77269b = 2;
            }
            int i4 = this.f77269b;
            if (i4 == 2) {
                decoderInputBuffer.m69042a(4);
                return -4;
            }
            if ((i3 & 2) != 0 || i4 == 0) {
                formatHolder.f73643b = singleSampleMediaPeriod.f77264l;
                this.f77269b = 1;
                return -5;
            }
            if (!z2) {
                return -3;
            }
            Assertions.m73586e(singleSampleMediaPeriod.f77267o);
            decoderInputBuffer.m69042a(1);
            decoderInputBuffer.f75034h = 0L;
            if ((i3 & 4) == 0) {
                decoderInputBuffer.m69062n(SingleSampleMediaPeriod.this.f77268p);
                ByteBuffer byteBuffer = decoderInputBuffer.f75032f;
                SingleSampleMediaPeriod singleSampleMediaPeriod2 = SingleSampleMediaPeriod.this;
                byteBuffer.put(singleSampleMediaPeriod2.f77267o, 0, singleSampleMediaPeriod2.f77268p);
            }
            if ((i3 & 1) == 0) {
                this.f77269b = 2;
            }
            return -4;
        }

        /* JADX INFO: renamed from: c */
        public void m71013c() {
            if (this.f77269b == 2) {
                this.f77269b = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return SingleSampleMediaPeriod.this.f77266n;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws IOException {
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            if (singleSampleMediaPeriod.f77265m) {
                return;
            }
            singleSampleMediaPeriod.f77263k.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            m71012b();
            if (j3 <= 0 || this.f77269b == 2) {
                return 0;
            }
            this.f77269b = 2;
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class SourceLoadable implements Loader.Loadable {

        /* JADX INFO: renamed from: a */
        public final long f77272a = LoadEventInfo.m70782a();

        /* JADX INFO: renamed from: b */
        public final DataSpec f77273b;

        /* JADX INFO: renamed from: c */
        private final StatsDataSource f77274c;

        /* JADX INFO: renamed from: d */
        private byte[] f77275d;

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.f77273b = dataSpec;
            this.f77274c = new StatsDataSource(dataSource);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() {
            this.f77274c.m73402k();
            try {
                this.f77274c.mo70779b(this.f77273b);
                int i3 = 0;
                while (i3 != -1) {
                    int iM73399g = (int) this.f77274c.m73399g();
                    byte[] bArr = this.f77275d;
                    if (bArr == null) {
                        this.f77275d = new byte[1024];
                    } else if (iM73399g == bArr.length) {
                        this.f77275d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    StatsDataSource statsDataSource = this.f77274c;
                    byte[] bArr2 = this.f77275d;
                    i3 = statsDataSource.read(bArr2, iM73399g, bArr2.length - iM73399g);
                }
            } finally {
                DataSourceUtil.m73287a(this.f77274c);
            }
        }
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z2) {
        this.f77255b = dataSpec;
        this.f77256c = factory;
        this.f77257d = transferListener;
        this.f77264l = format;
        this.f77262j = j3;
        this.f77258f = loadErrorHandlingPolicy;
        this.f77259g = eventDispatcher;
        this.f77265m = z2;
        this.f77260h = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo70894F(SourceLoadable sourceLoadable, long j3, long j4, boolean z2) {
        StatsDataSource statsDataSource = sourceLoadable.f77274c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f77272a, sourceLoadable.f77273b, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, statsDataSource.m73399g());
        this.f77258f.mo73340a(sourceLoadable.f77272a);
        this.f77259g.m70831q(loadEventInfo, 1, -1, null, 0, null, 0L, this.f77262j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        if (this.f77266n || this.f77263k.m73366i() || this.f77263k.m73365h()) {
            return false;
        }
        DataSource dataSourceCreateDataSource = this.f77256c.createDataSource();
        TransferListener transferListener = this.f77257d;
        if (transferListener != null) {
            dataSourceCreateDataSource.mo70780d(transferListener);
        }
        SourceLoadable sourceLoadable = new SourceLoadable(this.f77255b, dataSourceCreateDataSource);
        this.f77259g.m70840z(new LoadEventInfo(sourceLoadable.f77272a, this.f77255b, this.f77263k.m73370m(sourceLoadable, this, this.f77258f.mo73341b(1))), 1, -1, this.f77264l, 0, null, 0L, this.f77262j);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                this.f77261i.remove(sampleStream);
                sampleStreamArr[i3] = null;
            }
            if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
                this.f77261i.add(sampleStreamImpl);
                sampleStreamArr[i3] = sampleStreamImpl;
                zArr2[i3] = true;
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo70895I(SourceLoadable sourceLoadable, long j3, long j4) {
        this.f77268p = (int) sourceLoadable.f77274c.m73399g();
        this.f77267o = (byte[]) Assertions.m73586e(sourceLoadable.f77275d);
        this.f77266n = true;
        StatsDataSource statsDataSource = sourceLoadable.f77274c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f77272a, sourceLoadable.f77273b, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, this.f77268p);
        this.f77258f.mo73340a(sourceLoadable.f77272a);
        this.f77259g.m70834t(loadEventInfo, 1, -1, this.f77264l, 0, null, 0L, this.f77262j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        callback.mo67545g(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(SourceLoadable sourceLoadable, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM73362g;
        StatsDataSource statsDataSource = sourceLoadable.f77274c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f77272a, sourceLoadable.f77273b, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, statsDataSource.m73399g());
        long jMo73342c = this.f77258f.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.f77264l, 0, null, 0L, Util.m74032h1(this.f77262j)), iOException, i3));
        boolean z2 = jMo73342c == C16907C.TIME_UNSET || i3 >= this.f77258f.mo73341b(1);
        if (this.f77265m && z2) {
            Log.m73743j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f77266n = true;
            loadErrorActionM73362g = Loader.f80150f;
        } else {
            loadErrorActionM73362g = jMo73342c != C16907C.TIME_UNSET ? Loader.m73362g(false, jMo73342c) : Loader.f80151g;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionM73362g;
        boolean zM73373c = loadErrorAction.m73373c();
        this.f77259g.m70836v(loadEventInfo, 1, -1, this.f77264l, 0, null, 0L, this.f77262j, iOException, !zM73373c);
        if (!zM73373c) {
            this.f77258f.mo73340a(sourceLoadable.f77272a);
        }
        return loadErrorAction;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f77266n ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return (this.f77266n || this.f77263k.m73366i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f77260h;
    }

    /* JADX INFO: renamed from: h */
    public void m71011h() {
        this.f77263k.m73368k();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77263k.m73366i();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        for (int i3 = 0; i3 < this.f77261i.size(); i3++) {
            ((SampleStreamImpl) this.f77261i.get(i3)).m71013c();
        }
        return j3;
    }
}
