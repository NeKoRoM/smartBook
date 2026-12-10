package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e2 */
/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class C21515e2 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f151788c = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao0 f151789a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile C21306b2 f151790b;

    public C21515e2(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f151789a = localStorage;
    }

    /* JADX INFO: renamed from: a */
    public static void m135635a(C21515e2 c21515e2, Boolean bool, EnumC22870z1 enumC22870z1, Long l2, Integer num, int i3) {
        if ((i3 & 1) != 0) {
            bool = null;
        }
        if ((i3 & 2) != 0) {
            enumC22870z1 = null;
        }
        if ((i3 & 4) != 0) {
            l2 = null;
        }
        if ((i3 & 8) != 0) {
            num = null;
        }
        c21515e2.getClass();
        synchronized (f151788c) {
            try {
                boolean zBooleanValue = bool != null ? bool.booleanValue() : c21515e2.m135637b().m134156d();
                if (enumC22870z1 == null) {
                    enumC22870z1 = c21515e2.m135637b().m134155c();
                }
                C21306b2 c21306b2 = new C21306b2(zBooleanValue, enumC22870z1, l2 != null ? l2.longValue() : c21515e2.m135637b().m134154b(), num != null ? num.intValue() : c21515e2.m135637b().m134153a());
                c21515e2.f151789a.mo134056b("AdBlockerDetected", c21306b2.m134156d());
                c21515e2.f151789a.mo134051a("AdBlockerRequestPolicy", c21306b2.m134155c().name());
                c21515e2.f151789a.mo134050a("AdBlockerLastUpdate", c21306b2.m134154b());
                c21515e2.f151789a.mo134047a(c21306b2.m134153a(), "AdBlockerFailedRequestsCount");
                c21515e2.f151790b = c21306b2;
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135636a() {
        synchronized (f151788c) {
            m135635a(this, null, null, null, 0, 7);
            Unit unit = Unit.f175455a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21306b2 m135637b() {
        C21306b2 c21306b2;
        C21306b2 c21306b3 = this.f151790b;
        if (c21306b3 != null) {
            return c21306b3;
        }
        synchronized (f151788c) {
            try {
                c21306b2 = this.f151790b;
                if (c21306b2 == null) {
                    boolean zMo134053a = this.f151789a.mo134053a("AdBlockerDetected", false);
                    String strMo134058d = this.f151789a.mo134058d("AdBlockerRequestPolicy");
                    if (strMo134058d == null) {
                        strMo134058d = "TCP";
                    }
                    c21306b2 = new C21306b2(zMo134053a, EnumC22870z1.valueOf(strMo134058d), this.f151789a.mo134055b("AdBlockerLastUpdate"), this.f151789a.mo134054b(0, "AdBlockerFailedRequestsCount"));
                    this.f151790b = c21306b2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c21306b2;
    }

    /* JADX INFO: renamed from: c */
    public final void m135638c() {
        synchronized (f151788c) {
            m135635a(this, null, null, null, Integer.valueOf(m135637b().m134153a() + 1), 7);
            Unit unit = Unit.f175455a;
        }
    }
}
