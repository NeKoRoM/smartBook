package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteChannelSequentialBase;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lio/ktor/utils/io/ByteChannelSequentialBase;", "dst", "", "closeOnEnd", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteChannelSequentialBase;Lio/ktor/utils/io/ByteChannelSequentialBase;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteChannelSequentialBase;Lio/ktor/utils/io/ByteChannelSequentialBase;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SequentialCopyToKt {
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d8 -> B:50:0x00fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00de -> B:49:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f0 -> B:49:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m149114b(io.ktor.utils.p391io.ByteChannelSequentialBase r18, io.ktor.utils.p391io.ByteChannelSequentialBase r19, long r20, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.internal.SequentialCopyToKt.m149114b(io.ktor.utils.io.ByteChannelSequentialBase, io.ktor.utils.io.ByteChannelSequentialBase, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [io.ktor.utils.io.core.internal.ChunkBuffer] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX INFO: renamed from: c */
    public static final Object m149115c(ByteChannelSequentialBase byteChannelSequentialBase, ByteChannelSequentialBase byteChannelSequentialBase2, long j3, Continuation continuation) throws Throwable {
        SequentialCopyToKt$copyToTail$1 sequentialCopyToKt$copyToTail$1;
        ChunkBuffer chunkBuffer;
        Object objMo148412A;
        ByteChannelSequentialBase byteChannelSequentialBase3;
        int iIntValue;
        if (continuation instanceof SequentialCopyToKt$copyToTail$1) {
            sequentialCopyToKt$copyToTail$1 = (SequentialCopyToKt$copyToTail$1) continuation;
            int i3 = sequentialCopyToKt$copyToTail$1.f170231p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sequentialCopyToKt$copyToTail$1.f170231p = i3 - Integer.MIN_VALUE;
            } else {
                sequentialCopyToKt$copyToTail$1 = new SequentialCopyToKt$copyToTail$1(continuation);
            }
        } else {
            sequentialCopyToKt$copyToTail$1 = new SequentialCopyToKt$copyToTail$1(continuation);
        }
        Object obj = sequentialCopyToKt$copyToTail$1.f170230o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sequentialCopyToKt$copyToTail$1.f170231p;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    ChunkBuffer chunkBuffer2 = (ChunkBuffer) sequentialCopyToKt$copyToTail$1.f170228m;
                    ByteChannelSequentialBase byteChannelSequentialBase4 = (ByteChannelSequentialBase) sequentialCopyToKt$copyToTail$1.f170227l;
                    ResultKt.m150695b(obj);
                    byteChannelSequentialBase3 = byteChannelSequentialBase4;
                    objMo148412A = obj;
                    chunkBuffer = chunkBuffer2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iIntValue = sequentialCopyToKt$copyToTail$1.f170229n;
                    ChunkBuffer chunkBuffer3 = (ChunkBuffer) sequentialCopyToKt$copyToTail$1.f170227l;
                    ResultKt.m150695b(obj);
                    byteChannelSequentialBase2 = chunkBuffer3;
                }
                Long lM151438f = Boxing.m151438f(iIntValue);
                byteChannelSequentialBase2.m148987G(ChunkBuffer.INSTANCE.m148995c());
                return lM151438f;
            }
            ResultKt.m150695b(obj);
            chunkBuffer = (ChunkBuffer) ChunkBuffer.INSTANCE.m148995c().mo147450E1();
            try {
                chunkBuffer.m148775u((int) RangesKt.m151908i(j3, chunkBuffer.getCapacity()));
                sequentialCopyToKt$copyToTail$1.f170227l = byteChannelSequentialBase2;
                sequentialCopyToKt$copyToTail$1.f170228m = chunkBuffer;
                sequentialCopyToKt$copyToTail$1.f170231p = 1;
                objMo148412A = byteChannelSequentialBase.mo148412A(chunkBuffer, sequentialCopyToKt$copyToTail$1);
                byteChannelSequentialBase3 = byteChannelSequentialBase2;
                if (objMo148412A == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                th = th;
                byteChannelSequentialBase2 = chunkBuffer;
                byteChannelSequentialBase2.m148987G(ChunkBuffer.INSTANCE.m148995c());
                throw th;
            }
            iIntValue = ((Number) objMo148412A).intValue();
            if (iIntValue == -1) {
                ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
                chunkBuffer.m148987G(companion.m148995c());
                Long lM151438f2 = Boxing.m151438f(0L);
                chunkBuffer.m148987G(companion.m148995c());
                return lM151438f2;
            }
            sequentialCopyToKt$copyToTail$1.f170227l = chunkBuffer;
            sequentialCopyToKt$copyToTail$1.f170228m = null;
            sequentialCopyToKt$copyToTail$1.f170229n = iIntValue;
            sequentialCopyToKt$copyToTail$1.f170231p = 2;
            if (byteChannelSequentialBase3.mo148433Q(chunkBuffer, sequentialCopyToKt$copyToTail$1) == objF) {
                return objF;
            }
            byteChannelSequentialBase2 = chunkBuffer;
            Long lM151438f3 = Boxing.m151438f(iIntValue);
            byteChannelSequentialBase2.m148987G(ChunkBuffer.INSTANCE.m148995c());
            return lM151438f3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m149116d(ByteChannelSequentialBase byteChannelSequentialBase, ByteChannelSequentialBase byteChannelSequentialBase2, boolean z2, Continuation continuation) {
        SequentialCopyToKt$joinToImpl$1 sequentialCopyToKt$joinToImpl$1;
        if (continuation instanceof SequentialCopyToKt$joinToImpl$1) {
            sequentialCopyToKt$joinToImpl$1 = (SequentialCopyToKt$joinToImpl$1) continuation;
            int i3 = sequentialCopyToKt$joinToImpl$1.f170235o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sequentialCopyToKt$joinToImpl$1.f170235o = i3 - Integer.MIN_VALUE;
            } else {
                sequentialCopyToKt$joinToImpl$1 = new SequentialCopyToKt$joinToImpl$1(continuation);
            }
        } else {
            sequentialCopyToKt$joinToImpl$1 = new SequentialCopyToKt$joinToImpl$1(continuation);
        }
        Object obj = sequentialCopyToKt$joinToImpl$1.f170234n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sequentialCopyToKt$joinToImpl$1.f170235o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            sequentialCopyToKt$joinToImpl$1.f170232l = byteChannelSequentialBase2;
            sequentialCopyToKt$joinToImpl$1.f170233m = z2;
            sequentialCopyToKt$joinToImpl$1.f170235o = 1;
            if (m149114b(byteChannelSequentialBase, byteChannelSequentialBase2, Long.MAX_VALUE, sequentialCopyToKt$joinToImpl$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = sequentialCopyToKt$joinToImpl$1.f170233m;
            byteChannelSequentialBase2 = (ByteChannelSequentialBase) sequentialCopyToKt$joinToImpl$1.f170232l;
            ResultKt.m150695b(obj);
        }
        if (z2) {
            ByteWriteChannelKt.m148623a(byteChannelSequentialBase2);
        }
        return Unit.f175455a;
    }
}
