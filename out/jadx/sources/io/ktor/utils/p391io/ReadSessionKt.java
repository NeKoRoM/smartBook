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
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aq\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0086Hø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u000e*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "desiredSize", "Lkotlin/Function3;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "name", "source", "", "start", "endExclusive", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Buffer;", "e", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buffer", "bytesRead", "", "c", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/Buffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/SuspendableReadSession;", "g", "(Lio/ktor/utils/io/SuspendableReadSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "f", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadSessionKt {
    /* JADX INFO: renamed from: c */
    public static final Object m148693c(ByteReadChannel byteReadChannel, Buffer buffer, int i3, Continuation continuation) {
        if (i3 < 0) {
            throw new IllegalStateException(("bytesRead shouldn't be negative: " + i3).toString());
        }
        boolean z2 = byteReadChannel instanceof HasReadSession;
        SuspendableReadSession suspendableReadSessionMo148448d = z2 ? ((HasReadSession) byteReadChannel).mo148448d() : null;
        if (suspendableReadSessionMo148448d != null) {
            suspendableReadSessionMo148448d.mo148577e(i3);
            if (z2) {
                ((HasReadSession) byteReadChannel).mo148437T();
            }
            return Unit.f175455a;
        }
        if (buffer instanceof ChunkBuffer) {
            ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
            if (buffer != companion.m148993a()) {
                ((ChunkBuffer) buffer).m148987G(companion.m148995c());
                Object objMo148467r = byteReadChannel.mo148467r(i3, continuation);
                return objMo148467r == IntrinsicsKt.m151432f() ? objMo148467r : Unit.f175455a;
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m148694d(ByteReadChannel byteReadChannel, int i3, Function3 function3, Continuation continuation) throws Throwable {
        ReadSessionKt$read$1 readSessionKt$read$1;
        Buffer bufferM148777a;
        ByteReadChannel byteReadChannel2;
        Throwable th;
        int i4;
        if (continuation instanceof ReadSessionKt$read$1) {
            readSessionKt$read$1 = (ReadSessionKt$read$1) continuation;
            int i5 = readSessionKt$read$1.f170073p;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                readSessionKt$read$1.f170073p = i5 - Integer.MIN_VALUE;
            } else {
                readSessionKt$read$1 = new ReadSessionKt$read$1(continuation);
            }
        } else {
            readSessionKt$read$1 = new ReadSessionKt$read$1(continuation);
        }
        Object objM148695e = readSessionKt$read$1.f170072o;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = readSessionKt$read$1.f170073p;
        try {
            if (i6 == 0) {
                ResultKt.m150695b(objM148695e);
                readSessionKt$read$1.f170069l = byteReadChannel;
                readSessionKt$read$1.f170070m = function3;
                readSessionKt$read$1.f170073p = 1;
                objM148695e = m148695e(byteReadChannel, i3, readSessionKt$read$1);
                if (objM148695e == objF) {
                    return objF;
                }
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) readSessionKt$read$1.f170069l;
                        ResultKt.m150695b(objM148695e);
                        throw th2;
                    }
                    i4 = readSessionKt$read$1.f170071n;
                    bufferM148777a = (Buffer) readSessionKt$read$1.f170070m;
                    byteReadChannel2 = (ByteReadChannel) readSessionKt$read$1.f170069l;
                    try {
                        ResultKt.m150695b(objM148695e);
                        return Boxing.m151437e(i4);
                    } catch (Throwable th3) {
                        th = th3;
                        readSessionKt$read$1.f170069l = th;
                        readSessionKt$read$1.f170070m = null;
                        readSessionKt$read$1.f170073p = 3;
                        if (m148693c(byteReadChannel2, bufferM148777a, 0, readSessionKt$read$1) == objF) {
                            return objF;
                        }
                        throw th;
                    }
                }
                function3 = (Function3) readSessionKt$read$1.f170070m;
                byteReadChannel = (ByteReadChannel) readSessionKt$read$1.f170069l;
                ResultKt.m150695b(objM148695e);
            }
            int iIntValue = ((Number) function3.invoke(Memory.m148710b(bufferM148777a.getMemory()), Boxing.m151438f(bufferM148777a.getReadPosition()), Boxing.m151438f(bufferM148777a.getWritePosition()))).intValue();
            readSessionKt$read$1.f170069l = byteReadChannel;
            readSessionKt$read$1.f170070m = bufferM148777a;
            readSessionKt$read$1.f170071n = iIntValue;
            readSessionKt$read$1.f170073p = 2;
            if (m148693c(byteReadChannel, bufferM148777a, iIntValue, readSessionKt$read$1) == objF) {
                return objF;
            }
            byteReadChannel2 = byteReadChannel;
            i4 = iIntValue;
            return Boxing.m151437e(i4);
        } catch (Throwable th4) {
            byteReadChannel2 = byteReadChannel;
            th = th4;
            readSessionKt$read$1.f170069l = th;
            readSessionKt$read$1.f170070m = null;
            readSessionKt$read$1.f170073p = 3;
            if (m148693c(byteReadChannel2, bufferM148777a, 0, readSessionKt$read$1) == objF) {
                return objF;
            }
            throw th;
        }
        Buffer buffer = (Buffer) objM148695e;
        bufferM148777a = buffer == null ? Buffer.INSTANCE.m148777a() : buffer;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m148695e(ByteReadChannel byteReadChannel, int i3, Continuation continuation) {
        SuspendableReadSession suspendableReadSessionMo148448d;
        if (byteReadChannel instanceof SuspendableReadSession) {
            suspendableReadSessionMo148448d = (SuspendableReadSession) byteReadChannel;
        } else {
            suspendableReadSessionMo148448d = byteReadChannel instanceof HasReadSession ? ((HasReadSession) byteReadChannel).mo148448d() : null;
        }
        if (suspendableReadSessionMo148448d == null) {
            return m148696f(byteReadChannel, i3, continuation);
        }
        ChunkBuffer chunkBufferMo148575a = suspendableReadSessionMo148448d.mo148575a(RangesKt.m151907h(i3, 8));
        return chunkBufferMo148575a != null ? chunkBufferMo148575a : m148697g(suspendableReadSessionMo148448d, i3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: f */
    public static final Object m148696f(ByteReadChannel byteReadChannel, int i3, Continuation continuation) {
        ReadSessionKt$requestBufferFallback$1 readSessionKt$requestBufferFallback$1;
        ChunkBuffer chunkBuffer;
        if (continuation instanceof ReadSessionKt$requestBufferFallback$1) {
            readSessionKt$requestBufferFallback$1 = (ReadSessionKt$requestBufferFallback$1) continuation;
            int i4 = readSessionKt$requestBufferFallback$1.f170076n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                readSessionKt$requestBufferFallback$1.f170076n = i4 - Integer.MIN_VALUE;
            } else {
                readSessionKt$requestBufferFallback$1 = new ReadSessionKt$requestBufferFallback$1(continuation);
            }
        } else {
            readSessionKt$requestBufferFallback$1 = new ReadSessionKt$requestBufferFallback$1(continuation);
        }
        ReadSessionKt$requestBufferFallback$1 readSessionKt$requestBufferFallback$2 = readSessionKt$requestBufferFallback$1;
        Object obj = readSessionKt$requestBufferFallback$2.f170075m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = readSessionKt$requestBufferFallback$2.f170076n;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            ChunkBuffer chunkBuffer2 = (ChunkBuffer) ChunkBuffer.INSTANCE.m148995c().mo147450E1();
            long limit = chunkBuffer2.getLimit() - chunkBuffer2.getWritePosition();
            readSessionKt$requestBufferFallback$2.f170074l = chunkBuffer2;
            readSessionKt$requestBufferFallback$2.f170076n = 1;
            Object objMo148475x = byteReadChannel.mo148475x(chunkBuffer2.getMemory(), chunkBuffer2.getWritePosition(), 0L, i3, limit, readSessionKt$requestBufferFallback$2);
            if (objMo148475x == objF) {
                return objF;
            }
            chunkBuffer = chunkBuffer2;
            obj = objMo148475x;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chunkBuffer = (ChunkBuffer) readSessionKt$requestBufferFallback$2.f170074l;
            ResultKt.m150695b(obj);
        }
        chunkBuffer.m148755a((int) ((Number) obj).longValue());
        return chunkBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m148697g(SuspendableReadSession suspendableReadSession, int i3, Continuation continuation) {
        ReadSessionKt$requestBufferSuspend$1 readSessionKt$requestBufferSuspend$1;
        if (continuation instanceof ReadSessionKt$requestBufferSuspend$1) {
            readSessionKt$requestBufferSuspend$1 = (ReadSessionKt$requestBufferSuspend$1) continuation;
            int i4 = readSessionKt$requestBufferSuspend$1.f170079n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                readSessionKt$requestBufferSuspend$1.f170079n = i4 - Integer.MIN_VALUE;
            } else {
                readSessionKt$requestBufferSuspend$1 = new ReadSessionKt$requestBufferSuspend$1(continuation);
            }
        } else {
            readSessionKt$requestBufferSuspend$1 = new ReadSessionKt$requestBufferSuspend$1(continuation);
        }
        Object obj = readSessionKt$requestBufferSuspend$1.f170078m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = readSessionKt$requestBufferSuspend$1.f170079n;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            readSessionKt$requestBufferSuspend$1.f170077l = suspendableReadSession;
            readSessionKt$requestBufferSuspend$1.f170079n = 1;
            if (suspendableReadSession.mo148576b(i3, readSessionKt$requestBufferSuspend$1) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            suspendableReadSession = (SuspendableReadSession) readSessionKt$requestBufferSuspend$1.f170077l;
            ResultKt.m150695b(obj);
        }
        return suspendableReadSession.mo148575a(1);
    }
}
