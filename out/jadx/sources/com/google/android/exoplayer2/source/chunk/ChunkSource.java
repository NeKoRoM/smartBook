package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface ChunkSource {
    /* JADX INFO: renamed from: b */
    long mo71213b(long j3, SeekParameters seekParameters);

    /* JADX INFO: renamed from: c */
    boolean mo71214c(long j3, Chunk chunk, List list);

    /* JADX INFO: renamed from: d */
    boolean mo71215d(Chunk chunk, boolean z2, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy);

    /* JADX INFO: renamed from: f */
    void mo71216f(Chunk chunk);

    int getPreferredQueueSize(long j3, List list);

    /* JADX INFO: renamed from: h */
    void mo71217h(long j3, long j4, List list, ChunkHolder chunkHolder);

    void maybeThrowError();

    void release();
}
