package io.ktor.client.engine.cio;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/client/engine/cio/ClientClosedException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "cause", "", "(Ljava/lang/Throwable;)V", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ClientClosedException extends IllegalStateException {
    /* JADX WARN: Multi-variable type inference failed */
    public ClientClosedException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ClientClosedException(Throwable th) {
        super("Client already closed", th);
    }

    public /* synthetic */ ClientClosedException(Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : th);
    }
}
