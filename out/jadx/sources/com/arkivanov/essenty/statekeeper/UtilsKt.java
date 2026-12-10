package com.arkivanov.essenty.statekeeper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lkotlinx/serialization/json/Json;", "a", "Lkotlinx/serialization/json/Json;", "()Lkotlinx/serialization/json/Json;", "essentyJson", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: a */
    private static final Json f61835a = JsonKt.m160446b(null, new Function1<JsonBuilder, Unit>() { // from class: com.arkivanov.essenty.statekeeper.UtilsKt$essentyJson$1
        /* JADX INFO: renamed from: b */
        public final void m55190b(JsonBuilder Json) {
            Intrinsics.m151744j(Json, "$this$Json");
            Json.m160382c(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m55190b((JsonBuilder) obj);
            return Unit.f175455a;
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final Json m55189a() {
        return f61835a;
    }
}
