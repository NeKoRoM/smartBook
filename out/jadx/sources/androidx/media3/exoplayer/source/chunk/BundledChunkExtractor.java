package androidx.media3.exoplayer.source.chunk;

import android.util.SparseArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3087g;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {

    /* JADX INFO: renamed from: l */
    public static final Factory f42984l = new Factory();

    /* JADX INFO: renamed from: m */
    private static final PositionHolder f42985m = new PositionHolder();

    /* JADX INFO: renamed from: b */
    private final Extractor f42986b;

    /* JADX INFO: renamed from: c */
    private final int f42987c;

    /* JADX INFO: renamed from: d */
    private final Format f42988d;

    /* JADX INFO: renamed from: f */
    private final SparseArray f42989f;

    /* JADX INFO: renamed from: g */
    private boolean f42990g;

    /* JADX INFO: renamed from: h */
    private ChunkExtractor.TrackOutputProvider f42991h;

    /* JADX INFO: renamed from: i */
    private long f42992i;

    /* JADX INFO: renamed from: j */
    private SeekMap f42993j;

    /* JADX INFO: renamed from: k */
    private Format[] f42994k;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class BindingTrackOutput implements TrackOutput {

        /* JADX INFO: renamed from: a */
        private final int f42995a;

        /* JADX INFO: renamed from: b */
        private final int f42996b;

        /* JADX INFO: renamed from: c */
        private final Format f42997c;

        /* JADX INFO: renamed from: d */
        private final DummyTrackOutput f42998d = new DummyTrackOutput();

        /* JADX INFO: renamed from: e */
        public Format f42999e;

        /* JADX INFO: renamed from: f */
        private TrackOutput f43000f;

        /* JADX INFO: renamed from: g */
        private long f43001g;

        public BindingTrackOutput(int i3, int i4, Format format) {
            this.f42995a = i3;
            this.f42996b = i4;
            this.f42997c = format;
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: a */
        public void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4) {
            ((TrackOutput) Util.m32999i(this.f43000f)).mo35221b(parsableByteArray, i3);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo35221b(ParsableByteArray parsableByteArray, int i3) {
            AbstractC3087g.m37446b(this, parsableByteArray, i3);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: c */
        public int mo35222c(DataReader dataReader, int i3, boolean z2, int i4) {
            return ((TrackOutput) Util.m32999i(this.f43000f)).mo35224e(dataReader, i3, z2);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: d */
        public void mo35223d(Format format) {
            Format format2 = this.f42997c;
            if (format2 != null) {
                format = format.m31848k(format2);
            }
            this.f42999e = format;
            ((TrackOutput) Util.m32999i(this.f43000f)).mo35223d(this.f42999e);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public /* synthetic */ int mo35224e(DataReader dataReader, int i3, boolean z2) {
            return AbstractC3087g.m37445a(this, dataReader, i3, z2);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo35225f(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            long j4 = this.f43001g;
            if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
                this.f43000f = this.f42998d;
            }
            ((TrackOutput) Util.m32999i(this.f43000f)).mo35225f(j3, i3, i4, i5, cryptoData);
        }

        /* JADX INFO: renamed from: g */
        public void m36324g(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3) {
            if (trackOutputProvider == null) {
                this.f43000f = this.f42998d;
                return;
            }
            this.f43001g = j3;
            TrackOutput trackOutputTrack = trackOutputProvider.track(this.f42995a, this.f42996b);
            this.f43000f = trackOutputTrack;
            Format format = this.f42999e;
            if (format != null) {
                trackOutputTrack.mo35223d(format);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Factory implements ChunkExtractor.Factory {
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo36322a(ExtractorInput extractorInput) {
        int iMo35243c = this.f42986b.mo35243c(extractorInput, f42985m);
        Assertions.m32646g(iMo35243c != 1);
        return iMo35243c == 0;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo36323b(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3, long j4) {
        this.f42991h = trackOutputProvider;
        this.f42992i = j4;
        if (!this.f42990g) {
            this.f42986b.mo35245e(this);
            if (j3 != C16907C.TIME_UNSET) {
                this.f42986b.seek(0L, j3);
            }
            this.f42990g = true;
            return;
        }
        Extractor extractor = this.f42986b;
        if (j3 == C16907C.TIME_UNSET) {
            j3 = 0;
        }
        extractor.seek(0L, j3);
        for (int i3 = 0; i3 < this.f42989f.size(); i3++) {
            ((BindingTrackOutput) this.f42989f.valueAt(i3)).m36324g(trackOutputProvider, j4);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: c */
    public void mo35208c(SeekMap seekMap) {
        this.f42993j = seekMap;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        Format[] formatArr = new Format[this.f42989f.size()];
        for (int i3 = 0; i3 < this.f42989f.size(); i3++) {
            formatArr[i3] = (Format) Assertions.m32648i(((BindingTrackOutput) this.f42989f.valueAt(i3)).f42999e);
        }
        this.f42994k = formatArr;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        BindingTrackOutput bindingTrackOutput = (BindingTrackOutput) this.f42989f.get(i3);
        if (bindingTrackOutput == null) {
            Assertions.m32646g(this.f42994k == null);
            bindingTrackOutput = new BindingTrackOutput(i3, i4, i4 == this.f42987c ? this.f42988d : null);
            bindingTrackOutput.m36324g(this.f42991h, this.f42992i);
            this.f42989f.put(i3, bindingTrackOutput);
        }
        return bindingTrackOutput;
    }
}
