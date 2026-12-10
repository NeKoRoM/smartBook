package androidx.media3.exoplayer.source;

import android.media.MediaParser;
import android.net.Uri;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.MediaParserUtil;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@UnstableApi
public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: e */
    public static final ProgressiveMediaExtractor.Factory f42648e = new ProgressiveMediaExtractor.Factory() { // from class: androidx.media3.exoplayer.source.m
        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        /* JADX INFO: renamed from: a */
        public final ProgressiveMediaExtractor mo36004a(PlayerId playerId) {
            return MediaParserExtractorAdapter.m36003f(playerId);
        }
    };

    /* JADX INFO: renamed from: a */
    private final OutputConsumerAdapterV30 f42649a;

    /* JADX INFO: renamed from: b */
    private final InputReaderAdapterV30 f42650b;

    /* JADX INFO: renamed from: c */
    private final MediaParser f42651c;

    /* JADX INFO: renamed from: d */
    private String f42652d;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Factory implements ProgressiveMediaExtractor.Factory {

        /* JADX INFO: renamed from: a */
        private static final Map f42653a = new HashMap();

        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaParserExtractorAdapter mo36004a(PlayerId playerId) {
            return new MediaParserExtractorAdapter(playerId, f42653a);
        }
    }

    private MediaParserExtractorAdapter(PlayerId playerId, Map map) {
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        this.f42649a = outputConsumerAdapterV30;
        this.f42650b = new InputReaderAdapterV30();
        MediaParser mediaParserCreate = MediaParser.create(outputConsumerAdapterV30, new String[0]);
        this.f42651c = mediaParserCreate;
        Boolean bool = Boolean.TRUE;
        mediaParserCreate.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.includeSupplementalData", bool);
        for (Map.Entry entry : map.entrySet()) {
            this.f42651c.setParameter((String) entry.getKey(), entry.getValue());
        }
        this.f42652d = "android.media.mediaparser.UNKNOWN";
        if (Util.f39943a >= 31) {
            MediaParserUtil.m36372a(this.f42651c, playerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ProgressiveMediaExtractor m36003f(PlayerId playerId) {
        return new MediaParserExtractorAdapter(playerId, ImmutableMap.m80234p());
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: a */
    public long mo35873a() {
        return this.f42650b.getPosition();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: b */
    public void mo35874b() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.f42652d)) {
            this.f42649a.m36386a();
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: c */
    public void mo35875c(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput) throws IOException {
        this.f42649a.m36390l(extractorOutput);
        this.f42650b.m36371c(dataReader, j4);
        this.f42650b.m36370b(j3);
        String parserName = this.f42651c.getParserName();
        if ("android.media.mediaparser.UNKNOWN".equals(parserName)) {
            this.f42651c.advance(this.f42650b);
            String parserName2 = this.f42651c.getParserName();
            this.f42652d = parserName2;
            this.f42649a.m36393o(parserName2);
            return;
        }
        if (parserName.equals(this.f42652d)) {
            return;
        }
        String parserName3 = this.f42651c.getParserName();
        this.f42652d = parserName3;
        this.f42649a.m36393o(parserName3);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: d */
    public int mo35876d(PositionHolder positionHolder) throws IOException {
        boolean zAdvance = this.f42651c.advance(this.f42650b);
        long jM36369a = this.f42650b.m36369a();
        positionHolder.f44084a = jM36369a;
        if (zAdvance) {
            return jM36369a != -1 ? 1 : 0;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public void release() {
        this.f42651c.release();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public void seek(long j3, long j4) {
        this.f42650b.m36370b(j3);
        Pair pairM36389h = this.f42649a.m36389h(j4);
        this.f42651c.seek(AbstractC2951j.m36366a(AbstractC2951j.m36366a(pairM36389h.second).position == j3 ? pairM36389h.second : pairM36389h.first));
    }
}
