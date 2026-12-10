package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qu */
/* JADX INFO: loaded from: classes12.dex */
final class C22340qu extends Lambda implements Function1<JsonBuilder, Unit> {

    /* JADX INFO: renamed from: b */
    public static final C22340qu f157433b = new C22340qu();

    C22340qu() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.m151744j(Json, "$this$Json");
        Json.m160385f(true);
        return Unit.f175455a;
    }
}
