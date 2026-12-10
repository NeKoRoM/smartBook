package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.KtorDsl;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@KtorDsl
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/client/plugins/api/ClientHook;", "HookHandler", "", "Lio/ktor/client/HttpClient;", "client", "handler", "", "a", "(Lio/ktor/client/HttpClient;Ljava/lang/Object;)V", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface ClientHook<HookHandler> {
    /* JADX INFO: renamed from: a */
    void mo146449a(HttpClient client, Object handler);
}
