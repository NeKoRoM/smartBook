package ru.yoomoney.sdk.auth.api.account.emailChange.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.deserializer.a */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class C26143a {
    /* JADX INFO: renamed from: a */
    public static boolean m166006a(JsonElement jsonElement, String str, Type type, String str2, JsonDeserializationContext jsonDeserializationContext, String str3, String str4) {
        Intrinsics.m151744j(jsonElement, str);
        Intrinsics.m151744j(type, str2);
        Intrinsics.m151744j(jsonDeserializationContext, str3);
        return jsonElement.m87124e().m87132p(str4);
    }
}
