package io.ktor.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
final class HttpClientJvmKt$HttpClient$1 extends Lambda implements Function1<HttpClientConfig<?>, Unit> {

    /* JADX INFO: renamed from: g */
    public static final HttpClientJvmKt$HttpClient$1 f166388g = new HttpClientJvmKt$HttpClient$1();

    HttpClientJvmKt$HttpClient$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146101b(HttpClientConfig httpClientConfig) {
        Intrinsics.m151744j(httpClientConfig, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146101b((HttpClientConfig) obj);
        return Unit.f175455a;
    }
}
