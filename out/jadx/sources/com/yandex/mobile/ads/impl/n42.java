package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n42 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f155795b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile n42 f155796c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f155797d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wj1 f155798a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n42$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22108a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static n42 m139034a(@NotNull Context context) {
            n42 n42Var;
            Intrinsics.m151744j(context, "context");
            n42 n42Var2 = n42.f155796c;
            if (n42Var2 != null) {
                return n42Var2;
            }
            synchronized (n42.f155795b) {
                n42Var = n42.f155796c;
                if (n42Var == null) {
                    n42Var = new n42(dd2.m135434a(context, 1));
                    n42.f155796c = n42Var;
                }
            }
            return n42Var;
        }
    }

    public n42(@NotNull wj1 requestQueue) {
        Intrinsics.m151744j(requestQueue, "requestQueue");
        this.f155798a = requestQueue;
    }

    /* JADX INFO: renamed from: a */
    public final void m139031a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull oa2 requestConfiguration, @NotNull Object requestTag, @NotNull qa2 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        C22816y6 c22816y6 = new C22816y6();
        ra2 ra2Var = new ra2();
        qj1 qj1Var = new qj1();
        this.f155798a.m142443a(new pa2(c22816y6, ra2Var, qj1Var, new C22771xn(qj1Var), new x10(), new rq1()).m139762a(context, adConfiguration, requestConfiguration, requestTag, requestListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m139032a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull u22 requestConfiguration, @NotNull Object requestTag, @NotNull n22 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        yg1 yg1Var = new yg1();
        qj1 qj1Var = new qj1();
        this.f155798a.m142443a(new v22(yg1Var, qj1Var, new C22771xn(qj1Var), new rq1()).m141867a(context, adConfiguration, requestConfiguration, requestTag, requestListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m139033a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull v32 wrapperAd, @NotNull s52 reportParametersProvider, @NotNull nc2 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(requestListener, "requestListener");
        String strM141884k = wrapperAd.m141884k();
        if (strM141884k == null) {
            strM141884k = "";
        }
        this.f155798a.m142443a(new c32(context, adConfiguration, strM141884k, new za2(requestListener), wrapperAd, new vc2(reportParametersProvider), new p22(context, adConfiguration.m136573q().mo138625b())));
    }
}
