package com.yandex.div.internal.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/internal/util/JsonArray;", "Lcom/yandex/div/internal/util/JsonNode;", "Lorg/json/JSONArray;", "value", "<init>", "(Lorg/json/JSONArray;)V", "", "a", "()Ljava/lang/String;", "Lorg/json/JSONArray;", "getValue", "()Lorg/json/JSONArray;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class JsonArray extends JsonNode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final JSONArray value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonArray(JSONArray value) {
        super(null);
        Intrinsics.m151744j(value, "value");
        this.value = value;
    }

    @Override // com.yandex.div.internal.util.JsonNode
    /* JADX INFO: renamed from: a */
    public String mo123533a() {
        String string = this.value.toString();
        Intrinsics.m151743i(string, "value.toString()");
        return string;
    }
}
