package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a@\u0010\u0013\u001a\u00020\u0003*\u00020\u00002'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r¢\u0006\u0002\b\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "", "src", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteWriteChannel;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lio/ktor/utils/io/ByteWriteChannel;)Z", "", "s", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "builder", "c", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteWriteChannelKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m148623a(ByteWriteChannel byteWriteChannel) {
        Intrinsics.m151744j(byteWriteChannel, "<this>");
        return byteWriteChannel.mo148451f(null);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m148624b(ByteWriteChannel byteWriteChannel, byte[] bArr, Continuation continuation) {
        Object objMo148423K = byteWriteChannel.mo148423K(bArr, 0, bArr.length, continuation);
        return objMo148423K == IntrinsicsKt.m151432f() ? objMo148423K : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m148625c(ByteWriteChannel byteWriteChannel, Function2 function2, Continuation continuation) throws Throwable {
        ByteWriteChannelKt$writePacketSuspend$1 byteWriteChannelKt$writePacketSuspend$1;
        BytePacketBuilder bytePacketBuilder;
        if (continuation instanceof ByteWriteChannelKt$writePacketSuspend$1) {
            byteWriteChannelKt$writePacketSuspend$1 = (ByteWriteChannelKt$writePacketSuspend$1) continuation;
            int i3 = byteWriteChannelKt$writePacketSuspend$1.f169982o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteWriteChannelKt$writePacketSuspend$1.f169982o = i3 - Integer.MIN_VALUE;
            } else {
                byteWriteChannelKt$writePacketSuspend$1 = new ByteWriteChannelKt$writePacketSuspend$1(continuation);
            }
        } else {
            byteWriteChannelKt$writePacketSuspend$1 = new ByteWriteChannelKt$writePacketSuspend$1(continuation);
        }
        Object obj = byteWriteChannelKt$writePacketSuspend$1.f169981n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteWriteChannelKt$writePacketSuspend$1.f169982o;
        if (i4 != 0) {
            if (i4 == 1) {
                byteWriteChannel = (ByteWriteChannel) byteWriteChannelKt$writePacketSuspend$1.f169980m;
                bytePacketBuilder = (BytePacketBuilder) byteWriteChannelKt$writePacketSuspend$1.f169979l;
                try {
                    ResultKt.m150695b(obj);
                } catch (Throwable th) {
                    th = th;
                    bytePacketBuilder.release();
                    throw th;
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BytePacketBuilder bytePacketBuilder2 = new BytePacketBuilder(null, 1, null);
        try {
            byteWriteChannelKt$writePacketSuspend$1.f169979l = bytePacketBuilder2;
            byteWriteChannelKt$writePacketSuspend$1.f169980m = byteWriteChannel;
            byteWriteChannelKt$writePacketSuspend$1.f169982o = 1;
            if (function2.invoke(bytePacketBuilder2, byteWriteChannelKt$writePacketSuspend$1) == objF) {
                return objF;
            }
            bytePacketBuilder = bytePacketBuilder2;
        } catch (Throwable th2) {
            th = th2;
            bytePacketBuilder = bytePacketBuilder2;
            bytePacketBuilder.release();
            throw th;
        }
        ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
        byteWriteChannelKt$writePacketSuspend$1.f169979l = null;
        byteWriteChannelKt$writePacketSuspend$1.f169980m = null;
        byteWriteChannelKt$writePacketSuspend$1.f169982o = 2;
        if (byteWriteChannel.mo148455i(byteReadPacketM148827r0, byteWriteChannelKt$writePacketSuspend$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m148626d(ByteWriteChannel byteWriteChannel, String str, Continuation continuation) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            StringsKt.m148974m(bytePacketBuilder, str, 0, 0, null, 14, null);
            Object objMo148455i = byteWriteChannel.mo148455i(bytePacketBuilder.m148827r0(), continuation);
            return objMo148455i == IntrinsicsKt.m151432f() ? objMo148455i : Unit.f175455a;
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
