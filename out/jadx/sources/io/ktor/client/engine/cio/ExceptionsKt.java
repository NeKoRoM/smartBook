package io.ktor.client.engine.cio;

import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import io.ktor.util.ThrowableKt;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "Lio/ktor/client/request/HttpRequestData;", "request", "a", "(Ljava/lang/Throwable;Lio/ktor/client/request/HttpRequestData;)Ljava/lang/Throwable;", "ktor-client-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ExceptionsKt {
    /* JADX INFO: renamed from: a */
    public static final Throwable m146233a(Throwable th, HttpRequestData request) {
        Intrinsics.m151744j(th, "<this>");
        Intrinsics.m151744j(request, "request");
        Throwable cause = th.getCause();
        Throwable thM146438c = (cause != null ? ThrowableKt.m148171a(cause) : null) instanceof SocketTimeoutException ? HttpTimeoutKt.m146438c(request, th.getCause()) : th.getCause();
        return thM146438c == null ? th : thM146438c;
    }
}
