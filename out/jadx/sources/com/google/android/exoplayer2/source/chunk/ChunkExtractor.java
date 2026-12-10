package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface ChunkExtractor {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ChunkExtractor mo71182a(int i3, Format format, boolean z2, List list, TrackOutput trackOutput, PlayerId playerId);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface TrackOutputProvider {
        TrackOutput track(int i3, int i4);
    }

    /* JADX INFO: renamed from: a */
    boolean mo71173a(ExtractorInput extractorInput);

    /* JADX INFO: renamed from: b */
    void mo71174b(TrackOutputProvider trackOutputProvider, long j3, long j4);

    /* JADX INFO: renamed from: c */
    ChunkIndex mo71175c();

    /* JADX INFO: renamed from: d */
    Format[] mo71176d();

    void release();
}
