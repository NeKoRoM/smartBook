package com.yandex.mobile.ads.impl;

import android.graphics.RectF;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y30 implements dm0 {

    /* JADX INFO: renamed from: b */
    private final int f161250b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final RectF f161251c;

    public y30(int i3, @Nullable RectF rectF) {
        this.f161250b = i3;
        this.f161251c = rectF;
    }

    @Override // com.yandex.mobile.ads.impl.dm0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134789a() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        Integer numValueOf = Integer.valueOf(this.f161250b);
        RectF rectF = this.f161251c;
        return C22666w0.m142272a(new Object[]{numValueOf, rectF != null ? C22666w0.m142272a(new Object[]{Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.width()), Float.valueOf(rectF.height())}, 4, "{x:%s,y:%s,width:%s,height:%s}", "format(...)") : null}, 2, "exposure:{exposedPercentage:%s,visibleRectangle:%s,occlusionRectangles:[]}", "format(...)");
    }
}
