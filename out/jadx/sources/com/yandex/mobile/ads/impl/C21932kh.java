package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.div2.DivData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kh */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C21932kh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f154658a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k00 f154659b;

    public /* synthetic */ C21932kh(C21645g3 c21645g3) {
        this(c21645g3, new k00());
    }

    public C21932kh(@NotNull C21645g3 adConfiguration, @NotNull k00 divKitIntegrationValidator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divKitIntegrationValidator, "divKitIntegrationValidator");
        this.f154658a = adConfiguration;
        this.f154659b = divKitIntegrationValidator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21869jh m138217a(@NotNull Context context, @NotNull k11 nativeAdPrivate) {
        d00 d00Var;
        Object next;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        this.f154659b.getClass();
        if (k00.m137888a(context)) {
            List<d00> listMo135218c = nativeAdPrivate.mo135218c();
            if (listMo135218c != null) {
                Iterator<T> it = listMo135218c.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.m151739e(((d00) next).m135177e(), EnumC22216oy.f156524c.m139718a()));
                d00Var = (d00) next;
            } else {
                d00Var = null;
            }
            if (d00Var != null) {
                DivData divDataM135174b = d00Var.m135174b();
                C21645g3 c21645g3 = this.f154658a;
                C21442cz c21442cz = new C21442cz();
                return new C21869jh(divDataM135174b, c21645g3, c21442cz, new C22471sz(), new C21378bz(c21442cz, c21645g3.m136573q().mo138625b(), new lt1()), new sm0());
            }
        }
        return null;
    }
}
