package com.google.android.exoplayer2.source;

import android.media.MediaParser;
import android.net.Uri;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.source.AbstractC2951j;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
@Deprecated
public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: e */
    public static final ProgressiveMediaExtractor.Factory f77050e = new ProgressiveMediaExtractor.Factory() { // from class: com.google.android.exoplayer2.source.j
        @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
        /* JADX INFO: renamed from: a */
        public final ProgressiveMediaExtractor mo70860a(PlayerId playerId) {
            return new MediaParserExtractorAdapter(playerId);
        }
    };

    /* JADX INFO: renamed from: a */
    private final OutputConsumerAdapterV30 f77051a;

    /* JADX INFO: renamed from: b */
    private final InputReaderAdapterV30 f77052b;

    /* JADX INFO: renamed from: c */
    private final MediaParser f77053c;

    /* JADX INFO: renamed from: d */
    private String f77054d;

    public MediaParserExtractorAdapter(PlayerId playerId) {
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        this.f77051a = outputConsumerAdapterV30;
        this.f77052b = new InputReaderAdapterV30();
        MediaParser mediaParserCreate = MediaParser.create(outputConsumerAdapterV30, new String[0]);
        this.f77053c = mediaParserCreate;
        Boolean bool = Boolean.TRUE;
        mediaParserCreate.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.includeSupplementalData", bool);
        this.f77054d = "android.media.mediaparser.UNKNOWN";
        if (Util.f80617a >= 31) {
            MediaParserUtil.m71778a(mediaParserCreate, playerId);
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: a */
    public long mo70668a() {
        return this.f77052b.getPosition();
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: b */
    public void mo70669b() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.f77054d)) {
            this.f77051a.m71792a();
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: c */
    public int mo70670c(PositionHolder positionHolder) throws IOException {
        boolean zAdvance = this.f77053c.advance(this.f77052b);
        long jM71775a = this.f77052b.m71775a();
        positionHolder.f75315a = jM71775a;
        if (zAdvance) {
            return jM71775a != -1 ? 1 : 0;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: d */
    public void mo70671d(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput) throws IOException {
        this.f77051a.m71797m(extractorOutput);
        this.f77052b.m71777c(dataReader, j4);
        this.f77052b.m71776b(j3);
        String parserName = this.f77053c.getParserName();
        if ("android.media.mediaparser.UNKNOWN".equals(parserName)) {
            this.f77053c.advance(this.f77052b);
            String parserName2 = this.f77053c.getParserName();
            this.f77054d = parserName2;
            this.f77051a.m71800p(parserName2);
            return;
        }
        if (parserName.equals(this.f77054d)) {
            return;
        }
        String parserName3 = this.f77053c.getParserName();
        this.f77054d = parserName3;
        this.f77051a.m71800p(parserName3);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void release() {
        this.f77053c.release();
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void seek(long j3, long j4) {
        this.f77052b.m71776b(j3);
        Pair pairM71796i = this.f77051a.m71796i(j4);
        this.f77053c.seek(AbstractC2951j.m36366a(AbstractC2951j.m36366a(pairM71796i.second).position == j3 ? pairM71796i.second : pairM71796i.first));
    }
}
