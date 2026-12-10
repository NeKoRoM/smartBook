package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.og */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C22185og {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Set m139429a(@NotNull C21563er nativeAdAssets) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Set setB = SetsKt.m151239b();
        if (nativeAdAssets.m135888a() != null) {
            setB.add(IronSourceSegment.AGE);
        }
        if (nativeAdAssets.m135889b() != null) {
            setB.add("body");
        }
        if (nativeAdAssets.m135890c() != null) {
            setB.add("call_to_action");
        }
        if (nativeAdAssets.m135891d() != null) {
            setB.add(C14170v8.i.f104218D);
        }
        if (nativeAdAssets.m135892e() != null) {
            setB.add("favicon");
        }
        if (nativeAdAssets.m135894g() != null) {
            setB.add("icon");
        }
        if (nativeAdAssets.m135895h() != null) {
            setB.add(C14170v8.h.f104142I0);
        }
        if (nativeAdAssets.m135896i() != null) {
            setB.add(C14170v8.h.f104142I0);
        }
        if (nativeAdAssets.m135897j() != null) {
            setB.add("price");
        }
        if (nativeAdAssets.m135898k() != null) {
            setB.add(CampaignEx.JSON_KEY_STAR);
        }
        if (nativeAdAssets.m135899l() != null) {
            setB.add("review_count");
        }
        if (nativeAdAssets.m135900m() != null) {
            setB.add("sponsored");
        }
        if (nativeAdAssets.m135901n() != null) {
            setB.add("title");
        }
        if (nativeAdAssets.m135902o() != null) {
            setB.add("warning");
        }
        if (nativeAdAssets.m135893f()) {
            setB.add("feedback");
        }
        return SetsKt.m151238a(setB);
    }
}
