package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface ElementaryStreamReader {
    /* JADX INFO: renamed from: a */
    void mo38263a(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: b */
    void mo38264b(long j3, int i3);

    /* JADX INFO: renamed from: c */
    void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);

    /* JADX INFO: renamed from: d */
    void mo38266d(boolean z2);

    void seek();
}
