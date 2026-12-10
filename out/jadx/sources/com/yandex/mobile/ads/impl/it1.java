package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class it1 extends z11 {

    /* JADX INFO: renamed from: e */
    @NotNull
    private final d31 f153921e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final wp1 f153922f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(@NotNull Context context, @NotNull d31 nativeCompositeAd, @NotNull dt1 assetsValidator, @NotNull wp1 sdkSettings, @NotNull C21976l7 adResponse) {
        super(context, assetsValidator, adResponse);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeCompositeAd, "nativeCompositeAd");
        Intrinsics.m151744j(assetsValidator, "assetsValidator");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f153921e = nativeCompositeAd;
        this.f153922f = sdkSettings;
    }

    @Override // com.yandex.mobile.ads.impl.z11
    @NotNull
    /* JADX INFO: renamed from: a */
    public final c22 mo137595a(@NotNull Context context, @NotNull c22.EnumC21385a status, boolean z2, int i3) {
        int iM138309d;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(status, "status");
        if (status == c22.EnumC21385a.f150742c) {
            Intrinsics.m151744j(context, "context");
            List<t31> listB0 = CollectionsKt.m151083b0(this.f153921e.m135219e(), t31.class);
            if ((listB0 instanceof Collection) && listB0.isEmpty()) {
                status = c22.EnumC21385a.f150746g;
            } else {
                for (t31 t31Var : listB0) {
                    a51 nativeAdValidator = t31Var.m140960f();
                    q61 nativeVisualBlock = t31Var.m140961g();
                    Intrinsics.m151744j(context, "context");
                    Intrinsics.m151744j(nativeAdValidator, "nativeAdValidator");
                    Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
                    un1 un1VarM142488a = this.f153922f.m142488a(context);
                    boolean z3 = un1VarM142488a == null || un1VarM142488a.m141518W();
                    Iterator<kr1> it = nativeVisualBlock.m139978e().iterator();
                    do {
                        if (it.hasNext()) {
                            iM138309d = z3 ? it.next().m138309d() : i3;
                        }
                    } while ((z2 ? nativeAdValidator.mo133837b(context, iM138309d) : nativeAdValidator.mo133834a(context, iM138309d)).m134693b() == c22.EnumC21385a.f150742c);
                }
                status = c22.EnumC21385a.f150746g;
            }
        }
        return new c22(status);
    }

    @Override // com.yandex.mobile.ads.impl.z11
    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Pair<c22.EnumC21385a, String> mo137596a(@NotNull Context context, int i3, boolean z2, boolean z3) {
        Intrinsics.m151744j(context, "context");
        un1 un1VarM142488a = this.f153922f.m142488a(context);
        return (un1VarM142488a == null || un1VarM142488a.m141518W()) ? super.mo137596a(context, i3, z2, z3) : new Pair<>(c22.EnumC21385a.f150742c, null);
    }
}
