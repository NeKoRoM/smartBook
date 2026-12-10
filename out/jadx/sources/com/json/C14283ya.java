package com.json;

import com.json.mediationsdk.C13748d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ya */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/ya;", "Lcom/ironsource/dl;", "", "Lcom/ironsource/mediationsdk/d$a;", "input", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14283ya implements InterfaceC13402dl<String, C13748d.a> {
    @Override // com.json.InterfaceC13402dl
    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C13748d.a mo94304a(@NotNull String input) throws JSONException {
        Intrinsics.m151744j(input, "input");
        C13748d.a aVarM96247a = C13748d.m96246b().m96247a(new JSONObject(input));
        Intrinsics.m151743i(aVarM96247a, "getInstance().getAuction…sponse(JSONObject(input))");
        return aVarM96247a;
    }
}
