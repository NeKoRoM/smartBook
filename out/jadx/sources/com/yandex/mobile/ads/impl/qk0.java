package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class qk0 implements ab2<C21503dv> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uk1<String> f157340a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Json f157341b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ua2 f157342c;

    public qk0(@NotNull cw1 stringResponseParser, @NotNull Json jsonParser, @NotNull ua2 responseMapper) {
        Intrinsics.m151744j(stringResponseParser, "stringResponseParser");
        Intrinsics.m151744j(jsonParser, "jsonParser");
        Intrinsics.m151744j(responseMapper, "responseMapper");
        this.f157340a = stringResponseParser;
        this.f157341b = jsonParser;
        this.f157342c = responseMapper;
    }

    @Override // com.yandex.mobile.ads.impl.ab2
    /* JADX INFO: renamed from: a */
    public final C21503dv mo133902a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        this.f157342c.getClass();
        String strMo135094a = this.f157340a.mo135094a(ua2.m141382a(networkResponse));
        if (strMo135094a == null || StringsKt.m158041n0(strMo135094a)) {
            return null;
        }
        Json json = this.f157341b;
        json.getSerializersModule();
        return (C21503dv) json.mo159885d(C21503dv.Companion.serializer(), strMo135094a);
    }
}
