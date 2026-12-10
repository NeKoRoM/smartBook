package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final va2 f156561a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final d32 f156562b;

    public /* synthetic */ p22(Context context, hj1 hj1Var) {
        this(context, hj1Var, c71.m134734a(), new d32(context, hj1Var));
    }

    @JvmOverloads
    public p22(@NotNull Context context, @NotNull hj1 reporter, @NotNull va2 volleyNetworkResponseDecoder, @NotNull d32 vastXmlParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(volleyNetworkResponseDecoder, "volleyNetworkResponseDecoder");
        Intrinsics.m151744j(vastXmlParser, "vastXmlParser");
        this.f156561a = volleyNetworkResponseDecoder;
        this.f156562b = vastXmlParser;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final m22 m139728a(@NotNull d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        String strMo141969a = this.f156561a.mo141969a(networkResponse);
        if (strMo141969a != null && strMo141969a.length() != 0) {
            try {
                h22 h22VarM135220a = this.f156562b.m135220a(strMo141969a);
                if (h22VarM135220a != null) {
                    Map<String, String> responseHeaders = networkResponse.f151318c;
                    if (responseHeaders != null) {
                        rd0 httpHeader = rd0.f157646J;
                        int i3 = kb0.f154571b;
                        Intrinsics.m151744j(responseHeaders, "responseHeaders");
                        Intrinsics.m151744j(httpHeader, "httpHeader");
                        String strM138112a = kb0.m138112a(responseHeaders, httpHeader);
                        if (strM138112a == null || !Boolean.parseBoolean(strM138112a)) {
                            strMo141969a = null;
                        }
                    } else {
                        strMo141969a = null;
                    }
                    return new m22(h22VarM135220a, strMo141969a);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
