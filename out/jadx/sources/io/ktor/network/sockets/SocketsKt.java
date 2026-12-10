package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteChannelKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lio/ktor/network/sockets/ASocket;", "", "a", "(Lio/ktor/network/sockets/ASocket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/network/sockets/AReadable;", "Lio/ktor/utils/io/ByteReadChannel;", "c", "(Lio/ktor/network/sockets/AReadable;)Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/network/sockets/AWritable;", "", "autoFlush", "Lio/ktor/utils/io/ByteWriteChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/sockets/AWritable;Z)Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/network/sockets/Socket;", "Lio/ktor/network/sockets/Connection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/Socket;)Lio/ktor/network/sockets/Connection;", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocketsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m147710a(ASocket aSocket, Continuation continuation) {
        SocketsKt$awaitClosed$1 socketsKt$awaitClosed$1;
        if (continuation instanceof SocketsKt$awaitClosed$1) {
            socketsKt$awaitClosed$1 = (SocketsKt$awaitClosed$1) continuation;
            int i3 = socketsKt$awaitClosed$1.f168617n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                socketsKt$awaitClosed$1.f168617n = i3 - Integer.MIN_VALUE;
            } else {
                socketsKt$awaitClosed$1 = new SocketsKt$awaitClosed$1(continuation);
            }
        } else {
            socketsKt$awaitClosed$1 = new SocketsKt$awaitClosed$1(continuation);
        }
        Object obj = socketsKt$awaitClosed$1.f168616m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = socketsKt$awaitClosed$1.f168617n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Job jobMo147597I0 = aSocket.mo147597I0();
            socketsKt$awaitClosed$1.f168615l = aSocket;
            socketsKt$awaitClosed$1.f168617n = 1;
            if (jobMo147597I0.mo148636r0(socketsKt$awaitClosed$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aSocket = (ASocket) socketsKt$awaitClosed$1.f168615l;
            ResultKt.m150695b(obj);
        }
        if (aSocket.mo147597I0().isCancelled()) {
            throw aSocket.mo147597I0().mo148633i0();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static final Connection m147711b(Socket socket) {
        Intrinsics.m151744j(socket, "<this>");
        return new Connection(socket, m147712c(socket), m147714e(socket, false, 1, null));
    }

    /* JADX INFO: renamed from: c */
    public static final ByteReadChannel m147712c(AReadable aReadable) {
        Intrinsics.m151744j(aReadable, "<this>");
        ByteChannel byteChannelM148487a = ByteChannelKt.m148487a(false);
        aReadable.mo147596c(byteChannelM148487a);
        return byteChannelM148487a;
    }

    /* JADX INFO: renamed from: d */
    public static final ByteWriteChannel m147713d(AWritable aWritable, boolean z2) {
        Intrinsics.m151744j(aWritable, "<this>");
        ByteChannel byteChannelM148487a = ByteChannelKt.m148487a(z2);
        aWritable.mo147599a(byteChannelM148487a);
        return byteChannelM148487a;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ByteWriteChannel m147714e(AWritable aWritable, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m147713d(aWritable, z2);
    }
}
