package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class w11 implements vk1<s11> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final va2 f160387a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z31 f160388b;

    public /* synthetic */ w11(Context context, hj1 hj1Var) {
        this(context, hj1Var, c71.m134734a(), new z31(context, hj1Var));
    }

    public w11(@NotNull Context context, @NotNull hj1 reporter, @NotNull va2 volleyNetworkResponseDecoder, @NotNull z31 nativeJsonParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(volleyNetworkResponseDecoder, "volleyNetworkResponseDecoder");
        Intrinsics.m151744j(nativeJsonParser, "nativeJsonParser");
        this.f160387a = volleyNetworkResponseDecoder;
        this.f160388b = nativeJsonParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final s11 m142277a(@NotNull String stringResponse) {
        Intrinsics.m151744j(stringResponse, "stringResponse");
        try {
            return this.f160388b.m143495a(stringResponse);
        } catch (n11 unused) {
            dl0.m135497b(new Object[0]);
            return null;
        } catch (JSONException unused2) {
            dl0.m135497b(new Object[0]);
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.vk1
    /* JADX INFO: renamed from: a */
    public final s11 mo137077a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        String strMo141969a = this.f160387a.mo141969a(networkResponse);
        if (strMo141969a == null || strMo141969a.length() == 0) {
            return null;
        }
        return m142277a(strMo141969a);
    }
}
