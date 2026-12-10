package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class uj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f159242a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final kh0 f159243b;

    /* JADX INFO: renamed from: c */
    private final Context f159244c;

    public /* synthetic */ uj0(Context context, lo1 lo1Var) {
        this(context, lo1Var, new kh0());
    }

    @JvmOverloads
    public uj0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull kh0 adBreakPositionParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adBreakPositionParser, "adBreakPositionParser");
        this.f159242a = sdkEnvironmentModule;
        this.f159243b = adBreakPositionParser;
        this.f159244c = context.getApplicationContext();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22577uq m141441a(@NotNull C21764i2 adBreak, @NotNull List<v32> videoAds) {
        C22645vq c22645vqM138218a;
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAds, "videoAds");
        String strM137185c = adBreak.m137185c();
        if (strM137185c != null && (c22645vqM138218a = this.f159243b.m138218a(adBreak.m137188f())) != null) {
            long jM139413a = oe0.m139413a();
            zj0 zj0Var = new zj0(c22645vqM138218a, jM139413a, new xs1(), new h42(), new uh0());
            Context context = this.f159244c;
            Intrinsics.m151743i(context, "context");
            ArrayList arrayListM138804a = new m42(context, zj0Var).m138804a(videoAds);
            if (!arrayListM138804a.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(arrayListM138804a, 10));
                Iterator it = arrayListM138804a.iterator();
                while (it.hasNext()) {
                    arrayList.add((tj0) ((i42) it.next()).m137222d());
                }
                return new C22577uq(this.f159242a, arrayListM138804a, arrayList, strM137185c, adBreak, c22645vqM138218a, jM139413a);
            }
        }
        return null;
    }
}
