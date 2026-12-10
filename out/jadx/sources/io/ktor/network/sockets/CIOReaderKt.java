package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.CoroutinesKt;
import io.ktor.utils.p391io.WriterJob;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aM\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u0014*\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteChannel;", "channel", "Ljava/nio/channels/ReadableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/WriterJob;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "c", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "", "e", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/channels/ReadableByteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "(Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOReaderKt {
    /* JADX INFO: renamed from: c */
    public static final WriterJob m147605c(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(channel, "channel");
        Intrinsics.m151744j(nioChannel, "nioChannel");
        Intrinsics.m151744j(selectable, "selectable");
        Intrinsics.m151744j(selector, "selector");
        return CoroutinesKt.m148658d(coroutineScope, Dispatchers.m158456d().plus(new CoroutineName("cio-from-nio-reader")), channel, new CIOReaderKt$attachForReadingDirectImpl$1(selectable, tCPClientSocketOptions, channel, nioChannel, selector, null));
    }

    /* JADX INFO: renamed from: d */
    public static final WriterJob m147606d(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, ObjectPool pool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(channel, "channel");
        Intrinsics.m151744j(nioChannel, "nioChannel");
        Intrinsics.m151744j(selectable, "selectable");
        Intrinsics.m151744j(selector, "selector");
        Intrinsics.m151744j(pool, "pool");
        return CoroutinesKt.m148658d(coroutineScope, Dispatchers.m158456d().plus(new CoroutineName("cio-from-nio-reader")), channel, new CIOReaderKt$attachForReadingImpl$1(tCPClientSocketOptions, channel, selectable, (ByteBuffer) pool.mo147450E1(), pool, nioChannel, selector, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public static final Object m147607e(ByteWriteChannel byteWriteChannel, final ReadableByteChannel readableByteChannel, Continuation continuation) {
        CIOReaderKt$readFrom$1 cIOReaderKt$readFrom$1;
        Ref.IntRef intRef;
        if (continuation instanceof CIOReaderKt$readFrom$1) {
            cIOReaderKt$readFrom$1 = (CIOReaderKt$readFrom$1) continuation;
            int i3 = cIOReaderKt$readFrom$1.f168475n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cIOReaderKt$readFrom$1.f168475n = i3 - Integer.MIN_VALUE;
            } else {
                cIOReaderKt$readFrom$1 = new CIOReaderKt$readFrom$1(continuation);
            }
        } else {
            cIOReaderKt$readFrom$1 = new CIOReaderKt$readFrom$1(continuation);
        }
        CIOReaderKt$readFrom$1 cIOReaderKt$readFrom$2 = cIOReaderKt$readFrom$1;
        Object obj = cIOReaderKt$readFrom$2.f168474m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cIOReaderKt$readFrom$2.f168475n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Function1<ByteBuffer, Unit> function1 = new Function1<ByteBuffer, Unit>() { // from class: io.ktor.network.sockets.CIOReaderKt$readFrom$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m147611b(ByteBuffer buffer) {
                    Intrinsics.m151744j(buffer, "buffer");
                    intRef2.f175967b = readableByteChannel.read(buffer);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m147611b((ByteBuffer) obj2);
                    return Unit.f175455a;
                }
            };
            cIOReaderKt$readFrom$2.f168473l = intRef2;
            cIOReaderKt$readFrom$2.f168475n = 1;
            if (ByteWriteChannel.DefaultImpls.m148622a(byteWriteChannel, 0, function1, cIOReaderKt$readFrom$2, 1, null) == objF) {
                return objF;
            }
            intRef = intRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) cIOReaderKt$readFrom$2.f168473l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151437e(intRef.f175967b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m147608f(Selectable selectable, SelectorManager selectorManager, Continuation continuation) {
        SelectInterest selectInterest = SelectInterest.READ;
        selectable.mo147576e0(selectInterest, true);
        Object objMo147580U = selectorManager.mo147580U(selectable, selectInterest, continuation);
        return objMo147580U == IntrinsicsKt.m151432f() ? objMo147580U : Unit.f175455a;
    }
}
