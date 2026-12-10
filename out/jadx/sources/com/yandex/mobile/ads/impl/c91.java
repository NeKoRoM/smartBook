package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.video.models.p345ad.JavaScriptResource;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c91 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static n32 m134747a(@NotNull f32 verification) throws g32, IllegalArgumentException {
        Intrinsics.m151744j(verification, "verification");
        JavaScriptResource javaScriptResourceM136079b = verification.m136079b();
        if (javaScriptResourceM136079b == null || !Intrinsics.m151739e(javaScriptResourceM136079b.getApiFramework(), CampaignEx.KEY_OMID)) {
            throw new g32(verification, g32.EnumC21647a.f152651c);
        }
        try {
            URL url = new URL(javaScriptResourceM136079b.getUrl());
            String strM136081d = verification.m136081d();
            String strM136080c = verification.m136080c();
            if (strM136080c == null || strM136080c.length() == 0) {
                n32 n32VarM139019a = n32.m139019a(url);
                Intrinsics.m151741g(n32VarM139019a);
                return n32VarM139019a;
            }
            n32 n32VarM139018a = n32.m139018a(strM136081d, url, strM136080c);
            Intrinsics.m151741g(n32VarM139018a);
            return n32VarM139018a;
        } catch (MalformedURLException unused) {
            throw new g32(verification, g32.EnumC21647a.f152652d);
        }
    }
}
