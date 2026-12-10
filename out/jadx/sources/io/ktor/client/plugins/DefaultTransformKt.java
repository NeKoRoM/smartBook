package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "", "a", "(Lio/ktor/client/HttpClient;)V", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DefaultTransformKt {
    /* JADX INFO: renamed from: a */
    public static final void m146286a(HttpClient httpClient) {
        Intrinsics.m151744j(httpClient, "<this>");
        httpClient.getRequestPipeline().m148260l(HttpRequestPipeline.INSTANCE.m146757b(), new DefaultTransformKt$defaultTransformers$1(null));
        httpClient.getResponsePipeline().m148260l(HttpResponsePipeline.INSTANCE.m146808a(), new DefaultTransformKt$defaultTransformers$2(null));
        DefaultTransformersJvmKt.m146292b(httpClient);
    }
}
