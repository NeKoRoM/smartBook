package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21581f2 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f152259b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile C21581f2 f152260c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f152261d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21515e2 f152262a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f2$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21581f2 m136075a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (C21581f2.f152260c == null) {
                synchronized (C21581f2.f152259b) {
                    try {
                        if (C21581f2.f152260c == null) {
                            int i3 = co0.f151091b;
                            Intrinsics.m151744j(context, "context");
                            C21581f2.f152260c = new C21581f2(co0.m134981a(context, "YadPreferenceFile"));
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C21581f2 c21581f2 = C21581f2.f152260c;
            if (c21581f2 != null) {
                return c21581f2;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* synthetic */ C21581f2(ao0 ao0Var) {
        this(new C21515e2(ao0Var));
    }

    private C21581f2(C21515e2 c21515e2) {
        this.f152262a = c21515e2;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C21515e2 m136074c() {
        return this.f152262a;
    }
}
