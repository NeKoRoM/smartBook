package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonDeserializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/fasterxml/jackson/databind/JsonDeserializer;", "", "singleton", "Lcom/fasterxml/jackson/module/kotlin/KotlinObjectSingletonDeserializer;", "a", "(Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;)Lcom/fasterxml/jackson/module/kotlin/KotlinObjectSingletonDeserializer;", "jackson-module-kotlin"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinObjectSingletonDeserializerKt {
    /* JADX INFO: renamed from: a */
    public static final KotlinObjectSingletonDeserializer m65771a(JsonDeserializer jsonDeserializer, Object singleton) {
        Intrinsics.m151744j(jsonDeserializer, "<this>");
        Intrinsics.m151744j(singleton, "singleton");
        return new KotlinObjectSingletonDeserializer(singleton, jsonDeserializer);
    }
}
