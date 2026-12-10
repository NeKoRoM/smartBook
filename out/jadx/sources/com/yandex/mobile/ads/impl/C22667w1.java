package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22667w1 {

    /* JADX INFO: renamed from: b */
    private static final long f160377b = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160378a;

    public C22667w1(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160378a = context;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142275a(@NotNull C21306b2 adBlockerState) {
        Integer numM141524b;
        Intrinsics.m151744j(adBlockerState, "adBlockerState");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(this.f160378a);
        if (un1VarM142488a != null && un1VarM142488a.m141522a()) {
            return false;
        }
        if (!adBlockerState.m134156d() || adBlockerState.m134155c() != EnumC22870z1.f161745c || System.currentTimeMillis() - adBlockerState.m134154b() >= f160377b) {
            if (adBlockerState.m134156d()) {
                return false;
            }
            int iM134153a = adBlockerState.m134153a();
            un1 un1VarM142488a2 = wp1.C22708a.m142505a().m142488a(this.f160378a);
            if (iM134153a < ((un1VarM142488a2 == null || (numM141524b = un1VarM142488a2.m141524b()) == null) ? 5 : numM141524b.intValue())) {
                return false;
            }
        }
        return true;
    }
}
