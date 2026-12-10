package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataReader;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface ProgressiveMediaExtractor {

    /* JADX INFO: loaded from: classes11.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ProgressiveMediaExtractor mo70860a(PlayerId playerId);
    }

    /* JADX INFO: renamed from: a */
    long mo70668a();

    /* JADX INFO: renamed from: b */
    void mo70669b();

    /* JADX INFO: renamed from: c */
    int mo70670c(PositionHolder positionHolder);

    /* JADX INFO: renamed from: d */
    void mo70671d(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput);

    void release();

    void seek(long j3, long j4);
}
