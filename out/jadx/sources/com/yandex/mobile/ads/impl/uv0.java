package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class uv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final wp1 f159614a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile tv0 f159615b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uv0$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22586a extends Lambda implements Function0<e22> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ g22 f159616b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f159617c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22586a(g22 g22Var, Context context) {
            super(0);
            this.f159616b = g22Var;
            this.f159617c = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.f159616b.mo135785a(this.f159617c);
        }
    }

    static {
        int i3 = wp1.f160607l;
        f159614a = wp1.C22708a.m142505a();
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final tv0 m141790a(@NotNull Context context, @NotNull g22 varioqubAdapterProvider, @NotNull InterfaceC22122nc appAdAnalyticsActivator) {
        Context applicationContext;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(varioqubAdapterProvider, "varioqubAdapterProvider");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        if (f159615b == null) {
            synchronized (tv0.f158986e) {
                try {
                    if (f159615b == null && (applicationContext = context.getApplicationContext()) != null) {
                        Intrinsics.m151741g(applicationContext);
                        f159615b = m141791a(applicationContext, varioqubAdapterProvider, f159614a.m142488a(context), appAdAnalyticsActivator);
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        tv0 tv0Var = f159615b;
        if (tv0Var != null) {
            return tv0Var;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX INFO: renamed from: a */
    private static tv0 m141791a(Context context, g22 g22Var, un1 un1Var, InterfaceC22122nc interfaceC22122nc) {
        boolean z2;
        jj1 jj1Var = new jj1(new rq1());
        hj1 hj1VarM139407a = new C22175od(jj1Var, interfaceC22122nc, C21263ad.m133919a()).m139407a(context);
        Lazy lazyB = LazyKt.m150666b(new C22586a(g22Var, context));
        if (un1Var != null) {
            z2 = un1Var.m141558t();
        }
        int i3 = xn0.f161007f;
        tv0 tv0Var = new tv0(hj1VarM139407a, lazyB, z2, xn0.C22772a.m142805a().m142804c());
        wn1 wn1Var = new wn1(tv0Var, jj1Var);
        int i4 = ao1.f150020d;
        new vn1(jj1Var, wn1Var, ao1.C21289a.m134064a()).m142102a();
        return tv0Var;
    }
}
