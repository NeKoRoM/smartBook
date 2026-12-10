package com.kursx.smartbook.server.exception;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/NetworkException;", "Ljava/io/IOException;", "e", "<init>", "(Ljava/io/IOException;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NetworkException extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(IOException e3) {
        super(e3);
        Intrinsics.m151744j(e3, "e");
    }
}
