package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class sv1 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C22141nq m140883a(@NotNull Context context, int i3) {
        InterfaceC22004lh c21880jp;
        InterfaceC22004lh c21880jp2;
        Intrinsics.m151744j(context, "context");
        int i4 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        EnumC22373rh.a aVar = EnumC22373rh.f157746c;
        EnumC22373rh bannerSizeCalculationType = null;
        String strM141544l = un1VarM142488a != null ? un1VarM142488a.m141544l() : null;
        aVar.getClass();
        for (EnumC22373rh enumC22373rh : EnumC22373rh.values()) {
            if (Intrinsics.m151739e(enumC22373rh.m140334a(), strM141544l)) {
                bannerSizeCalculationType = enumC22373rh;
                break;
            }
        }
        if (bannerSizeCalculationType == null) {
            bannerSizeCalculationType = EnumC22373rh.f157747d;
        }
        n91 n91Var = n91.f155839d;
        Intrinsics.m151744j(bannerSizeCalculationType, "bannerSizeCalculationType");
        int iOrdinal = bannerSizeCalculationType.ordinal();
        if (iOrdinal == 0) {
            c21880jp = new C21880jp();
        } else if (iOrdinal == 1) {
            c21880jp = new gh1();
        } else if (iOrdinal == 2) {
            c21880jp = new an1();
        } else if (iOrdinal == 3) {
            c21880jp = new bn1();
        } else {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            c21880jp = new mu0();
        }
        int iMo134035a = c21880jp.mo134035a(context, i3, n91Var);
        ms1.EnumC22089a enumC22089a = ms1.EnumC22089a.f155693e;
        t70 t70Var = new t70(i3, iMo134035a, enumC22089a);
        n91 n91Var2 = n91.f155838c;
        Intrinsics.m151744j(bannerSizeCalculationType, "bannerSizeCalculationType");
        int iOrdinal2 = bannerSizeCalculationType.ordinal();
        if (iOrdinal2 == 0) {
            c21880jp2 = new C21880jp();
        } else if (iOrdinal2 == 1) {
            c21880jp2 = new gh1();
        } else if (iOrdinal2 == 2) {
            c21880jp2 = new an1();
        } else if (iOrdinal2 == 3) {
            c21880jp2 = new bn1();
        } else {
            if (iOrdinal2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            c21880jp2 = new mu0();
        }
        t70 t70Var2 = new t70(i3, c21880jp2.mo134035a(context, i3, n91Var2), enumC22089a);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151741g(applicationContext);
        return new C22141nq(new s91(applicationContext, t70Var, t70Var2));
    }
}
