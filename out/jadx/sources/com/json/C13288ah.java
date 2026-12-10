package com.json;

import com.json.mediationsdk.utils.IronSourceAES;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ah */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/ah;", "", "Lorg/json/JSONObject;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13288ah {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13288ah f99289a = new C13288ah();

    private C13288ah() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final JSONObject m93542a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("data", IronSourceAES.encode(C14246xa.m98926b().m98928c(), new C14326zg().m99143a().toString()));
        Intrinsics.m151743i(jSONObjectPut, "InitProvider()\n        .…ATA_KEY, encryptedData) }");
        return jSONObjectPut;
    }
}
