package io.ktor.client.engine.cio;

import io.ktor.client.engine.HttpClientEngineFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/client/engine/cio/CIO;", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lio/ktor/client/engine/cio/CIOEngineConfig;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIO implements HttpClientEngineFactory<CIOEngineConfig> {

    /* JADX INFO: renamed from: a */
    public static final CIO f166488a = new CIO();

    static {
        LoaderJvmKt.m146234a();
    }

    private CIO() {
    }

    public String toString() {
        return "CIO";
    }
}
