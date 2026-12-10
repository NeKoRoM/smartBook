package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlinx/serialization/json/Json;", "from", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonBuilder;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "a", "(Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/json/Json;", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JsonKt {
    /* JADX INFO: renamed from: a */
    public static final Json m160445a(Json from, Function1 builderAction) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(builderAction, "builderAction");
        JsonBuilder jsonBuilder = new JsonBuilder(from);
        builderAction.invoke(jsonBuilder);
        return new JsonImpl(jsonBuilder.m160380a(), jsonBuilder.getSerializersModule());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Json m160446b(Json json, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            json = Json.INSTANCE;
        }
        return m160445a(json, function1);
    }
}
