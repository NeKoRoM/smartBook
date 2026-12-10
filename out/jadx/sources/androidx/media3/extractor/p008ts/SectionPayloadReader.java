package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public interface SectionPayloadReader {
    /* JADX INFO: renamed from: a */
    void mo38367a(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: b */
    void mo38368b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);
}
