package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class aw1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22629vh f150104a;

    public /* synthetic */ aw1() {
        this(new C22629vh());
    }

    public aw1(@NotNull C22629vh base64Encoder) {
        Intrinsics.m151744j(base64Encoder, "base64Encoder");
        this.f150104a = base64Encoder;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m134104a(@NotNull Context context, @NotNull String body) {
        y10 y10VarM141557s;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(body, "body");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a == null || (y10VarM141557s = un1VarM142488a.m141557s()) == null) {
            y10VarM141557s = y10.f161177c;
        }
        yv0 yv0Var = new yv0(y10VarM141557s.m142951c(), y10VarM141557s.m142950b());
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        byte[] bArrM143352a = yv0Var.m143352a(bytes);
        if (bArrM143352a == null) {
            return null;
        }
        this.f150104a.getClass();
        return C22629vh.m142002a(bArrM143352a);
    }
}
