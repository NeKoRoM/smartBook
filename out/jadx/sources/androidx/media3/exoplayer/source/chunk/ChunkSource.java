package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public interface ChunkSource {
    /* JADX INFO: renamed from: a */
    boolean m36350a(Chunk chunk, boolean z2, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy);

    /* JADX INFO: renamed from: b */
    void m36351b(Chunk chunk);

    /* JADX INFO: renamed from: c */
    void m36352c(LoadingInfo loadingInfo, long j3, List list, ChunkHolder chunkHolder);

    /* JADX INFO: renamed from: d */
    boolean m36353d(long j3, Chunk chunk, List list);

    int getPreferredQueueSize(long j3, List list);

    void maybeThrowError();

    void release();
}
