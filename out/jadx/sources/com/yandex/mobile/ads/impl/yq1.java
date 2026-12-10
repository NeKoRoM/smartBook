package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public interface yq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C22855a f161531a = C22855a.f161532a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yq1$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C22855a {

        /* JADX INFO: renamed from: b */
        @Nullable
        private static volatile zq1 f161533b;

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ C22855a f161532a = new C22855a();

        /* JADX INFO: renamed from: c */
        @NotNull
        private static final Object f161534c = new Object();

        private C22855a() {
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static yq1 m143313a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (f161533b == null) {
                synchronized (f161534c) {
                    try {
                        if (f161533b == null) {
                            int i3 = co0.f151091b;
                            Intrinsics.m151744j(context, "context");
                            f161533b = new zq1(co0.m134981a(context, "YadPreferenceFile"));
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            zq1 zq1Var = f161533b;
            if (zq1Var != null) {
                return zq1Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    String mo143311a();

    /* JADX INFO: renamed from: a */
    void mo143312a(@Nullable String str);
}
