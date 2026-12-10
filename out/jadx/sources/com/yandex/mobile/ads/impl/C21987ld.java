package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ld */
/* JADX INFO: loaded from: classes7.dex */
public final class C21987ld {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static volatile se0 f155043a;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final se0 m138514a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (f155043a == null) {
            synchronized (se0.f158321h) {
                try {
                    if (f155043a == null) {
                        Context context2 = context.getApplicationContext();
                        Intrinsics.m151743i(context2, "getApplicationContext(...)");
                        C22494td c22494tdM133919a = C21263ad.m133919a();
                        C22055md c22055md = new C22055md();
                        C21921kd c21921kd = new C21921kd(new C21859jd(), C21263ad.m133919a());
                        int i3 = co0.f151091b;
                        Intrinsics.m151744j(context2, "context");
                        f155043a = new se0(context2, c22494tdM133919a, c22055md, c21921kd, new xp0(co0.m134981a(context2, "YadPreferenceFile")));
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        se0 se0Var = f155043a;
        Intrinsics.m151741g(se0Var);
        return se0Var;
    }
}
