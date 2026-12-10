package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import com.json.C14170v8;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@JvmName
public final class r92 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final n92 m140279a(@NotNull CustomizableMediaView customizableMediaView, @NotNull String mediaType) {
        eq0 eq0Var;
        eq0 eq0Var2;
        Intrinsics.m151744j(customizableMediaView, "<this>");
        Intrinsics.m151744j(mediaType, "mediaType");
        ViewGroup.LayoutParams layoutParams = customizableMediaView.getLayoutParams();
        Integer numValueOf = layoutParams != null ? Integer.valueOf(v02.m141807a(layoutParams.width)) : null;
        ViewGroup.LayoutParams layoutParams2 = customizableMediaView.getLayoutParams();
        Integer numValueOf2 = layoutParams2 != null ? Integer.valueOf(v02.m141807a(layoutParams2.height)) : null;
        int iM141807a = v02.m141807a(View.MeasureSpec.getSize(customizableMediaView.getWidthMeasureSpec()));
        int iM141807a2 = v02.m141807a(View.MeasureSpec.getSize(customizableMediaView.getHeightMeasureSpec()));
        int mode = View.MeasureSpec.getMode(customizableMediaView.getWidthMeasureSpec());
        if (mode != Integer.MIN_VALUE) {
            eq0Var = (mode == 0 || mode != 1073741824) ? eq0.f152048d : eq0.f152046b;
        } else {
            eq0Var = eq0.f152047c;
        }
        int mode2 = View.MeasureSpec.getMode(customizableMediaView.getHeightMeasureSpec());
        if (mode2 != Integer.MIN_VALUE) {
            eq0Var2 = (mode2 == 0 || mode2 != 1073741824) ? eq0.f152048d : eq0.f152046b;
        } else {
            eq0Var2 = eq0.f152047c;
        }
        return new n92(new m92(v02.m141807a(customizableMediaView.getWidth()), v02.m141807a(customizableMediaView.getHeight())), new xm0(numValueOf, numValueOf2), new cq0(new dq0(iM141807a, eq0Var), new dq0(iM141807a2, eq0Var2)), MapsKt.m151210o(TuplesKt.m150704a("asset", C14170v8.h.f104142I0), TuplesKt.m150704a("media_type", mediaType)));
    }
}
