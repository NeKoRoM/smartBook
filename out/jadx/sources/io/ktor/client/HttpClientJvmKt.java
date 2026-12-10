package io.ktor.client;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.engine.HttpClientEngineFactory;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"", "Lio/ktor/client/HttpClientEngineContainer;", "a", "Ljava/util/List;", "engines", "Lio/ktor/client/engine/HttpClientEngineFactory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/engine/HttpClientEngineFactory;", "FACTORY", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpClientJvmKt {

    /* JADX INFO: renamed from: a */
    private static final List f166386a;

    /* JADX INFO: renamed from: b */
    private static final HttpClientEngineFactory f166387b;

    static {
        HttpClientEngineFactory factory;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(HttpClientEngineContainer.class, HttpClientEngineContainer.class.getClassLoader());
        Intrinsics.m151743i(serviceLoaderLoad, "load(it, it.classLoader)");
        List listO1 = CollectionsKt.m151137o1(serviceLoaderLoad);
        f166386a = listO1;
        HttpClientEngineContainer httpClientEngineContainer = (HttpClientEngineContainer) CollectionsKt.m151152w0(listO1);
        if (httpClientEngineContainer == null || (factory = httpClientEngineContainer.getFactory()) == null) {
            throw new IllegalStateException("Failed to find HTTP client engine implementation in the classpath: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
        }
        f166387b = factory;
    }
}
