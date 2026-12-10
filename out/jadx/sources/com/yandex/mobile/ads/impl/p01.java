package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class p01 extends AbstractC22839yh<s11> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p01(@NotNull Context context, @NotNull vj1<s11> requestPolicy, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull String query, @NotNull AbstractC22190oi.a<C21976l7<s11>> listener, @NotNull i11 responseParserCreator, @NotNull r11 nativeAdRequestReporter) {
        super(context, adConfiguration, url, query, responseParserCreator, listener, nativeAdRequestReporter, null, 896);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(responseParserCreator, "responseParserCreator");
        Intrinsics.m151744j(nativeAdRequestReporter, "nativeAdRequestReporter");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.AbstractC22839yh
    /* JADX INFO: renamed from: b */
    protected final boolean mo139725b(@NotNull d71 networkResponse, int i3) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        if (200 == i3) {
            Intrinsics.m151744j(networkResponse, "networkResponse");
            byte[] bArr = networkResponse.f151317b;
            if (bArr != null) {
                if (!(!(bArr.length == 0))) {
                    if (204 != i3) {
                        return false;
                    }
                }
            } else if (204 != i3) {
                return false;
            }
        } else if (204 != i3) {
            return false;
        }
        return true;
    }
}
