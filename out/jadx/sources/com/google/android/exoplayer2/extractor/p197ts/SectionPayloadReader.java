package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface SectionPayloadReader {
    /* JADX INFO: renamed from: a */
    void mo69929a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);

    /* JADX INFO: renamed from: c */
    void mo69930c(ParsableByteArray parsableByteArray);
}
