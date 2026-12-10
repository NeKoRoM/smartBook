package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nd */
/* JADX INFO: loaded from: classes12.dex */
public final class C22123nd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r32 f155868a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22884zc f155869b;

    public /* synthetic */ C22123nd() {
        this(new r32(), C21263ad.m133919a());
    }

    public C22123nd(@NotNull r32 versionNameParser, @NotNull InterfaceC22884zc appMetricaAdapter) {
        Intrinsics.m151744j(versionNameParser, "versionNameParser");
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        this.f155868a = versionNameParser;
        this.f155869b = appMetricaAdapter;
    }

    /* JADX INFO: renamed from: a */
    private static String m139113a(String str) {
        return "Incorrect AppMetrica Version. The minimum supported version of AppMetrica SDK is 7.2.1 (inclusive) and the maximum supported version is 8.0.0 (exclusive). And the current version of AppMetrica SDK is " + str;
    }

    /* JADX INFO: renamed from: a */
    public final void m139114a() throws nk0 {
        String strMo141052a = this.f155869b.mo141052a();
        if (strMo141052a == null) {
            throw new nk0("Incorrect AppMetrica Integration. The minimum supported version of AppMetrica SDK is 7.2.1 (inclusive) and the maximum supported version is 8.0.0 (exclusive). Please, check your AppMetrica integration.", "Incorrect AppMetrica Integration. The minimum supported version of AppMetrica SDK is 7.2.1 (inclusive) and the maximum supported version is 8.0.0 (exclusive). Please, check your AppMetrica integration.");
        }
        this.f155868a.getClass();
        q32 q32VarM140232a = r32.m140232a("7.2.1");
        if (q32VarM140232a == null) {
            return;
        }
        this.f155868a.getClass();
        q32 q32VarM140232a2 = r32.m140232a("8.0.0");
        if (q32VarM140232a2 == null) {
            return;
        }
        this.f155868a.getClass();
        q32 q32VarM140232a3 = r32.m140232a(strMo141052a);
        if (q32VarM140232a3 == null || q32VarM140232a3.compareTo(q32VarM140232a) < 0 || q32VarM140232a3.compareTo(q32VarM140232a2) >= 0) {
            String strM139113a = m139113a(strMo141052a);
            throw new nk0(strM139113a, strM139113a);
        }
    }
}
