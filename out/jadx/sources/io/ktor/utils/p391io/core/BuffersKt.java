package io.ktor.utils.p391io.core;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a$\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0082\u0010¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0000*\u00020\u0000H\u0080\u0010¢\u0006\u0004\b\f\u0010\u0007\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0011\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rH\u0082\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "a", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "prev", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "c", "", "e", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)J", C13832nb.f102296q, "f", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;J)J", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BuffersKt {
    /* JADX INFO: renamed from: a */
    public static final ChunkBuffer m148807a(ChunkBuffer chunkBuffer) {
        Intrinsics.m151744j(chunkBuffer, "<this>");
        ChunkBuffer chunkBufferM148983C = chunkBuffer.m148983C();
        ChunkBuffer chunkBufferM148984D = chunkBuffer.m148984D();
        return chunkBufferM148984D == null ? chunkBufferM148983C : m148808b(chunkBufferM148984D, chunkBufferM148983C, chunkBufferM148983C);
    }

    /* JADX INFO: renamed from: b */
    private static final ChunkBuffer m148808b(ChunkBuffer chunkBuffer, ChunkBuffer chunkBuffer2, ChunkBuffer chunkBuffer3) {
        while (true) {
            ChunkBuffer chunkBufferM148983C = chunkBuffer.m148983C();
            chunkBuffer3.m148989I(chunkBufferM148983C);
            chunkBuffer = chunkBuffer.m148984D();
            if (chunkBuffer == null) {
                return chunkBuffer2;
            }
            chunkBuffer3 = chunkBufferM148983C;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final ChunkBuffer m148809c(ChunkBuffer chunkBuffer) {
        Intrinsics.m151744j(chunkBuffer, "<this>");
        while (true) {
            ChunkBuffer chunkBufferM148984D = chunkBuffer.m148984D();
            if (chunkBufferM148984D == null) {
                return chunkBuffer;
            }
            chunkBuffer = chunkBufferM148984D;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m148810d(ChunkBuffer chunkBuffer, ObjectPool pool) {
        Intrinsics.m151744j(pool, "pool");
        while (chunkBuffer != null) {
            ChunkBuffer chunkBufferM148982B = chunkBuffer.m148982B();
            chunkBuffer.m148987G(pool);
            chunkBuffer = chunkBufferM148982B;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final long m148811e(ChunkBuffer chunkBuffer) {
        Intrinsics.m151744j(chunkBuffer, "<this>");
        return m148812f(chunkBuffer, 0L);
    }

    /* JADX INFO: renamed from: f */
    private static final long m148812f(ChunkBuffer chunkBuffer, long j3) {
        do {
            j3 += (long) (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
            chunkBuffer = chunkBuffer.m148984D();
        } while (chunkBuffer != null);
        return j3;
    }
}
