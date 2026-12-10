package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ExtractorInput;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public interface HlsExtractorFactory {

    /* JADX INFO: renamed from: a */
    public static final HlsExtractorFactory f41732a = new DefaultHlsExtractorFactory();

    /* JADX INFO: renamed from: a */
    HlsMediaChunkExtractor mo35065a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId);
}
