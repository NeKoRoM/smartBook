package com.google.android.exoplayer2.source.chunk;

import android.media.MediaParser;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.source.AbstractC2951j;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
@Deprecated
public final class MediaParserChunkExtractor implements ChunkExtractor {

    /* JADX INFO: renamed from: k */
    public static final ChunkExtractor.Factory f77492k = new ChunkExtractor.Factory() { // from class: com.google.android.exoplayer2.source.chunk.b
        @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
        /* JADX INFO: renamed from: a */
        public final ChunkExtractor mo71182a(int i3, Format format, boolean z2, List list, TrackOutput trackOutput, PlayerId playerId) {
            return MediaParserChunkExtractor.m71232j(i3, format, z2, list, trackOutput, playerId);
        }
    };

    /* JADX INFO: renamed from: b */
    private final OutputConsumerAdapterV30 f77493b;

    /* JADX INFO: renamed from: c */
    private final InputReaderAdapterV30 f77494c;

    /* JADX INFO: renamed from: d */
    private final MediaParser f77495d;

    /* JADX INFO: renamed from: f */
    private final TrackOutputProviderAdapter f77496f;

    /* JADX INFO: renamed from: g */
    private final DummyTrackOutput f77497g;

    /* JADX INFO: renamed from: h */
    private long f77498h;

    /* JADX INFO: renamed from: i */
    private ChunkExtractor.TrackOutputProvider f77499i;

    /* JADX INFO: renamed from: j */
    private Format[] f77500j;

    /* JADX INFO: loaded from: classes5.dex */
    private class TrackOutputProviderAdapter implements ExtractorOutput {
        private TrackOutputProviderAdapter() {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* JADX INFO: renamed from: e */
        public void mo69328e(SeekMap seekMap) {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public void endTracks() {
            MediaParserChunkExtractor mediaParserChunkExtractor = MediaParserChunkExtractor.this;
            mediaParserChunkExtractor.f77500j = mediaParserChunkExtractor.f77493b.m71795h();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public TrackOutput track(int i3, int i4) {
            return MediaParserChunkExtractor.this.f77499i != null ? MediaParserChunkExtractor.this.f77499i.track(i3, i4) : MediaParserChunkExtractor.this.f77497g;
        }
    }

    public MediaParserChunkExtractor(int i3, Format format, List list, PlayerId playerId) {
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30(format, i3, true);
        this.f77493b = outputConsumerAdapterV30;
        this.f77494c = new InputReaderAdapterV30();
        String str = MimeTypes.m73780q((String) Assertions.m73586e(format.f73596m)) ? "android.media.mediaparser.MatroskaParser" : "android.media.mediaparser.FragmentedMp4Parser";
        outputConsumerAdapterV30.m71800p(str);
        MediaParser mediaParserCreateByName = MediaParser.createByName(str, outputConsumerAdapterV30);
        this.f77495d = mediaParserCreateByName;
        Boolean bool = Boolean.TRUE;
        mediaParserCreateByName.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.includeSupplementalData", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.exposeDummySeekMap", bool);
        mediaParserCreateByName.setParameter("android.media.mediaParser.exposeChunkIndexAsMediaFormat", bool);
        mediaParserCreateByName.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", bool);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            arrayList.add(MediaParserUtil.m71779b((Format) list.get(i4)));
        }
        this.f77495d.setParameter("android.media.mediaParser.exposeCaptionFormats", arrayList);
        if (Util.f80617a >= 31) {
            MediaParserUtil.m71778a(this.f77495d, playerId);
        }
        this.f77493b.m71798n(list);
        this.f77496f = new TrackOutputProviderAdapter();
        this.f77497g = new DummyTrackOutput();
        this.f77498h = C16907C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ ChunkExtractor m71232j(int i3, Format format, boolean z2, List list, TrackOutput trackOutput, PlayerId playerId) {
        if (MimeTypes.m73781r(format.f73596m)) {
            return null;
        }
        return new MediaParserChunkExtractor(i3, format, list, playerId);
    }

    /* JADX INFO: renamed from: k */
    private void m71233k() {
        MediaParser.SeekMap seekMapM71794d = this.f77493b.m71794d();
        long j3 = this.f77498h;
        if (j3 == C16907C.TIME_UNSET || seekMapM71794d == null) {
            return;
        }
        this.f77495d.seek(AbstractC2951j.m36366a(seekMapM71794d.getSeekPoints(j3).first));
        this.f77498h = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo71173a(ExtractorInput extractorInput) {
        m71233k();
        this.f77494c.m71777c(extractorInput, extractorInput.getLength());
        return this.f77495d.advance(this.f77494c);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo71174b(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j3, long j4) {
        this.f77499i = trackOutputProvider;
        this.f77493b.m71799o(j4);
        this.f77493b.m71797m(this.f77496f);
        this.f77498h = j3;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: c */
    public ChunkIndex mo71175c() {
        return this.f77493b.m71793c();
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: d */
    public Format[] mo71176d() {
        return this.f77500j;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    public void release() {
        this.f77495d.release();
    }
}
