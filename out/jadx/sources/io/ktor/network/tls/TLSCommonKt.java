package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.sockets.Connection;
import io.ktor.network.sockets.Socket;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/sockets/Connection;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/network/tls/TLSConfig;", "config", "Lio/ktor/network/sockets/Socket;", "a", "(Lio/ktor/network/sockets/Connection;Lkotlin/coroutines/CoroutineContext;Lio/ktor/network/tls/TLSConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lio/ktor/network/tls/TLSConfigBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/Connection;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSCommonKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m147905a(Connection connection, CoroutineContext coroutineContext, TLSConfig tLSConfig, Continuation continuation) throws IOException {
        TLSCommonKt$tls$3 tLSCommonKt$tls$3;
        if (continuation instanceof TLSCommonKt$tls$3) {
            tLSCommonKt$tls$3 = (TLSCommonKt$tls$3) continuation;
            int i3 = tLSCommonKt$tls$3.f168862n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSCommonKt$tls$3.f168862n = i3 - Integer.MIN_VALUE;
            } else {
                tLSCommonKt$tls$3 = new TLSCommonKt$tls$3(continuation);
            }
        } else {
            tLSCommonKt$tls$3 = new TLSCommonKt$tls$3(continuation);
        }
        TLSCommonKt$tls$3 tLSCommonKt$tls$4 = tLSCommonKt$tls$3;
        Object objM147904a = tLSCommonKt$tls$4.f168861m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSCommonKt$tls$4.f168862n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM147904a);
                Socket socket = connection.getSocket();
                ByteReadChannel input = connection.getInput();
                ByteWriteChannel output = connection.getOutput();
                tLSCommonKt$tls$4.f168860l = connection;
                tLSCommonKt$tls$4.f168862n = 1;
                objM147904a = TLSClientSessionJvmKt.m147904a(socket, input, output, tLSConfig, coroutineContext, tLSCommonKt$tls$4);
                if (objM147904a == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                connection = (Connection) tLSCommonKt$tls$4.f168860l;
                ResultKt.m150695b(objM147904a);
            }
            return (Socket) objM147904a;
        } catch (Throwable th) {
            connection.getInput().mo148462m(th);
            connection.getOutput().mo148451f(th);
            connection.getSocket().close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m147906b(Connection connection, CoroutineContext coroutineContext, Function1 function1, Continuation continuation) {
        TLSConfigBuilder tLSConfigBuilder = new TLSConfigBuilder();
        function1.invoke(tLSConfigBuilder);
        return m147905a(connection, coroutineContext, tLSConfigBuilder.m147914a(), continuation);
    }
}
