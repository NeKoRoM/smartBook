package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0086Hø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "", "desiredSpace", "Lkotlin/Function3;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "name", "freeSpace", "", "startOffset", "endExclusive", "block", "f", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Buffer;", "e", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buffer", "written", "", "c", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/core/Buffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/core/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/WriterSuspendSession;", "session", "h", "(Lio/ktor/utils/io/WriterSuspendSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "()Lio/ktor/utils/io/core/Buffer;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WriterSessionKt {
    /* JADX INFO: renamed from: c */
    public static final Object m148700c(ByteWriteChannel byteWriteChannel, Buffer buffer, int i3, Continuation continuation) {
        if (byteWriteChannel instanceof HasWriteSession) {
            ((HasWriteSession) byteWriteChannel).mo148446c(i3);
            return Unit.f175455a;
        }
        Object objM148701d = m148701d(byteWriteChannel, buffer, continuation);
        return objM148701d == IntrinsicsKt.m151432f() ? objM148701d : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m148701d(ByteWriteChannel byteWriteChannel, Buffer buffer, Continuation continuation) {
        WriterSessionKt$completeWritingFallback$1 writerSessionKt$completeWritingFallback$1;
        if (continuation instanceof WriterSessionKt$completeWritingFallback$1) {
            writerSessionKt$completeWritingFallback$1 = (WriterSessionKt$completeWritingFallback$1) continuation;
            int i3 = writerSessionKt$completeWritingFallback$1.f170082n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                writerSessionKt$completeWritingFallback$1.f170082n = i3 - Integer.MIN_VALUE;
            } else {
                writerSessionKt$completeWritingFallback$1 = new WriterSessionKt$completeWritingFallback$1(continuation);
            }
        } else {
            writerSessionKt$completeWritingFallback$1 = new WriterSessionKt$completeWritingFallback$1(continuation);
        }
        Object obj = writerSessionKt$completeWritingFallback$1.f170081m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = writerSessionKt$completeWritingFallback$1.f170082n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (!(buffer instanceof ChunkBuffer)) {
                throw new UnsupportedOperationException("Only ChunkBuffer instance is supported.");
            }
            writerSessionKt$completeWritingFallback$1.f170080l = buffer;
            writerSessionKt$completeWritingFallback$1.f170082n = 1;
            if (byteWriteChannel.mo148433Q(buffer, writerSessionKt$completeWritingFallback$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            buffer = (Buffer) writerSessionKt$completeWritingFallback$1.f170080l;
            ResultKt.m150695b(obj);
        }
        ((ChunkBuffer) buffer).m148987G(ChunkBuffer.INSTANCE.m148995c());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m148702e(ByteWriteChannel byteWriteChannel, int i3, Continuation continuation) {
        WriterSuspendSession writerSuspendSessionMo148432P = byteWriteChannel instanceof HasWriteSession ? ((HasWriteSession) byteWriteChannel).mo148432P() : null;
        if (writerSuspendSessionMo148432P == null) {
            return m148704g();
        }
        ChunkBuffer chunkBufferMo148588a = writerSuspendSessionMo148432P.mo148588a(i3);
        return chunkBufferMo148588a != null ? chunkBufferMo148588a : m148705h(writerSuspendSessionMo148432P, i3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m148703f(ByteWriteChannel byteWriteChannel, int i3, Function3 function3, Continuation continuation) throws Throwable {
        WriterSessionKt$write$1 writerSessionKt$write$1;
        Buffer bufferM148777a;
        int iIntValue;
        Throwable th;
        Integer num;
        if (continuation instanceof WriterSessionKt$write$1) {
            writerSessionKt$write$1 = (WriterSessionKt$write$1) continuation;
            int i4 = writerSessionKt$write$1.f170086o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                writerSessionKt$write$1.f170086o = i4 - Integer.MIN_VALUE;
            } else {
                writerSessionKt$write$1 = new WriterSessionKt$write$1(continuation);
            }
        } else {
            writerSessionKt$write$1 = new WriterSessionKt$write$1(continuation);
        }
        Object objM148702e = writerSessionKt$write$1.f170085n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = writerSessionKt$write$1.f170086o;
        try {
            if (i5 == 0) {
                ResultKt.m150695b(objM148702e);
                writerSessionKt$write$1.f170083l = byteWriteChannel;
                writerSessionKt$write$1.f170084m = function3;
                writerSessionKt$write$1.f170086o = 1;
                objM148702e = m148702e(byteWriteChannel, i3, writerSessionKt$write$1);
                if (objM148702e == objF) {
                    return objF;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        num = (Integer) writerSessionKt$write$1.f170083l;
                        ResultKt.m150695b(objM148702e);
                        InlineMarker.m151730a(1);
                        return num;
                    }
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) writerSessionKt$write$1.f170083l;
                    ResultKt.m150695b(objM148702e);
                    InlineMarker.m151730a(1);
                    throw th;
                }
                function3 = (Function3) writerSessionKt$write$1.f170084m;
                byteWriteChannel = (ByteWriteChannel) writerSessionKt$write$1.f170083l;
                ResultKt.m150695b(objM148702e);
            }
            iIntValue = ((Number) function3.invoke(Memory.m148710b(bufferM148777a.getMemory()), Boxing.m151438f(bufferM148777a.getWritePosition()), Boxing.m151438f(bufferM148777a.getLimit()))).intValue();
            bufferM148777a.m148755a(iIntValue);
            Integer numM151437e = Boxing.m151437e(iIntValue);
            InlineMarker.m151731b(1);
            writerSessionKt$write$1.f170083l = numM151437e;
            writerSessionKt$write$1.f170084m = null;
            writerSessionKt$write$1.f170086o = 2;
            if (m148700c(byteWriteChannel, bufferM148777a, iIntValue, writerSessionKt$write$1) == objF) {
                return objF;
            }
            num = numM151437e;
            InlineMarker.m151730a(1);
            return num;
        } catch (Throwable th2) {
            InlineMarker.m151731b(1);
            writerSessionKt$write$1.f170083l = th2;
            writerSessionKt$write$1.f170084m = null;
            writerSessionKt$write$1.f170086o = 3;
            if (m148700c(byteWriteChannel, bufferM148777a, iIntValue, writerSessionKt$write$1) == objF) {
                return objF;
            }
            th = th2;
        }
        bufferM148777a = (Buffer) objM148702e;
        if (bufferM148777a == null) {
            bufferM148777a = Buffer.INSTANCE.m148777a();
        }
        iIntValue = 0;
    }

    /* JADX INFO: renamed from: g */
    private static final Buffer m148704g() {
        Object objMo147450E1 = ChunkBuffer.INSTANCE.m148995c().mo147450E1();
        ChunkBuffer chunkBuffer = (ChunkBuffer) objMo147450E1;
        chunkBuffer.m148774t();
        chunkBuffer.m148770p(8);
        return (Buffer) objMo147450E1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m148705h(WriterSuspendSession writerSuspendSession, int i3, Continuation continuation) {
        WriterSessionKt$writeBufferSuspend$1 writerSessionKt$writeBufferSuspend$1;
        if (continuation instanceof WriterSessionKt$writeBufferSuspend$1) {
            writerSessionKt$writeBufferSuspend$1 = (WriterSessionKt$writeBufferSuspend$1) continuation;
            int i4 = writerSessionKt$writeBufferSuspend$1.f170090o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                writerSessionKt$writeBufferSuspend$1.f170090o = i4 - Integer.MIN_VALUE;
            } else {
                writerSessionKt$writeBufferSuspend$1 = new WriterSessionKt$writeBufferSuspend$1(continuation);
            }
        } else {
            writerSessionKt$writeBufferSuspend$1 = new WriterSessionKt$writeBufferSuspend$1(continuation);
        }
        Object obj = writerSessionKt$writeBufferSuspend$1.f170089n;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = writerSessionKt$writeBufferSuspend$1.f170090o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            writerSessionKt$writeBufferSuspend$1.f170087l = writerSuspendSession;
            writerSessionKt$writeBufferSuspend$1.f170088m = i3;
            writerSessionKt$writeBufferSuspend$1.f170090o = 1;
            if (writerSuspendSession.mo148590c(i3, writerSessionKt$writeBufferSuspend$1) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = writerSessionKt$writeBufferSuspend$1.f170088m;
            writerSuspendSession = (WriterSuspendSession) writerSessionKt$writeBufferSuspend$1.f170087l;
            ResultKt.m150695b(obj);
        }
        ChunkBuffer chunkBufferMo148588a = writerSuspendSession.mo148588a(i3);
        return chunkBufferMo148588a != null ? chunkBufferMo148588a : writerSuspendSession.mo148588a(1);
    }
}
