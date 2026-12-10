package com.kursx.smartbook.server.exception;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/CheckInternetConnection;", "Ljava/io/IOException;", "e", "<init>", "(Ljava/io/IOException;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CheckInternetConnection extends IOException {
    /* JADX WARN: Multi-variable type inference failed */
    public CheckInternetConnection() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CheckInternetConnection(IOException iOException) {
        super(iOException);
    }

    public /* synthetic */ CheckInternetConnection(IOException iOException, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : iOException);
    }
}
