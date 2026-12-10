package com.google.android.exoplayer2.source.chunk;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.AbstractC9871f;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {

    /* JADX INFO: renamed from: l */
    public static final ChunkExtractor.Factory f77421l = new ChunkExtractor.Factory() { // from class: com.google.android.exoplayer2.source.chunk.a
        @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
        /* JADX INFO: renamed from: a */
        public final ChunkExtractor mo71182a(int i3, Format format, boolean z2, List list, TrackOutput trackOutput, PlayerId playerId) {
            return BundledChunkExtractor.m71172g(i3, format, z2, list, trackOutput, playerId);
        }
    };

    /* JADX INFO: renamed from: m */
    private static final PositionHolder f77422m = new PositionHolder();

    /* JADX INFO: renamed from: b */
    private final Extractor f77423b;

    /* JADX INFO: renamed from: c */
    private final int f77424c;

    /* JADX INFO: renamed from: d */
    private final Format f77425d;

    /* JADX INFO: renamed from: f */
    private final SparseArray f77426f = new SparseArray();

    /* JADX INFO: renamed from: g */
    private boolean f77427g;

    /* JADX INFO: renamed from: h */
    private ChunkExtractor.TrackOutputProvider f77428h;

    /* JADX INFO: renamed from: i */
    private long f77429i;

    /* JADX INFO: renamed from: j */
    private SeekMap f77430j;

    /* JADX INFO: renamed from: k */
    private Format[] f77431k;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class BindingTrackOutput implements TrackOutput {

        /* JADX INFO: renamed from: a */
        private final int f77432a;

        /* JADX INFO: renamed from: b */
        private final int f77433b;

        /* JADX INFO: renamed from: c */
        private final Format f77434c;

        /* JADX INFO: renamed from: d */
        private final DummyTrackOutput f77435d = new DummyTrackOutput();

        /* JADX INFO: renamed from: e */
        public Format f77436e;

        /* JADX INFO: renamed from: f */
        private TrackOutput f77437f;

        /* JADX INFO: renamed from: g */
        private long f77438g;

        public BindingTrackOutput(int i3, int i4, Format format) {
            this.f77432a = i3;
            this.f77433b = i4;
            this.f77434c = format;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: a */
        public int mo69329a(DataReader dataReader, int i3, boolean z2, int i4) {
            return ((TrackOutput) Util.m74036j(this.f77437f)).mo69330b(dataReader, i3, z2);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: b */
        public /* synthetic */ int mo69330b(DataReader dataReader, int i3, boolean z2) {
            return AbstractC9871f.m69459a(this, dataReader, i3, z2);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo69331c(ParsableByteArray parsableByteArray, int i3) {
            AbstractC9871f.m69460b(this, parsableByteArray, i3);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: d */
        public void mo69332d(Format format) {
            Format format2 = this.f77434c;
            if (format2 != null) {
                format = format.m67575k(format2);
            }
            this.f77436e = format;
            ((TrackOutput) Util.m74036j(this.f77437f)).mo69332d(this.f77436e);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            long j4 = this.f77438g;
            if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
                this.f77437f = this.f77435d;
            }
            ((TrackOutput) Util.m74036j(this.f77437f)).mo69333e(j3, i3, i4, i5, cryptoData);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4) {
            ((TrackOutput) Util.m74036j(this.f77437f)).mo69331c(parsableByteArray, i3);
        }

        /* JADX INFO: renamed from: g */
        public void m71177g(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3) {
            if (trackOutputProvider == null) {
                this.f77437f = this.f77435d;
                return;
            }
            this.f77438g = j3;
            TrackOutput trackOutputTrack = trackOutputProvider.track(this.f77432a, this.f77433b);
            this.f77437f = trackOutputTrack;
            Format format = this.f77436e;
            if (format != null) {
                trackOutputTrack.mo69332d(format);
            }
        }
    }

    public BundledChunkExtractor(Extractor extractor, int i3, Format format) {
        this.f77423b = extractor;
        this.f77424c = i3;
        this.f77425d = format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ChunkExtractor m71172g(int i3, Format format, boolean z2, List list, TrackOutput trackOutput, PlayerId playerId) {
        Extractor fragmentedMp4Extractor;
        String str = format.f73596m;
        if (MimeTypes.m73781r(str)) {
            return null;
        }
        if (MimeTypes.m73780q(str)) {
            fragmentedMp4Extractor = new MatroskaExtractor(1);
        } else {
            fragmentedMp4Extractor = new FragmentedMp4Extractor(z2 ? 4 : 0, null, null, list, trackOutput);
        }
        return new BundledChunkExtractor(fragmentedMp4Extractor, i3, format);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo71173a(ExtractorInput extractorInput) {
        int iMo69337e = this.f77423b.mo69337e(extractorInput, f77422m);
        Assertions.m73588g(iMo69337e != 1);
        return iMo69337e == 0;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo71174b(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3, long j4) {
        this.f77428h = trackOutputProvider;
        this.f77429i = j4;
        if (!this.f77427g) {
            this.f77423b.mo69335c(this);
            if (j3 != C16907C.TIME_UNSET) {
                this.f77423b.seek(0L, j3);
            }
            this.f77427g = true;
            return;
        }
        Extractor extractor = this.f77423b;
        if (j3 == C16907C.TIME_UNSET) {
            j3 = 0;
        }
        extractor.seek(0L, j3);
        for (int i3 = 0; i3 < this.f77426f.size(); i3++) {
            ((BindingTrackOutput) this.f77426f.valueAt(i3)).m71177g(trackOutputProvider, j4);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: c */
    public ChunkIndex mo71175c() {
        SeekMap seekMap = this.f77430j;
        if (seekMap instanceof ChunkIndex) {
            return (ChunkIndex) seekMap;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: d */
    public Format[] mo71176d() {
        return this.f77431k;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* JADX INFO: renamed from: e */
    public void mo69328e(SeekMap seekMap) {
        this.f77430j = seekMap;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        Format[] formatArr = new Format[this.f77426f.size()];
        for (int i3 = 0; i3 < this.f77426f.size(); i3++) {
            formatArr[i3] = (Format) Assertions.m73590i(((BindingTrackOutput) this.f77426f.valueAt(i3)).f77436e);
        }
        this.f77431k = formatArr;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    public void release() {
        this.f77423b.release();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        BindingTrackOutput bindingTrackOutput = (BindingTrackOutput) this.f77426f.get(i3);
        if (bindingTrackOutput == null) {
            Assertions.m73588g(this.f77431k == null);
            bindingTrackOutput = new BindingTrackOutput(i3, i4, i4 == this.f77424c ? this.f77425d : null);
            bindingTrackOutput.m71177g(this.f77428h, this.f77429i);
            this.f77426f.put(i3, bindingTrackOutput);
        }
        return bindingTrackOutput;
    }
}
