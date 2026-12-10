package io.ktor.utils.p391io;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u001f\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\n*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "i", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lio/ktor/utils/io/ByteReadChannel;)Z", "", "e", C13832nb.f102296q, "", "f", "(Lio/ktor/utils/io/ByteReadChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dst", "", "g", "(Lio/ktor/utils/io/ByteReadChannel;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "Lio/ktor/utils/io/ByteWriteChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteReadChannelKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m148613a(ByteReadChannel byteReadChannel) {
        Intrinsics.m151744j(byteReadChannel, "<this>");
        return byteReadChannel.mo148462m(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m148614b(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j3, Continuation continuation) {
        ByteReadChannelKt$copyAndClose$1 byteReadChannelKt$copyAndClose$1;
        if (continuation instanceof ByteReadChannelKt$copyAndClose$1) {
            byteReadChannelKt$copyAndClose$1 = (ByteReadChannelKt$copyAndClose$1) continuation;
            int i3 = byteReadChannelKt$copyAndClose$1.f169975n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelKt$copyAndClose$1.f169975n = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelKt$copyAndClose$1 = new ByteReadChannelKt$copyAndClose$1(continuation);
            }
        } else {
            byteReadChannelKt$copyAndClose$1 = new ByteReadChannelKt$copyAndClose$1(continuation);
        }
        Object objM148610c = byteReadChannelKt$copyAndClose$1.f169974m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteReadChannelKt$copyAndClose$1.f169975n;
        if (i4 == 0) {
            ResultKt.m150695b(objM148610c);
            byteReadChannelKt$copyAndClose$1.f169973l = byteWriteChannel;
            byteReadChannelKt$copyAndClose$1.f169975n = 1;
            objM148610c = ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannel, j3, byteReadChannelKt$copyAndClose$1);
            if (objM148610c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteWriteChannel = (ByteWriteChannel) byteReadChannelKt$copyAndClose$1.f169973l;
            ResultKt.m150695b(objM148610c);
        }
        long jLongValue = ((Number) objM148610c).longValue();
        ByteWriteChannelKt.m148623a(byteWriteChannel);
        return Boxing.m151438f(jLongValue);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m148615c(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return m148614b(byteReadChannel, byteWriteChannel, j3, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m148616d(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) {
        return ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannel, Long.MAX_VALUE, continuation);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m148617e(ByteReadChannel byteReadChannel, Continuation continuation) {
        return byteReadChannel.mo148467r(Long.MAX_VALUE, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m148618f(ByteReadChannel byteReadChannel, long j3, Continuation continuation) throws EOFException {
        ByteReadChannelKt$discardExact$1 byteReadChannelKt$discardExact$1;
        if (continuation instanceof ByteReadChannelKt$discardExact$1) {
            byteReadChannelKt$discardExact$1 = (ByteReadChannelKt$discardExact$1) continuation;
            int i3 = byteReadChannelKt$discardExact$1.f169978n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelKt$discardExact$1.f169978n = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelKt$discardExact$1 = new ByteReadChannelKt$discardExact$1(continuation);
            }
        } else {
            byteReadChannelKt$discardExact$1 = new ByteReadChannelKt$discardExact$1(continuation);
        }
        Object objMo148467r = byteReadChannelKt$discardExact$1.f169977m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteReadChannelKt$discardExact$1.f169978n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148467r);
            byteReadChannelKt$discardExact$1.f169976l = j3;
            byteReadChannelKt$discardExact$1.f169978n = 1;
            objMo148467r = byteReadChannel.mo148467r(j3, byteReadChannelKt$discardExact$1);
            if (objMo148467r == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = byteReadChannelKt$discardExact$1.f169976l;
            ResultKt.m150695b(objMo148467r);
        }
        if (((Number) objMo148467r).longValue() == j3) {
            return Unit.f175455a;
        }
        throw new EOFException("Unable to discard " + j3 + " bytes");
    }

    /* JADX INFO: renamed from: g */
    public static final Object m148619g(ByteReadChannel byteReadChannel, byte[] bArr, Continuation continuation) {
        return byteReadChannel.mo148417F(bArr, 0, bArr.length, continuation);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m148620h(ByteReadChannel byteReadChannel, byte[] bArr, Continuation continuation) {
        Object objMo148473v = byteReadChannel.mo148473v(bArr, 0, bArr.length, continuation);
        return objMo148473v == IntrinsicsKt.m151432f() ? objMo148473v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    public static final Object m148621i(ByteReadChannel byteReadChannel, Continuation continuation) {
        return byteReadChannel.mo148434R(Integer.MAX_VALUE, continuation);
    }
}
