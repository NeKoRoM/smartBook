package androidx.media3.exoplayer.source.chunk;

import android.media.MediaParser;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.AbstractC2951j;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@UnstableApi
public final class MediaParserChunkExtractor implements ChunkExtractor {

    /* JADX INFO: renamed from: k */
    public static final ChunkExtractor.Factory f43052k = new ChunkExtractor.Factory() { // from class: androidx.media3.exoplayer.source.chunk.b
    };

    /* JADX INFO: renamed from: b */
    private final OutputConsumerAdapterV30 f43053b;

    /* JADX INFO: renamed from: c */
    private final InputReaderAdapterV30 f43054c;

    /* JADX INFO: renamed from: d */
    private final MediaParser f43055d;

    /* JADX INFO: renamed from: f */
    private final TrackOutputProviderAdapter f43056f;

    /* JADX INFO: renamed from: g */
    private final DummyTrackOutput f43057g;

    /* JADX INFO: renamed from: h */
    private long f43058h;

    /* JADX INFO: renamed from: i */
    private ChunkExtractor.TrackOutputProvider f43059i;

    /* JADX INFO: renamed from: j */
    private Format[] f43060j;

    /* JADX INFO: loaded from: classes14.dex */
    private class TrackOutputProviderAdapter implements ExtractorOutput {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MediaParserChunkExtractor f43061b;

        @Override // androidx.media3.extractor.ExtractorOutput
        /* JADX INFO: renamed from: c */
        public void mo35208c(SeekMap seekMap) {
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public void endTracks() {
            MediaParserChunkExtractor mediaParserChunkExtractor = this.f43061b;
            mediaParserChunkExtractor.f43060j = mediaParserChunkExtractor.f43053b.m36388g();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public TrackOutput track(int i3, int i4) {
            return this.f43061b.f43059i != null ? this.f43061b.f43059i.track(i3, i4) : this.f43061b.f43057g;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m36363g() {
        MediaParser.SeekMap seekMapM36387c = this.f43053b.m36387c();
        long j3 = this.f43058h;
        if (j3 == C16907C.TIME_UNSET || seekMapM36387c == null) {
            return;
        }
        this.f43055d.seek(AbstractC2951j.m36366a(seekMapM36387c.getSeekPoints(j3).first));
        this.f43058h = C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo36322a(ExtractorInput extractorInput) {
        m36363g();
        this.f43054c.m36371c(extractorInput, extractorInput.getLength());
        return this.f43055d.advance(this.f43054c);
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo36323b(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3, long j4) {
        this.f43059i = trackOutputProvider;
        this.f43053b.m36392n(j4);
        this.f43053b.m36390l(this.f43056f);
        this.f43058h = j3;
    }
}
