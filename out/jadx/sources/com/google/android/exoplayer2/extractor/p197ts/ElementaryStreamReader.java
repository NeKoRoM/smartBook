package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public interface ElementaryStreamReader {
    /* JADX INFO: renamed from: b */
    void mo69828b(long j3, int i3);

    /* JADX INFO: renamed from: c */
    void mo69829c(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: d */
    void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);

    void packetFinished();

    void seek();
}
