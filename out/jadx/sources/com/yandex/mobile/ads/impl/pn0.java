package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class pn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156798a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f156799b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22123nd f156800c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final jw0 f156801d;

    public /* synthetic */ pn0(Context context, C21645g3 c21645g3) {
        this(context, c21645g3, new C22123nd(), jw0.f154329e.m137867a());
    }

    public pn0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22123nd appMetricaIntegrationValidator, @NotNull jw0 mobileAdsIntegrationValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(appMetricaIntegrationValidator, "appMetricaIntegrationValidator");
        Intrinsics.m151744j(mobileAdsIntegrationValidator, "mobileAdsIntegrationValidator");
        this.f156798a = context;
        this.f156799b = adConfiguration;
        this.f156800c = appMetricaIntegrationValidator;
        this.f156801d = mobileAdsIntegrationValidator;
    }

    /* JADX INFO: renamed from: a */
    private final List<C22224p3> m139844a() {
        C22224p3 c22224p3M140993a;
        C22224p3 c22224p3M140993a2;
        try {
            this.f156800c.m139114a();
            c22224p3M140993a = null;
        } catch (nk0 e3) {
            int i3 = C22485t6.f158671y;
            c22224p3M140993a = C22485t6.m140993a(e3.getMessage(), e3.m139187a());
        }
        try {
            this.f156801d.m137866a(this.f156798a);
            c22224p3M140993a2 = null;
        } catch (nk0 e4) {
            int i4 = C22485t6.f158671y;
            c22224p3M140993a2 = C22485t6.m140993a(e4.getMessage(), e4.m139187a());
        }
        return CollectionsKt.m151047s(c22224p3M140993a, c22224p3M140993a2, this.f156799b.m136556c() == null ? C22485t6.m140997e() : null, this.f156799b.m136541a() == null ? C22485t6.m141010r() : null);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C22224p3 m139845b() {
        List listT0 = CollectionsKt.m151106T0(m139844a(), CollectionsKt.m151046r(this.f156799b.m136574r() == null ? C22485t6.m140996d() : null));
        String strM137087a = this.f156799b.m136554b().m137087a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22224p3) it.next()).m139732d());
        }
        C22478t3.m140946a(strM137087a, arrayList);
        return (C22224p3) CollectionsKt.m151152w0(listT0);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C22224p3 m139846c() {
        return (C22224p3) CollectionsKt.m151152w0(m139844a());
    }
}
