package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.json.JsonMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
final class ExtensionsKt$jacksonObjectMapper$1 extends Lambda implements Function1<JsonMapper.Builder, Unit> {

    /* JADX INFO: renamed from: g */
    public static final ExtensionsKt$jacksonObjectMapper$1 f71635g = new ExtensionsKt$jacksonObjectMapper$1();

    ExtensionsKt$jacksonObjectMapper$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m65721b(JsonMapper.Builder jsonMapper) {
        Intrinsics.m151744j(jsonMapper, "$this$jsonMapper");
        jsonMapper.m63492b(ExtensionsKt.m65717c(null, 1, null));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m65721b((JsonMapper.Builder) obj);
        return Unit.f175455a;
    }
}
