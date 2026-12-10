package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface HlsExtractorFactory {

    /* JADX INFO: renamed from: a */
    public static final HlsExtractorFactory f77829a = new DefaultHlsExtractorFactory();

    /* JADX INFO: renamed from: a */
    HlsMediaChunkExtractor mo71513a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId);
}
