package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public interface ChunkSource {
    long getAdjustedSeekPositionUs(long j3, SeekParameters seekParameters);

    void getNextChunk(MediaChunk mediaChunk, long j3, long j4, ChunkHolder chunkHolder);

    int getPreferredQueueSize(long j3, List<? extends MediaChunk> list);

    void maybeThrowError() throws IOException;

    void onChunkLoadCompleted(Chunk chunk);

    boolean onChunkLoadError(Chunk chunk, boolean z2, Exception exc);
}
